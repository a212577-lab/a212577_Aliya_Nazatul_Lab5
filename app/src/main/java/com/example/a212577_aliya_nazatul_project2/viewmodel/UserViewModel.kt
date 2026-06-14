package com.example.a212577_aliya_nazatul_project2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.a212577_aliya_nazatul_project2.model.BmiRecord
import com.example.a212577_aliya_nazatul_project2.model.UserInfo
import com.example.a212577_aliya_nazatul_project2.model.ActivityItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.viewModelScope
import com.example.a212577_aliya_nazatul_project2.data.ActivityEntity
import com.example.a212577_aliya_nazatul_project2.data.ActivityRepository
import com.example.a212577_aliya_nazatul_project2.data.BmiRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class UserViewModel(
    private val repository: ActivityRepository,
    private val bmiRepository: BmiRepository
) : ViewModel() {

    private val _userInfo = MutableStateFlow(
        UserInfo(
            name = "Aliya",
            date = "13 June 2026"
        )
    )
    val userInfo: StateFlow<UserInfo> = _userInfo

    fun updateUser(name: String, date: String) {
        _userInfo.value = UserInfo(name, date)
    }
    val bmiHistory = bmiRepository.allRecords

    var waterCount by mutableStateOf(0)
    var steps by mutableStateOf(0)

    fun addBmiRecord(
        bmi: String,
        category: String,
        date: String,
        weight: Float
    ) {
        viewModelScope.launch {

            bmiRepository.insert(
                BmiRecord(
                    bmi = bmi.toDouble(),
                    category = category,
                    date = date,
                    weight = weight
                )
            )
        }
    }

    private val _activities = mutableStateListOf<ActivityItem>()

    val activities = repository.allActivities

    fun addActivity(name: String) {
        viewModelScope.launch {
            repository.insert(
                ActivityEntity(name = name, calories = 100)
            )
        }
    }

    fun deleteActivity(activity: ActivityEntity) {
        viewModelScope.launch {
            repository.delete(activity)
        }
    }
}


package com.example.a212577_aliya_nazatul_project2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.a212577_aliya_nazatul_project2.data.ActivityRepository
import com.example.a212577_aliya_nazatul_project2.data.BmiRepository

class UserViewModelFactory(
    private val repository: ActivityRepository,
    private val bmiRepository: BmiRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return UserViewModel(
            repository,
            bmiRepository
        ) as T
    }
}
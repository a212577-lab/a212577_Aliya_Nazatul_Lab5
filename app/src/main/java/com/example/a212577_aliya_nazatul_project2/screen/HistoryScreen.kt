package com.example.a212577_aliya_nazatul_project2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a212577_aliya_nazatul_project2.viewmodel.UserViewModel

@Composable
fun HistoryScreen(
    userViewModel: UserViewModel
) {

    val historyList by userViewModel.bmiHistory.collectAsState(initial = emptyList())

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        items(historyList) { history ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = history.date,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("BMI: ${history.bmi}")
                    Text("Category: ${history.category}")
                    Text("Weight: ${history.weight} kg")
                }
            }
        }
    }
}
package com.example.a212577_aliya_nazatul_project2.screen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a212577_aliya_nazatul_project2.api.Exercise
import com.example.a212577_aliya_nazatul_project2.api.RetrofitInstance
import kotlinx.coroutines.launch

@Composable
fun ExerciseScreen() {

    var exercises by remember {
        mutableStateOf<List<Exercise>>(emptyList())
    }

    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        scope.launch {

            try {
                exercises =
                    RetrofitInstance.api.getExercises()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    LazyColumn (
        modifier = Modifier.padding(16.dp)
    ) {
        items(exercises) { exercise ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = exercise.name,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text("Body Part: ${exercise.bodyPart}")
                    Text("Target Muscle: ${exercise.target}")
                }
            }
        }
    }
}
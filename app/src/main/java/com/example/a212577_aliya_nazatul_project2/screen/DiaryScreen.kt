package com.example.a212577_aliya_nazatul_project2.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import androidx.compose.foundation.rememberScrollState
import androidx.navigation.NavController
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import com.example.a212577_aliya_nazatul_project2.R
import androidx.compose.runtime.collectAsState
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import androidx.compose.runtime.DisposableEffect
import android.hardware.SensorManager
import android.util.Log
import androidx.compose.ui.platform.LocalContext
import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import com.example.a212577_aliya_nazatul_project2.viewmodel.UserViewModel

@Composable
fun DiaryScreen(navController : NavController, userViewModel: UserViewModel){

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        Log.d("STEP_SENSOR", "Permission granted: $granted")
    }
    LaunchedEffect(Unit) {
        permissionLauncher.launch(
            Manifest.permission.ACTIVITY_RECOGNITION
        )
    }

    val userInfo by userViewModel.userInfo.collectAsState()

    var waterCount by remember {
        mutableStateOf(userViewModel.waterCount)
    }
    val context = LocalContext.current

    var steps by remember {
        mutableStateOf(0)
    }

    val sensorManager = remember {
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }

    val stepSensor = remember {
        sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)
    }
    if (stepSensor == null) {
        Log.d("STEP_SENSOR", "Step Counter NOT available")
    } else {
        Log.d("STEP_SENSOR", "Step Counter available")
    }
    DisposableEffect(stepSensor) {

        val listener = object : SensorEventListener {

            override fun onSensorChanged(event: SensorEvent?) {
                steps = event?.values?.get(0)?.toInt() ?: 0
                userViewModel.steps = steps            }

            override fun onAccuracyChanged(
                sensor: Sensor?,
                accuracy: Int
            ) {}
        }

        stepSensor?.let {
            sensorManager.registerListener(
                listener,
                it,
                SensorManager.SENSOR_DELAY_UI
            )
        }

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }
    var weight by remember { mutableStateOf(50f) }
    var previousWeight by remember { mutableStateOf(48f) }
    var showDialog by remember { mutableStateOf(false) }
    var weightInput by remember { mutableStateOf("") }

    val activities by userViewModel.activities.collectAsState(initial = emptyList())
    Column(modifier = Modifier
        .verticalScroll(rememberScrollState())
        .padding(20.dp))
    {

        Text("Daily Diary", style = MaterialTheme.typography.displayMedium)

        Spacer(modifier = Modifier.height(16.dp))

        Text("Name: ${userInfo.name}")
        Text("Date: ${userInfo.date}")

        Spacer(modifier = Modifier.height(16.dp))

        // WATER CARD
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .clickable {
                    if (waterCount < 8) {
                        waterCount++
                        userViewModel.waterCount = waterCount
                    }
                }
        ) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column {

                    Row(verticalAlignment = Alignment.CenterVertically) {

                        Image(
                            painter = painterResource(R.drawable.cup),
                            contentDescription = "Water",
                            modifier = Modifier.size(24.dp)
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            "Water",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("$waterCount / 8 cups")
                }

                CircularProgressIndicator(
                progress = { waterCount / 8f },
                modifier = Modifier,
                color = MaterialTheme.colorScheme.primary,
                strokeWidth = ProgressIndicatorDefaults.CircularStrokeWidth,
                trackColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.2f),
                strokeCap = ProgressIndicatorDefaults.CircularDeterminateStrokeCap,
                )
            }
        }

        // STEPS CARD
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(R.drawable.footprint),
                            contentDescription = "Steps",
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Steps", style = MaterialTheme.typography.titleMedium)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Today's Steps: $steps")
                    Text("Goal: 7000")
                }
                val goal = 7000
                CircularProgressIndicator(
                    progress = {
                        (steps.toFloat() / goal).coerceIn(0f, 1f)
                    },
                modifier = Modifier,
                color = MaterialTheme.colorScheme.primary,
                strokeWidth = ProgressIndicatorDefaults.CircularStrokeWidth,
                trackColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.2f),
                strokeCap = ProgressIndicatorDefaults.CircularDeterminateStrokeCap,
                )
            }
        }
        // WEIGHT CARD
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column {

                    Row(verticalAlignment = Alignment.CenterVertically) {

                        Image(
                            painter = painterResource(R.drawable.weight_image),
                            contentDescription = "weight",
                            modifier = Modifier.size(24.dp)
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            "Weight Tracker",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Current: $weight kg")
                    Text("Previous: $previousWeight kg")
                }

                Button(
                    onClick = {
                        showDialog = true
                    }
                ) {
                    Text("Update")
                }

            }
        }
        //EXERCISE CARD
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .clickable {
                    navController.navigate("exercise")
                }
        ) {

            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(R.drawable.light_bulb),
                    contentDescription = "Exercise",
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Column {

                    Text(
                        "Exercise Recommendation",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        "Tap to view recommendations"
                    )
                }
            }
        }
        // ACTIVITY CARD
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .clickable {
                    navController.navigate("activity")
                }
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(16.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.exercise),
                    contentDescription = "Activity",
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Activity",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
        Text(
            text = "Today's Activities",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(8.dp)
        )

        activities.forEach { activity ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = activity.name,
                        modifier = Modifier.weight(1f)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text("${activity.calories} kcal")

                    Spacer(modifier = Modifier.width(8.dp))

                    TextButton(onClick = {
                        userViewModel.deleteActivity(activity)
                    }) {
                        Text("Delete")
                    }
                }
            }
        }
    }
    if (showDialog) {

        AlertDialog(
            onDismissRequest = {
                showDialog = false
            },

            title = {
                Text("Update Weight")
            },

            text = {

                OutlinedTextField(
                    value = weightInput,
                    onValueChange = {
                        weightInput = it
                    },
                    label = {
                        Text("Enter weight (kg)")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    singleLine = true
                )
            },

            confirmButton = {

                Button(
                    onClick = {

                        previousWeight = weight

                        weightInput.toFloatOrNull()?.let {
                            weight = it
                        }

                        showDialog = false
                        weightInput = ""
                    }
                ) {
                    Text("Save")
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

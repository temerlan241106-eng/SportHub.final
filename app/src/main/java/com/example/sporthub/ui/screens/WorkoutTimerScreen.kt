
package com.example.sporthub.ui.screens

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import kotlinx.coroutines.delay

private const val CHANNEL_ID = "workout_timer_channel"
private const val NOTIFICATION_ID = 1001

private val TimerBackground = Color(0xFF0B1220)
private val TimerCard = Color(0xFF172235)
private val TimerAccent = Color(0xFFC6F36A)
private val TimerWhite = Color(0xFFF4F7FA)
private val TimerMuted = Color(0xFF9AA9BC)

@Composable
fun WorkoutTimerScreen(onBack: () -> Unit) {

    val context = LocalContext.current

    var selectedDuration by rememberSaveable {
        mutableIntStateOf(600)
    }

    var seconds by rememberSaveable {
        mutableIntStateOf(600)
    }

    var isRunning by rememberSaveable {
        mutableStateOf(false)
    }

    var message by rememberSaveable {
        mutableStateOf("")
    }

    var selectedWorkout by rememberSaveable {
        mutableStateOf("Strength")
    }

    var customMinutes by rememberSaveable {
        mutableStateOf("20")
    }

    val workoutTypes = listOf(
        "Strength",
        "Cardio",
        "Stretching",
        "Endurance"
    )

    val durationOptions = listOf(
        300 to "5 min",
        600 to "10 min",
        900 to "15 min",
        1800 to "30 min"
    )

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { granted ->

            message = if (granted) {
                "Notification permission granted."
            } else {
                "Notifications are disabled. Timer will continue."
            }

            isRunning = true
        }

    fun startTimer() {
        if (isRunning || seconds <= 0) return

        message = ""

        if (
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            permissionLauncher.launch(
                Manifest.permission.POST_NOTIFICATIONS
            )
        } else {
            isRunning = true
        }
    }

    // TIMER LOGIC
    LaunchedEffect(isRunning) {
        if (isRunning) {

            while (seconds > 0) {
                delay(1000L)
                seconds--
            }

            isRunning = false

            showWorkoutNotification(
                context = context,
                workoutType = selectedWorkout,
                duration = selectedDuration / 60
            )

            val permissionGranted =
                Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                        ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.POST_NOTIFICATIONS
                        ) == PackageManager.PERMISSION_GRANTED

            message = if (permissionGranted) {
                "Your $selectedWorkout workout is completed!"
            } else {
                "Workout completed! Notifications are disabled."
            }
        }
    }

    val minutesText = (seconds / 60)
        .toString()
        .padStart(2, '0')

    val secondsText = (seconds % 60)
        .toString()
        .padStart(2, '0')

    Scaffold(
        containerColor = TimerBackground
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // HEADER
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "SPORTHUB",
                        color = TimerAccent,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 3.sp
                    )

                    Text(
                        text = "Custom Workout",
                        color = TimerWhite,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                TextButton(onClick = onBack) {
                    Text(
                        text = "Back",
                        color = TimerAccent
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            // WORKOUT TYPE
            Text(
                text = "CHOOSE WORKOUT TYPE",
                modifier = Modifier.fillMaxWidth(),
                color = TimerWhite,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            Spacer(Modifier.height(12.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                workoutTypes.chunked(2).forEach { rowTypes ->

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowTypes.forEach { type ->

                            val selected = selectedWorkout == type

                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable(enabled = !isRunning) {
                                        selectedWorkout = type
                                        message = ""
                                    },
                                shape = RoundedCornerShape(12.dp),
                                color = if (selected) {
                                    TimerAccent
                                } else {
                                    TimerCard
                                }
                            ) {
                                Box(
                                    modifier = Modifier.padding(
                                        vertical = 14.dp,
                                        horizontal = 5.dp
                                    ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = type,
                                        color = if (selected) {
                                            TimerBackground
                                        } else {
                                            TimerWhite
                                        },
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // DURATION
            Text(
                text = "SELECT DURATION",
                modifier = Modifier.fillMaxWidth(),
                color = TimerWhite,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                durationOptions.forEach { (duration, label) ->

                    val selected = selectedDuration == duration

                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clickable(enabled = !isRunning) {
                                selectedDuration = duration
                                seconds = duration
                                message = ""
                            },
                        shape = RoundedCornerShape(12.dp),
                        color = if (selected) {
                            TimerAccent
                        } else {
                            TimerCard
                        }
                    ) {
                        Box(
                            modifier = Modifier.padding(vertical = 13.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label,
                                color = if (selected) {
                                    TimerBackground
                                } else {
                                    TimerWhite
                                },
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // CUSTOM DURATION
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = customMinutes,
                    onValueChange = { value ->
                        if (
                            value.length <= 3 &&
                            value.all { it.isDigit() }
                        ) {
                            customMinutes = value
                        }
                    },
                    modifier = Modifier.weight(1f),
                    enabled = !isRunning,
                    label = {
                        Text(
                            "Custom minutes",
                            color = TimerMuted
                        )
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = TimerWhite,
                        unfocusedTextColor = TimerWhite,
                        focusedBorderColor = TimerAccent,
                        unfocusedBorderColor = TimerMuted,
                        focusedContainerColor = TimerCard,
                        unfocusedContainerColor = TimerCard,
                        cursorColor = TimerAccent
                    )
                )

                Button(
                    onClick = {
                        val minutes = customMinutes.toIntOrNull()

                        if (minutes != null && minutes in 1..180) {
                            selectedDuration = minutes * 60
                            seconds = minutes * 60
                            message = "Custom duration applied."
                        } else {
                            message =
                                "Enter a time from 1 to 180 minutes."
                        }
                    },
                    enabled = !isRunning,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TimerAccent
                    )
                ) {
                    Text(
                        text = "Apply",
                        color = TimerBackground,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            // TIMER CARD
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(TimerCard)
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = selectedWorkout.uppercase(),
                    color = TimerAccent,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                Spacer(Modifier.height(14.dp))

                Text(
                    text = "$minutesText:$secondsText",
                    color = TimerWhite,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = when {
                        isRunning -> "Workout in progress"
                        seconds == 0 -> "Session completed"
                        else -> "Ready to train?"
                    },
                    color = TimerMuted,
                    fontSize = 13.sp
                )

                Spacer(Modifier.height(18.dp))

                LinearProgressIndicator(
                    progress = {
                        1f - seconds.toFloat() / selectedDuration
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(10.dp)),
                    color = TimerAccent,
                    trackColor = TimerBackground
                )
            }

            Spacer(Modifier.height(18.dp))

            // START / PAUSE
            Button(
                onClick = {
                    if (isRunning) {
                        isRunning = false
                    } else {
                        startTimer()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TimerAccent
                ),
                enabled = seconds > 0 || isRunning
            ) {
                Text(
                    text = if (isRunning) {
                        "Pause Workout"
                    } else {
                        "Start Workout"
                    },
                    color = TimerBackground,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(10.dp))

            // RESET
            OutlinedButton(
                onClick = {
                    isRunning = false
                    seconds = selectedDuration
                    message = "Workout timer reset."
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = TimerWhite
                )
            ) {
                Text("Reset Workout")
            }

            if (message.isNotEmpty()) {
                Spacer(Modifier.height(12.dp))

                Text(
                    text = message,
                    color = TimerAccent,
                    fontSize = 12.sp
                )
            }

            Spacer(Modifier.weight(1f))

            Text(
                text = "SPORTHUB • PLAY YOUR GAME",
                color = TimerMuted,
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )
        }
    }
}

// NOTIFICATION
private fun showWorkoutNotification(
    context: Context,
    workoutType: String,
    duration: Int
) {
    val permissionGranted =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED

    if (!permissionGranted) return

    // API 26+ notification channel
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

        val manager = context.getSystemService(
            Context.NOTIFICATION_SERVICE
        ) as NotificationManager

        val channel = NotificationChannel(
            CHANNEL_ID,
            "Workout Timer",
            NotificationManager.IMPORTANCE_DEFAULT
        )

        manager.createNotificationChannel(channel)
    }

    val notification = NotificationCompat.Builder(
        context,
        CHANNEL_ID
    )
        .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
        .setContentTitle("Workout completed!")
        .setContentText(
            "$workoutType session finished. Duration: $duration minutes."
        )
        .setPriority(NotificationCompat.PRIORITY_DEFAULT)
        .setAutoCancel(true)
        .build()

    try {
        NotificationManagerCompat.from(context)
            .notify(NOTIFICATION_ID, notification)
    } catch (_: SecurityException) {
        // Notifications are disabled.
    }
}

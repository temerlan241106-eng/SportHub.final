
package com.example.sporthub

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.sporthub.navigation.SportHubNavigation
import com.example.sporthub.ui.theme.SportHubTheme
import com.google.firebase.messaging.FirebaseMessaging

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        FirebaseMessaging.getInstance().token
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Log.d("SportHubFCM", "TOKEN: ${task.result}")
                } else {
                    Log.e("SportHubFCM", "Token error", task.exception)
                }
            }

        if (android.os.Build.VERSION.SDK_INT >= 33) {
            requestPermissions(
                arrayOf(android.Manifest.permission.POST_NOTIFICATIONS),
                100
            )
        }

        setContent {
            SportHubTheme {
                SportHubNavigation()
            }
        }
    }
}

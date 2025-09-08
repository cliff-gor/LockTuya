package com.cliffgor.locktuya

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.cliffgor.locktuya.ui.theme.LockTuyaTheme
import com.thingclips.smart.home.sdk.ThingHomeSdk

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // SDK is now initialized in LockTuyaApplication.kt

        setContent {
            LockTuyaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TuyaConnectionStatusScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun TuyaConnectionStatusScreen(modifier: Modifier = Modifier) {
    var isConnected by remember { mutableStateOf<Boolean?>(null) }

    LaunchedEffect(Unit) {
        try {
            // Try a harmless SDK call to test connection
            val user = ThingHomeSdk.getUserInstance().user
            isConnected = user != null
        } catch (e: Exception) {
            android.util.Log.e("LockTuya", "Error checking Tuya connection", e)
            isConnected = false
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (isConnected) {
            true -> StatusIndicator("Connected to Tuya!", Color(0xFF00C853)) // Green
            false -> StatusIndicator("Not connected to Tuya.", Color(0xFFD50000)) // Red
            null -> StatusIndicator("Checking connection...", Color.Gray)
        }
    }
}

@Composable
fun StatusIndicator(text: String, color: Color) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(220.dp, 80.dp)
            .background(color = color, shape = MaterialTheme.shapes.medium)
            .padding(16.dp)
    ) {
        Text(text, color = Color.White)
    }
}

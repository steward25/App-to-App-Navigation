package com.stewardapostol.app1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Button(onClick = {
                    val intent = Intent().apply {
                        setClassName("com.stewardapostol.app2", "com.stewardapostol.app2.MainActivity")
                    }
                    try {
                        startActivity(intent)
                    } catch (e: Exception) { e.printStackTrace() }
                }) {
                    Text("Go to App 2")
                }
            }
        }
    }
}
package com.rwoods.thecomicsoracle.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.rwoods.thecomicsoracle.App

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            App(enableNetworkLogging = BuildConfig.DEBUG)
        }
    }
}

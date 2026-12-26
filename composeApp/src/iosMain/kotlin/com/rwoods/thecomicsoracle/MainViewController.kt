package com.rwoods.thecomicsoracle

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController

fun MainViewController(): UIViewController = ComposeUIViewController {
    App(enableNetworkLogging = false)
}

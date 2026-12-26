package com.rwoods.thecomicsoracle

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import com.rwoods.thecomicsoracle.di.appModule
import com.rwoods.thecomicsoracle.di.platformModule
import com.rwoods.thecomicsoracle.theme.AppBackground
import com.rwoods.thecomicsoracle.theme.ComicsOracleTheme
import com.rwoods.thecomicsoracle.ui.ComicsOracleNavHost
import org.koin.compose.KoinApplication
import org.koin.dsl.koinConfiguration
import org.koin.mp.KoinPlatform

@Composable
fun App(enableNetworkLogging: Boolean = false) {
    if (KoinPlatform.getKoinOrNull() != null) {
        ComicsOracleTheme {
            Surface(color = AppBackground) {
                ComicsOracleNavHost()
            }
        }
    } else {
        KoinApplication(
            configuration = koinConfiguration {
                modules(appModule(enableNetworkLogging = enableNetworkLogging), platformModule())
            }
        ) {
            ComicsOracleTheme {
                Surface(color = AppBackground) {
                    ComicsOracleNavHost()
                }
            }
        }
    }
}

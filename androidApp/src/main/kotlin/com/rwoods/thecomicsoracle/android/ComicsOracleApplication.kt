package com.rwoods.thecomicsoracle.android

import android.app.Application
import com.google.firebase.Firebase
import com.google.firebase.initialize
import com.rwoods.thecomicsoracle.data.remote.AppCheckTokenProvider
import com.rwoods.thecomicsoracle.di.appModule
import com.rwoods.thecomicsoracle.di.platformModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.dsl.module

class ComicsOracleApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        Firebase.initialize(context = this)
        AppCheckInitializer.init()
        startKoin {
            androidContext(this@ComicsOracleApplication)
            modules(
                appModule(enableNetworkLogging = BuildConfig.DEBUG),
                platformModule(),
                module {
                    single<AppCheckTokenProvider> { FirebaseAppCheckTokenProvider() }
                }
            )
        }
    }
}

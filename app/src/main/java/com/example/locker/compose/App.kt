package com.example.locker.compose

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("locker-pickup-compose", "engine ready=$ok ($message)") }
    }
}

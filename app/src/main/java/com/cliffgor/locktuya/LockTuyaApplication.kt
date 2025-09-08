package com.cliffgor.locktuya

import android.app.Application
import com.thingclips.smart.home.sdk.ThingHomeSdk

class LockTuyaApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize the SDK ONCE with Application context
        android.util.Log.d("LockTuyaApp", "Initializing ThingHomeSdk")
        ThingHomeSdk.init(this)
        android.util.Log.d("LockTuyaApp", "ThingHomeSdk initialized")
    }
}

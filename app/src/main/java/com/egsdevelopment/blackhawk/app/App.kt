package com.egsdevelopment.blackhawk.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

/**
 * @author e.smits
 * @version 1
 * @since 06-08-2020
 */
@HiltAndroidApp
class App : Application() {

    override fun onCreate() {
        super.onCreate()
        initApplication()
    }

    private fun initApplication() {
        Timber.plant(Timber.DebugTree())
    }
}
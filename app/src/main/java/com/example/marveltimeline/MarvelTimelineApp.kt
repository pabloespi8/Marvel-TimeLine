package com.example.marveltimeline

import android.app.Application
import com.example.marveltimeline.utils.DataInitializer
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

@HiltAndroidApp
class MarvelTimelineApp : Application() {

    @Inject
    lateinit var dataInitializer: DataInitializer

    override fun onCreate() {
        super.onCreate()

        // Inicializa datos en background
        Thread {
            try {
                runBlocking {
                    dataInitializer.initializeData()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }.start()
    }
}

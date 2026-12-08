package com.example.ucp2

import android.app.Application
import com.example.ucp2.repositori.ContainerApp
import com.example.ucp2.repositori.DefaultContainerApp

class AplikasiTernakKU : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = DefaultContainerApp(this)
    }
}
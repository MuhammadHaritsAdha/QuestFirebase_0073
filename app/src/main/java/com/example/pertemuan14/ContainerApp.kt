package com.example.pertemuan14

import android.app.Application
import com.example.pertemuan14.repositori.FirebaseRepositorySiswa
import com.example.pertemuan14.repositori.RepositorySiswa

interface AppContainer {
    val repositorySiswa: RepositorySiswa
}

class ContainerApp : AppContainer {
    override val repositorySiswa: RepositorySiswa by lazy {
        FirebaseRepositorySiswa()
    }
}

class SiswaApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = ContainerApp()
    }
}

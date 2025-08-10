package com.example.playlist

import android.app.Application
import androidx.room.Room
import com.example.playlist.base.data.repo.local.room.AppDataBase

class App : Application() {

    companion object {
        lateinit var db: AppDataBase
    }

    override fun onCreate() {
        super.onCreate()
        db = Room.databaseBuilder(applicationContext, AppDataBase::class.java, "database").build()
    }
}
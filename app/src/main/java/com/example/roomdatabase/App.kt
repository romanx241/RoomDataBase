package com.example.roomdatabase

import android.app.Application
import com.example.roomdatabase.data.MainDb

class App: Application() {
    val database by lazy {
        MainDb.createDataBase(this)
    }
}
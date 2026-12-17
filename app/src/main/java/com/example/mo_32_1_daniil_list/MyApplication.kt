package com.example.mo_32_1_daniil_list

import android.app.Application
import android.content.Context

class MyApplication: Application() {
    init {
        instance = this
    }
    companion object {
        private var instance : MyApplication? = null

        val context
            get() = applicationContext()

        private fun applicationContext(): Context {
            return instance!!.applicationContext
        }
    }
}
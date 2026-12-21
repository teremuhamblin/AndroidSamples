package com.androidsamples.sources.core

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

abstract class BaseActivity : AppCompatActivity() {

    protected val tag: String = this::class.java.simpleName

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        logD("onCreate")
    }

    protected fun logD(message: String) = Log.d(tag, message)
    protected fun logE(message: String, t: Throwable? = null) = Log.e(tag, message, t)
}

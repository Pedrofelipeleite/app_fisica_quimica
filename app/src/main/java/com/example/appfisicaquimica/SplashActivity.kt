package com.example.appfisicaquimica

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper

class SplashActivity : Activity() {
    private val handler = Handler(Looper.getMainLooper())
    private val openMenu = Runnable {
        startActivity(Intent(this, MenuActivity::class.java))
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        handler.postDelayed(openMenu, SPLASH_DURATION_MILLIS)
    }

    override fun onDestroy() {
        handler.removeCallbacks(openMenu)
        super.onDestroy()
    }

    private companion object {
        const val SPLASH_DURATION_MILLIS = 2_000L
    }
}

package com.nandaadisaputra.sample

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class SplashScreenActivity : AppCompatActivity() {
    private val splashTimeOut: Long = 3000
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        // Handler untuk delay sebelum berpindah ke MainActivity
        Handler(Looper.getMainLooper()).postDelayed({
            // Intent untuk membuka MainActivity setelah waktu delay
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish() // Menutup SplashActivity agar tidak kembali ke Splash setelah berpindah
        }, splashTimeOut)
    }
}
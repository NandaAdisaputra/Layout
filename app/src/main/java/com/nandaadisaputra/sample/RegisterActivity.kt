package com.nandaadisaputra.sample

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterActivity : AppCompatActivity() {
    // 1. Deklarasikan variabel untuk TextView
    private lateinit var tvLogin: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        // 2. Inisialisasi variabel dengan ID yang ada di XML
        tvLogin = findViewById(R.id.tv_back_to_login)

        // 3. Pasang fungsi klik (Intent)
        tvLogin.setOnClickListener {
            // Intent(ContextAsal, ClassTujuan::class.java)
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}
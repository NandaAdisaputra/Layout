package com.nandaadisaputra.sample

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    // 1. Deklarasikan variabel untuk TextView
    private lateinit var tvRegister: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        // 2. Inisialisasi variabel dengan ID yang ada di XML
        tvRegister = findViewById(R.id.tv_register)

        // 3. Pasang fungsi klik (Intent)
        tvRegister.setOnClickListener {
            // Intent(ContextAsal, ClassTujuan::class.java)
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}
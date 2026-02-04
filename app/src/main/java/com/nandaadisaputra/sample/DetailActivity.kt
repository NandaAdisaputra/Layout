package com.nandaadisaputra.sample

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Hubungkan ke file XML layout
        setContentView(R.layout.activity_detail)
    }
}
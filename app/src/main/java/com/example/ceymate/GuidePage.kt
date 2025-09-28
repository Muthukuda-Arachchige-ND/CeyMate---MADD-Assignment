package com.example.ceymate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class GuidePage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_guide_page)
        val btnViewProfile = findViewById<Button>(R.id.btnView)
        btnViewProfile.setOnClickListener{
            startActivity(Intent(this, BookingPage1::class.java))
        }
    }
}
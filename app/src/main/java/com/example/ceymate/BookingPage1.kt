package com.example.ceymate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class BookingPage1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_booking_page1)

        val btnContinue = findViewById<Button>(R.id.btnContinue)
        btnContinue.setOnClickListener{
            startActivity(Intent(this, BookingPage2::class.java))
        }


    }
}
package com.example.ceymate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Onbording2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onbording2)

        val btnNext2 = findViewById<Button>(R.id.btnNext2)
        btnNext2.setOnClickListener{
            startActivity(Intent(this, LoginPage::class.java))
        }
    }
}
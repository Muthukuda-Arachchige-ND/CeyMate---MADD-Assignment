package com.example.ceymate

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomePage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home_page)

        val imgSigiriya = findViewById<ImageView>(R.id.imgSigiriya)
        imgSigiriya.setOnClickListener{
            val intent = Intent(this, LocationPage::class.java)
            startActivity(intent)
        }
    }
}
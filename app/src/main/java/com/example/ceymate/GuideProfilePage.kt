package com.example.ceymate

import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.setPadding
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

class GuideProfilePage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_guide_profile_page)
        val guideId = intent.getStringExtra("guideId")
            ?: Firebase.auth.currentUser?.uid

        val txtName = findViewById<TextView>(R.id.txtName)
        val txtEmail = findViewById<TextView>(R.id.txtEmail)
        val txtLocation = findViewById<TextView>(R.id.txtLocation)
        val txtBio = findViewById<TextView>(R.id.txtBio)
        val txtRate = findViewById<TextView>(R.id.txtRate)
        val langContainer = findViewById<LinearLayout>(R.id.languagesContainer)

        Firebase.firestore.collection("users").document(guideId!!).get()
            .addOnSuccessListener { u ->
                txtName.text = u.getString("name")?: "Guide"
                txtEmail.text = u.getString("email")?: ""
            }

        Firebase.firestore.collection("guides").document(guideId).get()
            .addOnSuccessListener { g ->
                txtLocation.text = g.getString("location")?:"_"
                txtBio.text = g.getString("bio")?: "_"
                txtRate.text = g.getString("rate")?:"_"

                @Suppress("UNCHECKED_CAST")
                val langs = g.get("languages")as? List<String> ?: emptyList()
                langContainer.removeAllViews()
                langs.forEach{ lang ->
                    langContainer.addView(makeChip(lang))

                }
            }
    }

    private fun makeChip(text:String):TextView{
        val tv = TextView(this)
        tv.text = text
        tv.setPadding(24,10,24,10)
        tv.setTextColor(0xFF1F2937.toInt())
        val bg = GradientDrawable()
        bg.cornerRadius = 40f
        bg.setColor(0xFFEFF6FF.toInt())
        tv.background = bg
        val lp = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        lp.setMargins(8,8,8,8)
        tv.layoutParams = lp
        return tv

    }
}
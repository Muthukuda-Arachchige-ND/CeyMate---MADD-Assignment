package com.example.ceymate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.firestore

class GuideDetails : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_guide_details)

        val spnLocation = findViewById<Spinner>(R.id.spnLocation)
        val cbEnglish = findViewById<CheckBox>(R.id.cbEnglish)
        val cbSinhala = findViewById<CheckBox>(R.id.cbSinhala)
        val cbTamil = findViewById<CheckBox>(R.id.cbTamil)
        val cbHindi = findViewById<CheckBox>(R.id.cbHindi)
        val cbFrench = findViewById<CheckBox>(R.id.cbFrench)
        val edtBio = findViewById<EditText>(R.id.edtBio)
        val edtRate = findViewById<EditText>(R.id.edtRate)
        val btnSave = findViewById<Button>(R.id.btnSaveGuide)

        btnSave.setOnClickListener{
            val uid = Firebase.auth.currentUser?.uid
            if(uid == null){
                Toast.makeText(this, "Not logged in", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val location = spnLocation.selectedItem?.toString()?: ""
            val langs = mutableListOf<String>()
            if (cbEnglish.isChecked) langs.add("English")
            if (cbSinhala.isChecked) langs.add("Sinhala")
            if (cbTamil.isChecked) langs.add("Tamil")
            if (cbHindi.isChecked) langs.add("Hindi")
            if (cbFrench.isChecked) langs.add("French")

            val guideDoc = hashMapOf(
                "location" to location,
                "languages" to langs,
                "bio" to edtBio.text.toString(),
                "rate" to edtRate.text.toString(),
                "updatedAt" to FieldValue.serverTimestamp()
            )

            Firebase.firestore.collection("guides").document(uid)
                .set(guideDoc, com.google.firebase.firestore.SetOptions.merge())
                .addOnSuccessListener {
                    Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show()
                    val i = Intent(this, GuideProfilePage::class.java)
                    i.putExtra("guideId", uid)
                    startActivity(i)
                    finish()
                }
                .addOnFailureListener{ e ->
                    Toast.makeText(this, "Failed: ${e.message}", Toast.LENGTH_SHORT).show()

                }
        }
    }
}
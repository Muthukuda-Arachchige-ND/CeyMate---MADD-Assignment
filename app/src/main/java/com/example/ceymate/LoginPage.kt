package com.example.ceymate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.ktx.auth

import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore


class LoginPage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login_page)

        val edtName = findViewById<EditText>(R.id.edtFullName)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtPass = findViewById<EditText>(R.id.edtPassword)
        val rbGuide = findViewById<RadioButton>(R.id.rbGuide)
        val btnSignup = findViewById<Button>(R.id.btnCreateAccount)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        val auth = Firebase.auth
        val db = Firebase.firestore

        btnSignup.setOnClickListener{
            val name = edtName.text.toString().trim()
            val email = edtEmail.text.toString().trim()
            val pass = edtPass.text.toString().trim()
            val isGuide = rbGuide.isChecked

            if(name.isEmpty() || email.isEmpty() || pass.isEmpty()){
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(email,pass)
                .addOnSuccessListener { res ->
                    val uid = res.user?.uid ?: return@addOnSuccessListener

                    val role = if (isGuide) "guide" else "traveler"
                    val userDoc = mapOf("name" to name, "email" to email, "role" to role)

                   db.collection("users").document(uid).set(userDoc)
                       .addOnSuccessListener {
                           if(role == "guide"){
                               startActivity(Intent(this, GuideDetails::class.java))
                           }else{
                               startActivity(Intent(this,HomePage::class.java))
                           }
                           finish()
                       }
                }
                .addOnFailureListener{
                    Toast.makeText(this, it.message, Toast.LENGTH_SHORT).show()
                }

        }

        btnLogin.setOnClickListener{
            val email = edtEmail.text.toString().trim()
            val pass = edtPass.text.toString().trim()

            if (email.isEmpty() || pass.isEmpty()){
                Toast.makeText(this, "Enter email and password",Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, pass)
                .addOnSuccessListener { res ->
                    val uid = res.user?.uid?: return@addOnSuccessListener

                    db.collection("users").document(uid).get()
                        .addOnSuccessListener {  doc ->
                            val role = doc.getString("role") ?: "traveler"

                            if(role == "guide"){
                                startActivity(Intent(this,GuideDetails::class.java))
                            } else{
                                startActivity(Intent(this, HomePage::class.java))
                            }
                            finish()
                        }
                        .addOnFailureListener{
                            Toast.makeText(this, "Login Failed: ${it.message}", Toast.LENGTH_SHORT).show()
                        }


                }
        }
    }
}
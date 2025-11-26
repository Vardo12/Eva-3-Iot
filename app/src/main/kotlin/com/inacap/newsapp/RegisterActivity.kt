package com.inacap.newsapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPass = findViewById<EditText>(R.id.etPass)
        val etName = findViewById<EditText>(R.id.etName)
        findViewById<Button>(R.id.btnCreate).setOnClickListener {
            val email = etEmail.text.toString()
            val pass = etPass.text.toString()
            val name = etName.text.toString()
            if (email.isBlank() || pass.isBlank()) {
                Toast.makeText(this, "Complete los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            FirebaseAuth.getInstance().createUserWithEmailAndPassword(email, pass)
                .addOnSuccessListener { res ->
                    val uid = res.user!!.uid
                    FirebaseFirestore.getInstance().collection("usuarios")
                        .document(uid)
                        .set(mapOf("nombre" to name, "correo" to email))
                    Toast.makeText(this, "Usuario creado", Toast.LENGTH_SHORT).show()
                    finish()
                }.addOnFailureListener {
                    Toast.makeText(this, it.localizedMessage, Toast.LENGTH_LONG).show()
                }
        }
    }
}

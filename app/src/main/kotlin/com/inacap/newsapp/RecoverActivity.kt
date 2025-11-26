package com.inacap.newsapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class RecoverActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recover)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val tvNewPass = findViewById<TextView>(R.id.tvNewPass)
        findViewById<Button>(R.id.btnRecover).setOnClickListener {
            val email = etEmail.text.toString()
            if (email.isBlank()) { Toast.makeText(this, "Ingrese email", Toast.LENGTH_SHORT).show(); return@setOnClickListener }
            FirebaseAuth.getInstance().fetchSignInMethodsForEmail(email)
                .addOnSuccessListener { result ->
                    if (!result.signInMethods.isNullOrEmpty()) {
                        val newPass = "New" + (1000..9999).random()
                        tvNewPass.text = "Nueva contraseña generada: $newPass"
                    } else {
                        Toast.makeText(this, "Usuario no existe", Toast.LENGTH_SHORT).show()
                    }
                }
        }
    }
}

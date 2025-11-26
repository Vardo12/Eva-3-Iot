package com.inacap.newsapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.inacap.newsapp.RegisterActivity
import com.inacap.newsapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    // Variables para Google Sign In y Firebase
    private lateinit var googleSignInClient: GoogleSignInClient
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Inicializar Firebase Auth
        firebaseAuth = FirebaseAuth.getInstance()

        // 2. Configurar Google Sign In
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken("828058728-tj83500mgipecjre0orrmhvmr1s6bie5.apps.googleusercontent.com") // TU ID WEB
            .requestEmail()
            .build()

        googleSignInClient = GoogleSignIn.getClient(this, gso)

        // BOTÓN: Login Normal
        binding.btnEntrar.setOnClickListener {
            iniciarSesionNormal()
        }

        // BOTÓN: Login con Google
        binding.btnLoginGoogle.setOnClickListener {
            iniciarSesionGoogle()
        }

        // ENLACE: Ir a Registro
        binding.lblRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        // (Opcional) Si tienes un botón de "Olvidé contraseña" en el XML, agrégalo aquí:
        // binding.lblOlvidePass.setOnClickListener { startActivity(Intent(this, RecoverActivity::class.java)) }
    }

    // Lógica Login Normal (Usuario/Contraseña)
    private fun iniciarSesionNormal() {
        val user = binding.txtUsuario.text.toString()
        val pass = binding.txtPassword.text.toString()

        if (user.isNotEmpty() && pass.isNotEmpty()) {
            // Aquí deberías usar firebaseAuth.signInWithEmailAndPassword(user, pass)...
            // Por ahora mantenemos tu lógica de prueba:
            if (user == "admin" && pass == "1234") {
                irAHome()
            } else {
                // Intento de login real con Firebase (si ya tienes usuarios creados)
                firebaseAuth.signInWithEmailAndPassword(user, pass)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            irAHome()
                        } else {
                            Toast.makeText(
                                this,
                                "Error: ${task.exception?.message}",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
            }
        } else {
            Toast.makeText(this, "Por favor completa los campos", Toast.LENGTH_SHORT).show()
        }
    }

    // Lógica Login Google
    private fun iniciarSesionGoogle() {
        val signInIntent = googleSignInClient.signInIntent
        launcherGoogle.launch(signInIntent)
    }

    // Lanzador para capturar el resultado de Google
    private val launcherGoogle =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
                handleSignInResult(task)
            } else {
                Toast.makeText(this, "Cancelado o falló el inicio con Google", Toast.LENGTH_SHORT)
                    .show()
            }
        }

    private fun handleSignInResult(completedTask: Task<GoogleSignInAccount>) {
        try {
            val account = completedTask.getResult(ApiException::class.java)
            // Autenticar con Firebase usando la cuenta de Google
            firebaseAuthWithGoogle(account.idToken!!)
        } catch (e: ApiException) {
            Log.w("GoogleLogin", "signInResult:failed code=" + e.statusCode)
            Toast.makeText(this, "Error Google: ${e.statusCode}", Toast.LENGTH_LONG).show()
        }
    }

    private fun firebaseAuthWithGoogle(idToken: String) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        firebaseAuth.signInWithCredential(credential)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    // Login exitoso
                    irAHome()
                } else {
                    Toast.makeText(this, "Error autenticando con Firebase", Toast.LENGTH_SHORT)
                        .show()
                }
            }
    }

    private fun irAHome() {
        startActivity(
            Intent(
                this,
                HomeActivity::class.java
            )
        ) // Asegúrate de que HomeActivity exista
        finish()
    }
}


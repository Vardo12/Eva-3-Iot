package com.inacap.newsapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import com.inacap.newsapp.Noticia
import com.inacap.newsapp.databinding.ActivityAddNewsBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// import androidx.compose.ui.semantics.text  <-- ESTA LINEA ERA EL ERROR, LA BORRAMOS
class AddNewsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddNewsBinding
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddNewsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Botón Guardar
        binding.btnGuardar.setOnClickListener {
            guardarNoticia()
        }
    }

    private fun guardarNoticia() {
        val titulo = binding.txtTitulo.text.toString()
        val resumen = binding.txtResumen.text.toString()
        val contenido = binding.txtContenido.text.toString()
        val autor = binding.txtAutor.text.toString()
        val fecha = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

        if (titulo.isNotEmpty() && contenido.isNotEmpty()) {
            // Crear objeto Noticia
            val noticia = Noticia(
                titulo = titulo,
                resumen = resumen,
                contenido = contenido,
                autor = autor,
                fecha = fecha
            )

            // Subir a Firebase
            db.collection("noticias")
                .add(noticia)
                .addOnSuccessListener {
                    Toast.makeText(this, "Noticia agregada", Toast.LENGTH_SHORT).show()
                    finish() // Cierra la actividad y vuelve al Home
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show()
                }
        } else {
            Toast.makeText(this, "Faltan datos", Toast.LENGTH_SHORT).show()
        }
    }
}
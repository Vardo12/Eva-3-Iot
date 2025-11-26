package com.inacap.newsapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.inacap.newsapp.databinding.ActivityViewNewsBinding

class ViewNewsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityViewNewsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityViewNewsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Toolbar con botón atrás
        setSupportActionBar(binding.toolbarView)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Detalle de Noticia"

        binding.toolbarView.setNavigationOnClickListener {
            finish()
        }

        val titulo = intent.getStringExtra("titulo")
        val contenido = intent.getStringExtra("contenido")

        binding.lblTitulo.text = titulo
        binding.lblContenido.text = contenido
    }
}

package com.inacap.newsapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.firestore.FirebaseFirestore
import com.inacap.newsapp.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var adapter: NewsAdapter
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarHome)

        binding.rvNews.layoutManager = LinearLayoutManager(this)

        // CORRECCIÓN AQUÍ: Agregamos ": Noticia" para que Kotlin sepa qué es
        adapter = NewsAdapter { noticia: Noticia ->
            val i = Intent(this, ViewNewsActivity::class.java)
            i.putExtra("titulo", noticia.titulo)
            i.putExtra("resumen", noticia.resumen)
            i.putExtra("contenido", noticia.contenido)
            i.putExtra("autor", noticia.autor)
            i.putExtra("fecha", noticia.fecha)
            startActivity(i)
        }
        binding.rvNews.adapter = adapter

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, AddNewsActivity::class.java))
        }

        loadNews()
    }

    private fun loadNews() {
        db.collection("noticias")
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    Toast.makeText(this, "Error cargando noticias", Toast.LENGTH_SHORT).show()
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    val list = ArrayList<Noticia>()
                    for (document in snapshot) {
                        // Asegúrate de que tu clase Noticia tenga un constructor vacío
                        // (que ya lo tiene si usaste los valores por defecto = "")
                        val noticia = document.toObject(Noticia::class.java)
                        list.add(noticia)
                    }
                    adapter.setItems(list)
                }
            }
    }
}
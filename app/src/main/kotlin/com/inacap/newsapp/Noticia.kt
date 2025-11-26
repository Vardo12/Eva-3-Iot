package com.inacap.newsapp
data class Noticia(
    val titulo: String = "",      // <--- ¡Tiene que tener esto!
    val resumen: String = "",
    val contenido: String = "",
    val autor: String = "",
    val fecha: String = ""
)
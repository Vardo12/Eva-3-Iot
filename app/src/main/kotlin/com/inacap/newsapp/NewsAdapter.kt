package com.inacap.newsapp

import android.R
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NewsAdapter(private val onClick: (Noticia) -> Unit) :
    RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    private var items: List<Noticia> = ArrayList()

    fun setItems(items: List<Noticia>) {
        this.items = items
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.simple_list_item_2, parent, false)
        return NewsViewHolder(view)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        holder.bind(items[position], onClick)
    }

    override fun getItemCount(): Int = items.size

    class NewsViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val titulo: TextView = view.findViewById(R.id.text1)
        private val resumen: TextView = view.findViewById(R.id.text2)

        fun bind(noticia: Noticia, onClick: (Noticia) -> Unit) {
            titulo.text = noticia.titulo
            resumen.text = noticia.resumen
            itemView.setOnClickListener { onClick(noticia) }
        }
    }
}
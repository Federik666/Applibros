package com.example.applibros.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.applibros.R
import com.example.applibros.model.Libro

class LibroAdapter(
    private val lista: List<Libro>,
    private val onEditarClick: (Libro) -> Unit,
    private val onEliminarClick: (Libro) -> Unit
) : RecyclerView.Adapter<LibroAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titulo: TextView = view.findViewById(R.id.txtTitulo)
        val autor: TextView = view.findViewById(R.id.txtAutor)
        val codigo: TextView = view.findViewById(R.id.txtCodigo)
        val btnEditar: Button = view.findViewById(R.id.btnEditar)
        val btnEliminar: Button = view.findViewById(R.id.btnEliminar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_libro, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = lista.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val libro = lista[position]

        holder.titulo.text = libro.titulo
        holder.autor.text = "Autor: ${libro.autor}"
        holder.codigo.text = "Código: ${libro.codigo}"

        holder.btnEditar.setOnClickListener {
            onEditarClick(libro)
        }

        holder.btnEliminar.setOnClickListener {
            onEliminarClick(libro)
        }
    }
}
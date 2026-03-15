package com.example.applibros

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.applibros.adapter.LibroAdapter
import com.example.applibros.model.Libro
import com.example.applibros.network.RetrofitClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: LibroAdapter
    private lateinit var btnAgregarLibro: Button
    private val lista = mutableListOf<Libro>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recycler = findViewById(R.id.recyclerLibros)
        btnAgregarLibro = findViewById(R.id.btnAgregarLibro)

        recycler.layoutManager = LinearLayoutManager(this)

        adapter = LibroAdapter(
            lista = lista,
            onEditarClick = { libro ->
                val intent = Intent(this, EditarLibroActivity::class.java)
                intent.putExtra("id", libro.id)
                intent.putExtra("titulo", libro.titulo)
                intent.putExtra("codigo", libro.codigo)
                intent.putExtra("editorial", libro.editorial)
                intent.putExtra("autor", libro.autor)
                intent.putExtra("anio", libro.anio)
                startActivity(intent)
            },
            onEliminarClick = { libro ->
                eliminarLibro(libro)
            }
        )

        recycler.adapter = adapter

        btnAgregarLibro.setOnClickListener {
            val intent = Intent(this, RegistrarLibroActivity::class.java)
            startActivity(intent)
        }

        cargarLibros()
    }

    override fun onResume() {
        super.onResume()
        cargarLibros()
    }

    private fun cargarLibros() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = RetrofitClient.api.getLibros()

                withContext(Dispatchers.Main) {
                    lista.clear()
                    lista.addAll(response.data)
                    adapter.notifyDataSetChanged()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@MainActivity,
                        "Error: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    private fun eliminarLibro(libro: Libro) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                RetrofitClient.api.eliminarLibro(libro.id)

                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@MainActivity,
                        "Libro eliminado correctamente",
                        Toast.LENGTH_SHORT
                    ).show()
                    cargarLibros()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@MainActivity,
                        "Error al eliminar: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}
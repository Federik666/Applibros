package com.example.applibros

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.applibros.model.Libro
import com.example.applibros.network.RetrofitClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RegistrarLibroActivity : ComponentActivity() {

    private lateinit var etTitulo: EditText
    private lateinit var etCodigo: EditText
    private lateinit var etEditorial: EditText
    private lateinit var etAutor: EditText
    private lateinit var etAnio: EditText
    private lateinit var btnGuardar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registrar_libro)

        etTitulo = findViewById(R.id.etTitulo)
        etCodigo = findViewById(R.id.etCodigo)
        etEditorial = findViewById(R.id.etEditorial)
        etAutor = findViewById(R.id.etAutor)
        etAnio = findViewById(R.id.etAnio)
        btnGuardar = findViewById(R.id.btnGuardar)

        btnGuardar.setOnClickListener {

            val titulo = etTitulo.text.toString().trim()
            val codigo = etCodigo.text.toString().trim()
            val editorial = etEditorial.text.toString().trim()
            val autor = etAutor.text.toString().trim()
            val anio = etAnio.text.toString().trim()

            if (titulo.isEmpty() || codigo.isEmpty() || editorial.isEmpty() || autor.isEmpty() || anio.isEmpty()) {

                Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()

            } else {

                val libro = Libro(
                    id = 0,
                    titulo = titulo,
                    codigo = codigo,
                    editorial = editorial,
                    autor = autor,
                    anio = anio
                )

                guardarLibro(libro)
            }
        }
    }

    private fun guardarLibro(libro: Libro) {

        CoroutineScope(Dispatchers.IO).launch {

            try {

                RetrofitClient.api.crearLibro(libro)

                withContext(Dispatchers.Main) {

                    Toast.makeText(
                        this@RegistrarLibroActivity,
                        "Libro registrado correctamente",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }

            } catch (e: Exception) {

                withContext(Dispatchers.Main) {

                    Toast.makeText(
                        this@RegistrarLibroActivity,
                        "Error: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}
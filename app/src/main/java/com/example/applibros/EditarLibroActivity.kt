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

class EditarLibroActivity : ComponentActivity() {

    private lateinit var etTitulo: EditText
    private lateinit var etCodigo: EditText
    private lateinit var etEditorial: EditText
    private lateinit var etAutor: EditText
    private lateinit var etAnio: EditText
    private lateinit var btnActualizar: Button

    private var idLibro: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editar_libro)

        etTitulo = findViewById(R.id.etTituloEditar)
        etCodigo = findViewById(R.id.etCodigoEditar)
        etEditorial = findViewById(R.id.etEditorialEditar)
        etAutor = findViewById(R.id.etAutorEditar)
        etAnio = findViewById(R.id.etAnioEditar)
        btnActualizar = findViewById(R.id.btnActualizar)

        idLibro = intent.getIntExtra("id", 0)
        val titulo = intent.getStringExtra("titulo") ?: ""
        val codigo = intent.getStringExtra("codigo") ?: ""
        val editorial = intent.getStringExtra("editorial") ?: ""
        val autor = intent.getStringExtra("autor") ?: ""
        val anio = intent.getStringExtra("anio") ?: ""

        etTitulo.setText(titulo)
        etCodigo.setText(codigo)
        etEditorial.setText(editorial)
        etAutor.setText(autor)
        etAnio.setText(anio)

        btnActualizar.setOnClickListener {
            actualizarLibro()
        }
    }

    private fun actualizarLibro() {
        val titulo = etTitulo.text.toString().trim()
        val codigo = etCodigo.text.toString().trim()
        val editorial = etEditorial.text.toString().trim()
        val autor = etAutor.text.toString().trim()
        val anio = etAnio.text.toString().trim()

        if (titulo.isEmpty() || codigo.isEmpty() || editorial.isEmpty() || autor.isEmpty() || anio.isEmpty()) {
            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        val libroActualizado = Libro(
            id = idLibro,
            titulo = titulo,
            codigo = codigo,
            editorial = editorial,
            autor = autor,
            anio = anio
        )

        CoroutineScope(Dispatchers.IO).launch {
            try {
                RetrofitClient.api.actualizarLibro(idLibro, libroActualizado)

                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@EditarLibroActivity,
                        "Libro actualizado correctamente",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@EditarLibroActivity,
                        "Error al actualizar: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}
package com.example.guiaanimalesexoticos

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val lista = findViewById<ListView>(R.id.listaAnimales)

        val animales = arrayOf(
            "🦎 Camaleón - Reptil que cambia de color.",
            "🐍 Pitón Real - Serpiente exótica y popular como mascota.",
            "🦜 Guacamaya Azul - Ave tropical muy colorida.",
            "🦔 Erizo Africano - Pequeño mamífero exótico.",
            "🦂 Escorpión Emperador - Insecto exótico venenoso."
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            animales
        )

        lista.adapter = adapter
    }
}

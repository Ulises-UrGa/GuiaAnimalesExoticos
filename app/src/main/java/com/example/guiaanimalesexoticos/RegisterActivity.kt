package com.example.guiaanimalesexoticos

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val usuario = findViewById<EditText>(R.id.etNuevoUsuario)
        val password = findViewById<EditText>(R.id.etNuevaPassword)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        btnRegistrar.setOnClickListener {

            if (usuario.text.isNotEmpty() && password.text.isNotEmpty()) {

                val intent = Intent(this, ConsentActivity::class.java)
                intent.putExtra("usuario", usuario.text.toString())
                intent.putExtra("password", password.text.toString())

                startActivity(intent)

            } else {
                Toast.makeText(this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT).show()
            }
        }
    }
}

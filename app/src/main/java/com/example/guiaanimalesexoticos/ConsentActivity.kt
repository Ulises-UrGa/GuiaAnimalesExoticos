package com.example.guiaanimalesexoticos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ConsentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_consent)

        val btnAceptar = findViewById<Button>(R.id.btnAceptar)

        val usuario = intent.getStringExtra("usuario")
        val password = intent.getStringExtra("password")

        btnAceptar.setOnClickListener {

            Toast.makeText(this,
                "Cuenta creada correctamente",
                Toast.LENGTH_SHORT).show()

            val intentLogin = Intent(this, LoginActivity::class.java)
            startActivity(intentLogin)
            finish()
        }
    }
}

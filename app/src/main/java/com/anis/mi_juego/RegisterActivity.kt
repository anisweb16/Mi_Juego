package com.anis.mi_juego

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etEdad = findViewById<EditText>(R.id.etEdad)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val spNivel = findViewById<Spinner>(R.id.spNivel)
        val rgColor = findViewById<RadioGroup>(R.id.rgColor)
        val cbReglas = findViewById<CheckBox>(R.id.cbReglas)
        val btnCrear = findViewById<Button>(R.id.btnCrear)

        // Remplir Spinner
        val opciones = arrayOf("Principiante", "Intermedio", "Experto")
        spNivel.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, opciones)

        btnCrear.setOnClickListener {

            val nombre = etNombre.text.toString()

            if (nombre.isNotEmpty() && cbReglas.isChecked) {

                val intent = Intent(this, LoginActivity::class.java)
                intent.putExtra("usuario", nombre)

                startActivity(intent)
                finish()
            }
        }
    }
}

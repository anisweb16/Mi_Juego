package com.anis.mi_juego

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var txtUsuario: TextView
    private lateinit var btnJugar: Button
    private lateinit var btnCrearUsuario: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // --- Références ---
        txtUsuario = findViewById(R.id.txtUsuario)
        btnJugar = findViewById(R.id.btnJugar)
        btnCrearUsuario = findViewById(R.id.btnCrearUsuario)

        // --- Désactiver JUGAR au début ---
        btnJugar.isEnabled = false

        // --- Recevoir nom depuis RegisterActivity ---
        val nombre = intent.getStringExtra("usuario")

        if (nombre != null) {
            txtUsuario.text = "USUARIO: $nombre"
            btnJugar.isEnabled = true
            btnJugar.setBackgroundResource(R.drawable.btn_green_enabled)
        }

        // --- Aller au formulaire ---
        btnCrearUsuario.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        // --- Aller au jeu ---
        btnJugar.setOnClickListener {
            val intent = Intent(this, ChessActivity::class.java)
            startActivity(intent)
        }
    }
}

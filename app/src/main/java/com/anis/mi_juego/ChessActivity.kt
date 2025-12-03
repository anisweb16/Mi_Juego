package com.anis.mi_juego

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class ChessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chess) // <-- le layout du jeu
    }
}

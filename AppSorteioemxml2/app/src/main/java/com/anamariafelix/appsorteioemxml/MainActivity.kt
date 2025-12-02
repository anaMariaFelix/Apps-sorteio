package com.anamariafelix.appsorteioemxml

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.anamariafelix.appsorteioemxml.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val participantes = listOf(
        "Ana", "João", "Andrey", "Ismael"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSorteio.setOnClickListener {
            realizarSorteio()
        }
    }

    private fun realizarSorteio() {
        val vencedor = participantes.random()

        binding.layoutVencedores.removeAllViews()

        val txt = TextView(this).apply {
            text = "O grande azarado é: $vencedor 🎉"
            textSize = 20f
            setTextColor(0xFF009688.toInt())
            setPadding(0, 20, 0, 20)
            setTypeface(typeface, android.graphics.Typeface.BOLD)
        }
        binding.layoutVencedores.addView(txt)

    }
}
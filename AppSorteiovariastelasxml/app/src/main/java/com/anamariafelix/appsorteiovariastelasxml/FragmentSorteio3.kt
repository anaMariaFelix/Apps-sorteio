package com.anamariafelix.appsorteiovariastelasxml

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import kotlin.collections.emptyList

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class FragmentSorteio3 : Fragment() {
    private val participantes = listOf("Ana", "João", "Andrey", "Ismael","Luana","Welligton",
                                        "Manuela","Francisco","Andre","Fernanda","Arnaldo","Gildo",
                                        "Gilmar","Antonio","Maria","Rita")

    private lateinit var resultado3: TextView
    private lateinit var btnSortear3: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_sorteio3, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        resultado3 = view.findViewById(R.id.resultado3)
        btnSortear3 = view.findViewById(R.id.btnSortear3)

        val listaTv = view.findViewById<TextView>(R.id.listaParticipantes)

        listaTv.text = participantes.joinToString("\n")

        btnSortear3.setOnClickListener {
            realizarSorteio()
        }
    }

    private fun realizarSorteio() {
        val vencedores = participantes.shuffled().take(3)

        val texto = buildString {
            append("\nVencedores:\n\n")

            vencedores.forEachIndexed { index, vencedor ->
                append("${index + 1}°: $vencedor\n")
            }
        }

        resultado3.text = texto
    }
}
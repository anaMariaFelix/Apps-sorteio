package com.anamariafelix.appsorteiovariastelasxml

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class FragmentSorteio1 : Fragment() {
    private val participantes = listOf("Ana", "João", "Andrey", "Ismael","Luana","Welligton",
                                        "Manuela","Francisco","Andre","Fernanda","Arnaldo","Gildo",
                                        "Gilmar","Antonio","Maria","Rita")

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_sorteio1, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val btnSortear1 = view.findViewById<Button>(R.id.btnSortear1)
        val resultado1 = view.findViewById<TextView>(R.id.resultado1)

        val listaTv = view.findViewById<TextView>(R.id.listaParticipantes)

        listaTv.text = participantes.joinToString("\n")

        btnSortear1.setOnClickListener {
            val vencedor = participantes.random()
            resultado1.text = "Vencedor: $vencedor 🎉"
        }
    }
}
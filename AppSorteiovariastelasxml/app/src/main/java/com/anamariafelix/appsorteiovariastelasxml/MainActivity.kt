package com.anamariafelix.appsorteiovariastelasxml

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import com.anamariafelix.appsorteiovariastelasxml.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val TAG = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tela inicial
        replaceFragment(FragmentSorteio1())

        // botão para tela 1
        binding.btnTela1.setOnClickListener {
            Log.d(TAG, "btnTela1 clicado")
            replaceFragment(FragmentSorteio1())
        }

        // botão para tela 3
        binding.btnTela3.setOnClickListener {
            Log.d(TAG, "btnTela3 clicado")
            replaceFragment(FragmentSorteio3())
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .setReorderingAllowed(true)
            .commitNow()
    }
}
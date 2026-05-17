package com.example.spinner

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MenuActivity : AppCompatActivity() {

    private lateinit var buttonProdutos: Button
    private lateinit var buttonLanchonete: Button
    private lateinit var buttonPapelaria: Button
    private lateinit var buttonCombustivel: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        buttonProdutos = findViewById(R.id.buttonProdutos)
        buttonLanchonete = findViewById(R.id.buttonLanchonete)
        buttonPapelaria = findViewById(R.id.buttonPapelaria)
        buttonCombustivel = findViewById(R.id.buttonCombustivel)

        buttonProdutos.setOnClickListener {
            startActivity(Intent(this, ProdutosActivity::class.java))
        }

        buttonLanchonete.setOnClickListener {
            startActivity(Intent(this, LanchoneteActivity::class.java))
        }

        buttonPapelaria.setOnClickListener {
            startActivity(Intent(this, PapelariaActivity::class.java))
        }

        buttonCombustivel.setOnClickListener {
            startActivity(Intent(this, CombustivelActivity::class.java))
        }
    }
}
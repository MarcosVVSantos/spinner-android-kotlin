package com.example.spinner

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProdutosActivity : AppCompatActivity() {

    private lateinit var spinnerProdutos: Spinner
    private lateinit var imageProduto: ImageView
    private lateinit var textPreco: TextView
    private lateinit var editQuantidade: EditText
    private lateinit var textResultado: TextView
    private lateinit var buttonCalcular: Button
    private lateinit var buttonVoltar: Button

    private val produtos = arrayOf("Tênis Nike 1", "Tênis Nike 2", "Tênis Nike 3")
    private val precos = doubleArrayOf(300.00, 500.00, 1000.00)

    private var posicaoAtual = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_produtos)

        spinnerProdutos = findViewById(R.id.spinnerProdutos)
        imageProduto = findViewById(R.id.imageProduto)
        textPreco = findViewById(R.id.textPreco)
        editQuantidade = findViewById(R.id.editQuantidade)
        textResultado = findViewById(R.id.textResultado)
        buttonCalcular = findViewById(R.id.buttonCalcular)
        buttonVoltar = findViewById(R.id.buttonVoltar)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            produtos
        )
        spinnerProdutos.adapter = adapter

        spinnerProdutos.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                posicaoAtual = position

                when (position) {
                    0 -> imageProduto.setImageResource(R.drawable.produto1)
                    1 -> imageProduto.setImageResource(R.drawable.produto2)
                    2 -> imageProduto.setImageResource(R.drawable.produto3)
                }

                textPreco.text = "Preço Unitário: R$ %.2f".format(precos[position])
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        buttonCalcular.setOnClickListener {
            val quantidade = editQuantidade.text.toString()

            if (quantidade.isEmpty()) {
                Toast.makeText(this, "Digite a quantidade", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val total = precos[posicaoAtual] * quantidade.toInt()

            textResultado.text = "Total: R$ %.2f".format(total)
        }

        buttonVoltar.setOnClickListener {
            finish()
        }
    }
}
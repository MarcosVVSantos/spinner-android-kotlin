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

class PapelariaActivity : AppCompatActivity() {

    private lateinit var spinnerPapelaria: Spinner
    private lateinit var imageProduto: ImageView
    private lateinit var textPreco: TextView
    private lateinit var editQuantidade: EditText
    private lateinit var textResultado: TextView
    private lateinit var buttonCalcular: Button
    private lateinit var buttonVoltar: Button

    private val produtos = arrayOf("Caderno", "Caneta", "Marcador")
    private val precos = doubleArrayOf(25.00, 5.00, 12.00)

    private var posicaoAtual = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_papelaria)

        spinnerPapelaria = findViewById(R.id.spinnerPapelaria)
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
        spinnerPapelaria.adapter = adapter

        spinnerPapelaria.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                posicaoAtual = position

                when (position) {
                    0 -> imageProduto.setImageResource(R.drawable.caderno)
                    1 -> imageProduto.setImageResource(R.drawable.caneta)
                    2 -> imageProduto.setImageResource(R.drawable.marcador)
                }

                textPreco.text = "Preço Unitário: R$ %.2f".format(precos[position])
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        buttonCalcular.setOnClickListener {
            val quantidadeStr = editQuantidade.text.toString()

            if (quantidadeStr.isEmpty()) {
                Toast.makeText(this, "Digite a quantidade", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val quantidade = quantidadeStr.toInt()
            val subtotal = precos[posicaoAtual] * quantidade
            val taxa = subtotal * 0.10
            val total = subtotal + taxa

            textResultado.text = """
                Subtotal: R$ %.2f

                Taxa: R$ %.2f

                Total: R$ %.2f
            """.trimIndent().format(subtotal, taxa, total)
        }

        buttonVoltar.setOnClickListener {
            finish()
        }
    }
}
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

class LanchoneteActivity : AppCompatActivity() {

    private lateinit var spinnerLanches: Spinner
    private lateinit var imageLanche: ImageView
    private lateinit var textPreco: TextView
    private lateinit var editQuantidade: EditText
    private lateinit var textResultado: TextView
    private lateinit var buttonCalcular: Button
    private lateinit var buttonVoltar: Button

    private val lanches = arrayOf("Hambúrguer", "Pizza", "Salada")
    private val precos = doubleArrayOf(25.00, 40.00, 18.00)

    private var posicaoAtual = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lanchonete)

        spinnerLanches = findViewById(R.id.spinnerLanches)
        imageLanche = findViewById(R.id.imageLanche)
        textPreco = findViewById(R.id.textPreco)
        editQuantidade = findViewById(R.id.editQuantidade)
        textResultado = findViewById(R.id.textResultado)
        buttonCalcular = findViewById(R.id.buttonCalcular)
        buttonVoltar = findViewById(R.id.buttonVoltar)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            lanches
        )
        spinnerLanches.adapter = adapter

        spinnerLanches.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                posicaoAtual = position

                when (position) {
                    0 -> imageLanche.setImageResource(R.drawable.hamburguer)
                    1 -> imageLanche.setImageResource(R.drawable.pizza)
                    2 -> imageLanche.setImageResource(R.drawable.salada)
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
            val desconto = if (quantidade >= 3) subtotal * 0.05 else 0.0
            val total = subtotal - desconto

            textResultado.text = """
                Subtotal: R$ %.2f

                Desconto: R$ %.2f

                Total: R$ %.2f
            """.trimIndent().format(subtotal, desconto, total)
        }

        buttonVoltar.setOnClickListener {
            finish()
        }
    }
}
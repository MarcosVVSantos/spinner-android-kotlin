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

class CombustivelActivity : AppCompatActivity() {

    private lateinit var spinnerCombustivel: Spinner
    private lateinit var imageCombustivel: ImageView
    private lateinit var textPreco: TextView
    private lateinit var editLitros: EditText
    private lateinit var textResultado: TextView
    private lateinit var buttonCalcular: Button
    private lateinit var buttonVoltar: Button

    private val combustiveis = arrayOf("Gasolina", "Etanol", "Diesel")
    private val precos = doubleArrayOf(6.49, 4.29, 5.99)

    private var posicaoAtual = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_combustivel)

        spinnerCombustivel = findViewById(R.id.spinnerCombustivel)
        imageCombustivel = findViewById(R.id.imageCombustivel)
        textPreco = findViewById(R.id.textPreco)
        editLitros = findViewById(R.id.editLitros)
        textResultado = findViewById(R.id.textResultado)
        buttonCalcular = findViewById(R.id.buttonCalcular)
        buttonVoltar = findViewById(R.id.buttonVoltar)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            combustiveis
        )
        spinnerCombustivel.adapter = adapter

        spinnerCombustivel.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                posicaoAtual = position

                when (position) {
                    0 -> imageCombustivel.setImageResource(R.drawable.gasolina)
                    1 -> imageCombustivel.setImageResource(R.drawable.etanol)
                    2 -> imageCombustivel.setImageResource(R.drawable.diesel)
                }

                textPreco.text = "Preço por litro: R$ %.2f".format(precos[position])
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        buttonCalcular.setOnClickListener {
            val litrosStr = editLitros.text.toString()

            if (litrosStr.isEmpty()) {
                Toast.makeText(this, "Digite os litros", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val litros = litrosStr.toDouble()
            val total = litros * precos[posicaoAtual]

            textResultado.text = "Valor Total: R$ %.2f".format(total)
        }

        buttonVoltar.setOnClickListener {
            finish()
        }
    }
}
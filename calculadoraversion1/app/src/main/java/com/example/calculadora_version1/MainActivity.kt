package com.example.calculadora_version1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculadora_version1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val calculo = binding.calculo

        binding.um.setOnClickListener {
            calculo.append("1")
        }

        binding.dois.setOnClickListener {
            calculo.append("2")
        }

        binding.tres.setOnClickListener {
            calculo.append("3")
        }

        binding.quatro.setOnClickListener {
            calculo.append("4")
        }

        binding.cinco.setOnClickListener {
            calculo.append("5")
        }

        binding.seis.setOnClickListener {
            calculo.append("6")
        }

        binding.sete.setOnClickListener {
            calculo.append("7")
        }

        binding.oito.setOnClickListener {
            calculo.append("8")
        }

        binding.nove.setOnClickListener {
            calculo.append("9")
        }

        binding.parenteseAbrindo.setOnClickListener {
            calculo.append("(")
        }

        binding.parenteseFechando.setOnClickListener {
            calculo.append(")")
        }

        binding.divisao.setOnClickListener {
            calculo.append("/")
        }

        binding.multiplicacao.setOnClickListener {
            calculo.append("*")
        }

        binding.subtracao.setOnClickListener {
            calculo.append("-")
        }

        binding.adicao.setOnClickListener {
            calculo.append("+")
        }

        binding.ponto.setOnClickListener {
            calculo.append(".")
        }

        binding.zero.setOnClickListener {
            calculo.append("0")
        }

        binding.apagar.setOnClickListener {
            calculo.text = calculo.text.dropLast(1)
        }

        binding.ce.setOnClickListener {
            calculo.text = ""
            binding.resultado.text = ""
        }

        binding.igual.setOnClickListener {
            val resultadoCalculado = Expression(calculo.text.toString()).calculate()

            if (resultadoCalculado.isNaN()){
                binding.resultado.text = "Expressão inválida"
            }else{
                binding.resultado.text = resultadoCalculado.toString()
            }

        }




    }
}
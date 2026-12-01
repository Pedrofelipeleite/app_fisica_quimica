package com.example.appfisicaquimica

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

abstract class ExerciseActivity : Activity() {
    protected abstract val layoutResource: Int
    protected abstract val inputIds: IntArray
    protected open val requiredInputCount: Int
        get() = inputIds.size

    protected abstract fun calculate(values: DoubleArray): String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(layoutResource)

        findViewById<Button>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<Button>(R.id.btnCalculate).setOnClickListener { calculateAndShowResult() }
    }

    private fun calculateAndShowResult() {
        val resultView = findViewById<TextView>(R.id.txtResult)
        val fields = inputIds.map { findViewById<EditText>(it) }
        val rawValues = fields.map { it.text.toString().trim() }
        val filledCount = rawValues.count { it.isNotEmpty() }

        if (filledCount != requiredInputCount) {
            resultView.text = if (requiredInputCount < inputIds.size) {
                "Preencha exatamente $requiredInputCount valores e deixe um campo em branco."
            } else {
                "Preencha todos os campos."
            }
            return
        }

        try {
            val values = rawValues.map { raw ->
                if (raw.isEmpty()) {
                    Double.NaN
                } else {
                    val parsed = raw.replace(',', '.').toDoubleOrNull()
                        ?: throw IllegalArgumentException("Digite apenas valores numéricos válidos.")
                    if (!parsed.isFinite()) {
                        throw IllegalArgumentException("Os valores precisam ser números finitos.")
                    }
                    parsed
                }
            }.toDoubleArray()

            resultView.text = calculate(values)
        } catch (error: IllegalArgumentException) {
            resultView.text = error.message ?: "Não foi possível calcular com esses valores."
        }
    }

    protected fun format(value: Double): String {
        if (!value.isFinite()) {
            throw IllegalArgumentException("O resultado não é um número finito.")
        }
        return DecimalFormat("0.####", DecimalFormatSymbols.getInstance(Locale.getDefault()))
            .format(value)
    }

    protected fun divide(numerator: Double, denominator: Double): Double {
        if (denominator == 0.0) {
            throw IllegalArgumentException("O divisor não pode ser zero.")
        }
        return numerator / denominator
    }
}

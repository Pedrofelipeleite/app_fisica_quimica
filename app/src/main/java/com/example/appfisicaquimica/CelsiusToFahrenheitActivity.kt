package com.example.appfisicaquimica

class CelsiusToFahrenheitActivity : ExerciseActivity() {
    override val layoutResource = R.layout.activity_celsius_to_fahrenheit
    override val inputIds = intArrayOf(R.id.input1)

    override fun calculate(values: DoubleArray): String {
        val fahrenheit = (9.0 * values[0] + 160.0) / 5.0
        return "Temperatura: ${format(fahrenheit)} °F"
    }
}

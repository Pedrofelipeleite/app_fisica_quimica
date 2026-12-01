package com.example.appfisicaquimica

class FahrenheitToCelsiusActivity : ExerciseActivity() {
    override val layoutResource = R.layout.activity_fahrenheit_to_celsius
    override val inputIds = intArrayOf(R.id.input1)

    override fun calculate(values: DoubleArray): String {
        val celsius = 5.0 * (values[0] - 32.0) / 9.0
        return "Temperatura: ${format(celsius)} °C"
    }
}

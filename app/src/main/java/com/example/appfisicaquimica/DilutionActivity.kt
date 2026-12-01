package com.example.appfisicaquimica

class DilutionActivity : ExerciseActivity() {
    override val layoutResource = R.layout.activity_dilution
    override val inputIds = intArrayOf(R.id.input1, R.id.input2, R.id.input3, R.id.input4)
    override val requiredInputCount = 3

    override fun calculate(values: DoubleArray): String {
        val c1 = values[0]
        val v1 = values[1]
        val c2 = values[2]
        val v2 = values[3]
        val (variable, result) = when {
            c1.isNaN() -> "C₁" to divide(c2 * v2, v1)
            v1.isNaN() -> "V₁" to divide(c2 * v2, c1)
            c2.isNaN() -> "C₂" to divide(c1 * v1, v2)
            else -> "V₂" to divide(c1 * v1, c2)
        }
        return "$variable = ${format(result)}"
    }
}

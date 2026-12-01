package com.example.appfisicaquimica

import kotlin.math.sqrt

class TorricelliActivity : ExerciseActivity() {
    override val layoutResource = R.layout.activity_torricelli
    override val inputIds = intArrayOf(R.id.input1, R.id.input2, R.id.input3)

    override fun calculate(values: DoubleArray): String {
        val velocitySquared = values[0] * values[0] + 2.0 * values[1] * values[2]
        if (velocitySquared < 0.0) {
            return "v² = ${format(velocitySquared)}. Não existe raiz real para v com esses valores."
        }
        val velocity = format(sqrt(velocitySquared))
        return "v² = ${format(velocitySquared)}\nv = ±$velocity (raiz principal: $velocity)"
    }
}

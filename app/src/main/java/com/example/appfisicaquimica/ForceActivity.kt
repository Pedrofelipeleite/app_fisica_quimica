package com.example.appfisicaquimica

class ForceActivity : ExerciseActivity() {
    override val layoutResource = R.layout.activity_force
    override val inputIds = intArrayOf(R.id.input1, R.id.input2)

    override fun calculate(values: DoubleArray): String {
        val force = values[0] * values[1]
        return "Força: ${format(force)} N"
    }
}

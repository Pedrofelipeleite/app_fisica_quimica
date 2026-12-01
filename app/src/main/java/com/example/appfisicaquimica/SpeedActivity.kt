package com.example.appfisicaquimica

class SpeedActivity : ExerciseActivity() {
    override val layoutResource = R.layout.activity_speed
    override val inputIds = intArrayOf(R.id.input1, R.id.input2)

    override fun calculate(values: DoubleArray): String {
        val speed = divide(values[0], values[1])
        return "Velocidade: ${format(speed)} m/s"
    }
}

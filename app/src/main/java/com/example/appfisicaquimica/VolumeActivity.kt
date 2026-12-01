package com.example.appfisicaquimica

class VolumeActivity : ExerciseActivity() {
    override val layoutResource = R.layout.activity_volume
    override val inputIds = intArrayOf(R.id.input1, R.id.input2, R.id.input3)

    override fun calculate(values: DoubleArray): String {
        val volume = values[0] * values[1] * values[2]
        return "Volume: ${format(volume)} unidades³"
    }
}

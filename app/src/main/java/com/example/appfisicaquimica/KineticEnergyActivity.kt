package com.example.appfisicaquimica

class KineticEnergyActivity : ExerciseActivity() {
    override val layoutResource = R.layout.activity_kinetic_energy
    override val inputIds = intArrayOf(R.id.input1, R.id.input2)

    override fun calculate(values: DoubleArray): String {
        val energy = values[0] * values[1] * values[1] / 2.0
        return "Energia cinética: ${format(energy)} J"
    }
}

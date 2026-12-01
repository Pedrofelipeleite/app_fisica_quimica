package com.example.appfisicaquimica

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button

class MenuActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        bindExercise(R.id.btnSpeed, SpeedActivity::class.java)
        bindExercise(R.id.btnForce, ForceActivity::class.java)
        bindExercise(R.id.btnKineticEnergy, KineticEnergyActivity::class.java)
        bindExercise(R.id.btnFahrenheitToCelsius, FahrenheitToCelsiusActivity::class.java)
        bindExercise(R.id.btnCelsiusToFahrenheit, CelsiusToFahrenheitActivity::class.java)
        bindExercise(R.id.btnVolume, VolumeActivity::class.java)
        bindExercise(R.id.btnTorricelli, TorricelliActivity::class.java)
        bindExercise(R.id.btnDilution, DilutionActivity::class.java)
    }

    private fun bindExercise(buttonId: Int, activityClass: Class<out Activity>) {
        findViewById<Button>(buttonId).setOnClickListener {
            startActivity(Intent(this, activityClass))
        }
    }
}

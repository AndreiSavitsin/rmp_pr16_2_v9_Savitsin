package com.example.rmp_pr16_2_v9_savitsin

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.TextView

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val yourCityText = findViewById<TextView>(R.id.yourCity)
        val yourTemperatureText = findViewById<TextView>(R.id.yourTemperature)

        val city = intent.getStringExtra("CITY")
        val temperature = intent.getStringExtra("TEMPERATURE")

        yourCityText.text = city
        yourTemperatureText.text = temperature
    }
    fun Back(view: View)
    {
        val intent = Intent(this,MainActivity::class.java)
        startActivity(intent)
    }
}
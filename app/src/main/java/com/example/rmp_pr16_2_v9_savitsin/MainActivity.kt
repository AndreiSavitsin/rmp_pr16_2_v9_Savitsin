package com.example.rmp_pr16_2_v9_savitsin

import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import android.widget.Spinner
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    lateinit var spinner: Spinner
    lateinit var temperatureEdit: EditText

    lateinit var pref: SharedPreferences
    lateinit var editor: SharedPreferences.Editor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinner = findViewById(R.id.action_bar_spinner)
        temperatureEdit = findViewById(R.id.temperature)

        pref = getSharedPreferences("WeatherData", MODE_PRIVATE)
        editor = pref.edit()

        loadLastData()
    }
    fun Add(view: View)
    {
        val selectedCity = spinner.selectedItem.toString()

        val temperature = temperatureEdit.text.toString()

        editor.putString("lastCity", selectedCity)
        editor.putString("lastTemperature", temperature)
        editor.apply()

        val intent = Intent(this, MainActivity2::class.java)

        intent.putExtra("CITY", selectedCity)
        intent.putExtra("TEMPERATURE", temperature)

        startActivity(intent)
    }

    fun Reset(view: View) {
        editor.clear()
        editor.apply()
        temperatureEdit.text.clear()
        spinner.setSelection(0)
    }

    private fun loadLastData() {
        val lastCity = pref.getString("lastCity", "")
        val lastTemperature = pref.getString("lastTemperature", "")

        if (lastCity != "") {
            val adapter = spinner.adapter
            for (i in 0 until adapter.count) {
                if (adapter.getItem(i).toString() == lastCity) {
                    spinner.setSelection(i)
                    break
                }
            }
        }

        if (lastTemperature != "") {
            temperatureEdit.setText(lastTemperature)
        }
    }
}
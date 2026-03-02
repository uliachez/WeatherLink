package com.example.weatherlink

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    data class City(val name: String, val code: String)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val citySpinner = findViewById<Spinner>(R.id.citySpinner)
        val periodGroup = findViewById<RadioGroup>(R.id.periodGroup)
        val button = findViewById<Button>(R.id.openButton)

        val cities = listOf(
            City("Москва", "weather-moscow-4368"),
            City("Санкт-Петербург", "weather-saint-petersburg-4079"),
            City("Новосибирск", "weather-novosibirsk-4690"),
            City("Екатеринбург", "weather-yekaterinburg-4517"),
            City("Казань", "weather-kazan-4364"),
            City("Нижний Новгород", "weather-nizhny-novgorod-4355"),
            City("Челябинск", "weather-chelyabinsk-4565"),
            City("Самара", "weather-samara-4618"),
            City("Омск", "weather-omsk-4578"),
            City("Ростов-на-Дону", "weather-rostov-na-donu-5110")
        )

        citySpinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            cities.map { it.name }
        )

        button.setOnClickListener {

            val selectedCity = cities[citySpinner.selectedItemPosition]

            val period = when (periodGroup.checkedRadioButtonId) {
                R.id.radio3days -> "3-days/"
                R.id.radio10days -> "10-days/"
                else -> ""
            }

            val url = "https://www.gismeteo.ru/${selectedCity.code}/$period"

            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }
}
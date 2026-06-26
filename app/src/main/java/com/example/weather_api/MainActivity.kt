package com.example.weather_api

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val API_KEY = "23aeb78c978d2c29c95a66654a98536b"  // ← paste your key here

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etCity      = findViewById<TextInputEditText>(R.id.etCityName)
        val btnSearch   = findViewById<Button>(R.id.btnGetWeather)
        val tvTemp      = findViewById<TextView>(R.id.tvTemperature)
        val tvHumidity  = findViewById<TextView>(R.id.tvHumidity)
        val tvWeather   = findViewById<TextView>(R.id.tvWeather)
        val tvError     = findViewById<TextView>(R.id.tvError)

        btnSearch.setOnClickListener {
            val city = etCity.text.toString().trim()

            if (city.isEmpty()) {
                Toast.makeText(this, "Please enter a city name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Call API using coroutine (runs in background, safe on main thread)
            lifecycleScope.launch {
                try {
                    val response = RetrofitInstance.api.getWeather(city, API_KEY)

                    if (response.isSuccessful) {
                        val data = response.body()!!
                        tvError.visibility = View.GONE

                        tvTemp.text     = "Temperature: ${data.main.temp} °C"
                        tvHumidity.text = "Humidity: ${data.main.humidity} %"
                        tvWeather.text  = "Weather: ${data.weather[0].description}"

                    } else {
                        // City not found or bad key
                        tvError.visibility = View.VISIBLE
                        tvError.text = "City not found. Check spelling."
                    }

                } catch (e: Exception) {
                    tvError.visibility = View.VISIBLE
                    tvError.text = "Error: ${e.message}"
                }
            }
        }
    }
}
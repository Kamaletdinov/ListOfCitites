package com.example.listofcities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.example.listofcities.data.City
import com.example.listofcities.data.CityStorage

class MainActivity : ComponentActivity() {

    private val storage = CityStorage()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var cities = remember {
                mutableStateListOf<City>().apply {
                    addAll(storage.load(this@MainActivity))
                }
            }

            MaterialTheme {

                CityScreen(

                    cities = cities,

                    onAdd = {
                        cities.add(City(it))
                        storage.save(this, cities)
                    },

                    onDelete = {
                        cities.remove(it)
                        storage.save(this, cities)
                    },

                    onToggle = {
                        val index = cities.indexOf(it)
                        cities[index] =
                            cities[index].copy(
                                visited = !cities[index].visited
                            )
                        storage.save(this, cities)
                    }
                )
            }
        }
    }
}
package com.example.listofcities

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.listofcities.data.City
import androidx.compose.foundation.layout.fillMaxWidth

@Composable
fun CityItem(
    city: City,
    onDelete:(City)->Unit,
    onToggle:(City)->Unit
){

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)

    ){

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement =
                Arrangement.SpaceBetween

        ){

            Row(
                modifier = Modifier.weight(1f)
            ){

                Checkbox(
                    checked = city.visited,
                    onCheckedChange = {
                        onToggle(city)
                    }
                )

                Text(
                    text = city.name
                )

            }

            Button(
                onClick = {
                    onDelete(city)
                }
            ){
                Text("Удалить")
            }
        }
    }
}
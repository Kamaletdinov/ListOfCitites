package com.example.listofcities

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.listofcities.data.City
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding

@Composable
fun CityScreen(
    cities: List<City>,
    onAdd:(String)->Unit,
    onDelete:(City)->Unit,
    onToggle:(City)->Unit
){

    var text by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(16.dp)
    ){

        Row{

            TextField(
                value = text,
                onValueChange = {
                    text = it
                },
                modifier = Modifier.weight(1f)
            )

            Spacer(
                modifier = Modifier.width(8.dp)
            )

            Button(
                onClick = {
                    if(text.isNotBlank()){
                        onAdd(text)
                        text=""
                    }
                }
            ){
                Text("Добавить")
            }
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        LazyColumn{

            items(
                items = cities,
                key = { it.name }
            ){

                CityItem(
                    city = it,
                    onDelete = onDelete,
                    onToggle = onToggle
                )
            }
        }
    }
}
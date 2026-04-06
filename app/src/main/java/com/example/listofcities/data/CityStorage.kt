package com.example.listofcities.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class CityStorage {

    fun save(context: Context, list: List<City>) {

        val prefs = context.getSharedPreferences(
            "cities",
            Context.MODE_PRIVATE
        )

        val json = Gson().toJson(list)

        prefs.edit()
            .putString("list", json)
            .apply()
    }

    fun load(context: Context): MutableList<City> {

        val prefs = context.getSharedPreferences(
            "cities",
            Context.MODE_PRIVATE
        )

        val json = prefs.getString("list", null)

        return if(json != null){
            val type = object :
                TypeToken<MutableList<City>>() {}.type
            Gson().fromJson(json, type)
        } else {
            mutableListOf()
        }
    }
}
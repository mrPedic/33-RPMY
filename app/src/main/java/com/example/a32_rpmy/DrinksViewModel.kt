package com.example.a32_rpmy

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class DrinksViewModel(context: Context) : ViewModel() {
    private val dbHelper = DrinkDatabaseHelper(context)

    var drinks by mutableStateOf<List<Drink>>(emptyList())
        private set

    init {
        loadDrinks()
    }

    fun loadDrinks() {
        drinks = dbHelper.getAllDrinks()
    }
}

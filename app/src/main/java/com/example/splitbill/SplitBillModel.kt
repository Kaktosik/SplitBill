package com.example.splitbill

import android.widget.Button
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import androidx.compose.material3.Button
import androidx.compose.material3.Text

@Composable
fun MainScreen(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Home
    ){
        composable<Home> {
            HomeScreen(
                onSplit = {navController.navigate(Split)},
                onHistory = {navController.navigate(History)}
            )
        }
        composable<Split> {
            SplitScreen(onSave = {place, people, total -> })
        }
        composable<History> {
            HistoryScreen() {
            }
        }
    }
}

@Serializable
object Split

@Serializable
object History

@Serializable
object Home

data class Entry(val id: Int, val place: String, val people: Int, val total: Int)

@Composable
fun HomeScreen(onSplit: ()-> Unit, onHistory: () -> Unit){
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, Alignment.CenterHorizontally) {
       Button(onClick = {
           onSplit()
       }) { Text("Split Bill") }
        Button(onClick = {
            onHistory()
        }) {
            Text("History")
        }
    }
}

@Composable
fun SplitScreen(onSave: (place: String, people: Int, total: Int) -> Unit) {
    var billText by rememberSaveable { mutableStateOf("") }
    var tipPercent by rememberSaveable { mutableStateOf(10) }
    var people by rememberSaveable { mutableStateOf(2) }
    val bill = billText.toIntOrNull() ?: 0
    val total = bill + bill * tipPercent / 100
    // TODO: SplitContent(billText, tipPercent, people, total, total / people, callbacks...)
}

@Composable
fun HistoryScreen(entries: List<Entry>, onDelete: (Entry) -> Unit) {
    LazyColumn { /* TODO: items(entries, key = { it.id }) */ }
}

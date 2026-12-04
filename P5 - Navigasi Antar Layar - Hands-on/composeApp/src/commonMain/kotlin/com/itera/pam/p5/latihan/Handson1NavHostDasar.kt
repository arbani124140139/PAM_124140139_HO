package com.itera.pam.p5.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun Handson1Screen() {
    val navController = rememberNavController()

    // TODO 1: NavHost dengan startDestination "home"
    NavHost(navController = navController, startDestination = "home") {
        // TODO 2: route "home"
        composable("home") { HomeScreen(navController) }
        // TODO 3: route "detail"
        composable("detail") { DetailScreen(navController) }
    }
}

@Composable
private fun HomeScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Home Screen")
        Button(onClick = {
            // TODO 4: pindah ke detail
            navController.navigate("detail")
        }) {
            Text("Buka Detail")
        }
    }
}

@Composable
private fun DetailScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Screen")
        Button(onClick = {
            // TODO 5: kembali ke layar sebelumnya
            navController.popBackStack()
        }) {
            Text("< Kembali")
        }
    }
}
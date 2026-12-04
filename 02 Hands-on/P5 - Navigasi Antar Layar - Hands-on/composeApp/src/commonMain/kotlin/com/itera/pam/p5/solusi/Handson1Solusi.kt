package com.itera.pam.p5.solusi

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
fun Handson1ScreenSolusi() {
    val navController = rememberNavController()

    // startDestination = layar awal; tiap composable() mendaftarkan satu route.
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeSolusi(navController) }
        composable("detail") { DetailSolusi(navController) }
    }
}

@Composable
private fun HomeSolusi(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Home Screen")
        Button(onClick = { navController.navigate("detail") }) {
            Text("Buka Detail")
        }
    }
}

@Composable
private fun DetailSolusi(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Screen")
        Button(onClick = { navController.popBackStack() }) {
            Text("< Kembali")
        }
    }
}

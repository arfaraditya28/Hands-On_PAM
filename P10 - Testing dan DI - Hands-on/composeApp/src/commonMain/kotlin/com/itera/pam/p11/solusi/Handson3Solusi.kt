package com.itera.pam.p11.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Handson3ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Koin DI Module")
        Text("File lengkap: composeApp/src/commonTest/kotlin/com/itera/pam/p11/solusi/KoinModuleSolusiTest.kt")
        Text("Test memulai Koin dengan appModule, lalu memastikan Counter dan SessionLogger bisa di-resolve.")
    }
}

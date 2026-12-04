package com.itera.pam.p11.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Handson1ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Unit Test Dasar — Counter")
        Text("File lengkap: composeApp/src/commonTest/kotlin/com/itera/pam/p11/solusi/CounterSolusiTest.kt")
        Text("Tiga test: increment menambah nilai, decrement berhenti di 0, dan reset mengembalikan ke 0.")
    }
}

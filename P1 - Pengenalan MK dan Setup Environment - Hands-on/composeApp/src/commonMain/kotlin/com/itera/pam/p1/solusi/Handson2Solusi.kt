package com.itera.pam.p1.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Handson2ScreenSolusi() {
    // State Compose: setiap count berubah, UI otomatis recompose.
    var count by remember { mutableStateOf(0) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Counter")
        Text("Nilai: $count")

        Row {
            Button(onClick = { count++ }) { Text("+") }
            // Jangan sampai nilai counter negatif.
            Button(onClick = { if (count > 0) count-- }) { Text("-") }
        }
    }
}

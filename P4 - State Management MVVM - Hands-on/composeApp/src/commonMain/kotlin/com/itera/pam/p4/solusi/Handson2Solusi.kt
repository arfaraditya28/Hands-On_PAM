package com.itera.pam.p4.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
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
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Form dengan State Hoisting")

        LabeledTextFieldSolusi(
            label = "Name",
            value = name,
            onValueChange = { name = it }
        )
        LabeledTextFieldSolusi(
            label = "Email",
            value = email,
            onValueChange = { email = it }
        )

        Text("Hello, $name! Email: $email")
    }
}

// Stateless: semua state dipegang parent lewat value + onValueChange.
@Composable
private fun LabeledTextFieldSolusi(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth()
    )
}

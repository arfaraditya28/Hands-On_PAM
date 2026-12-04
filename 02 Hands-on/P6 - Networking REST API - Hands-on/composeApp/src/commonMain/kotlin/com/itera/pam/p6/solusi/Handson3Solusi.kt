package com.itera.pam.p6.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun Handson3ScreenSolusi() {
    val holder = remember { UserListStateHolderSolusi() }
    val state by holder.state.collectAsState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) { holder.load() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Loading/Error UI")

        when (val s = state) {
            is UiStateSolusi.Loading -> CircularProgressIndicator()

            is UiStateSolusi.Success -> LazyColumn(modifier = Modifier.height(320.dp)) {
                items(s.users, key = { it.id }) { user ->
                    Column(modifier = Modifier.padding(vertical = 4.dp)) {
                        Text(user.name)
                        Text(user.email, color = Color.Gray)
                    }
                }
            }

            is UiStateSolusi.Error -> {
                Text("Error: ${s.message}")
                // Tombol retry memanggil ulang load() di coroutine scope Compose.
                Button(onClick = { scope.launch { holder.load() } }) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}

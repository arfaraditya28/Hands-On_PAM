package com.itera.pam.p9.solusi

import androidx.compose.foundation.layout.Column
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
import com.itera.pam.p9.hasCameraPermission

@Composable
fun Handson2ScreenSolusi() {
    var granted by remember { mutableStateOf(hasCameraPermission()) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Permission Check")
        // Cek ulang membuat status izin bisa diperbarui tanpa restart aplikasi.
        Text(if (granted) "Status izin kamera: DIBERIKAN" else "Status izin kamera: DITOLAK")
        Text(
            if (granted) "Aplikasi boleh mengakses kamera."
            else "Aplikasi tidak boleh mengakses kamera. Minta izin lewat dialog sistem."
        )
        Button(onClick = { granted = hasCameraPermission() }) {
            Text("Cek Ulang Izin")
        }
    }
}

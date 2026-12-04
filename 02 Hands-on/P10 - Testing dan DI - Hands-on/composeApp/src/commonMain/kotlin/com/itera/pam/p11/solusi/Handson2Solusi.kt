package com.itera.pam.p11.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Handson2ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Test Double — Fake ClockProvider")
        Text("File lengkap: composeApp/src/commonTest/kotlin/com/itera/pam/p11/solusi/SessionLoggerSolusiTest.kt")
        Text("FakeClockProvider mendelegasikan ke TestTimeSource, jadi waktu hanya maju saat test memajukannya.")
    }
}

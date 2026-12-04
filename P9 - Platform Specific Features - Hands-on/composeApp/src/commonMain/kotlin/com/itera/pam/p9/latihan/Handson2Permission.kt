package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission   // TODO 1

@Composable
fun Handson2Screen() {
    // TODO 2: cek status izin kamera
    val granted = hasCameraPermission()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")

        // TODO 3: pesan berbeda tergantung status izin
        if (granted) {
            Text("Status izin kamera: DIIZINKAN. Aplikasi boleh memakai kamera.")
        } else {
            Text("Status izin kamera: DITOLAK. Aplikasi perlu meminta izin kamera dulu.")
        }

        Button(onClick = { /* simulasi tombol minta izin, di luar cakupan hands-on ini */ }) {
            Text("Simulasikan Minta Izin")
        }
    }
}
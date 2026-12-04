package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.vibrate   // TODO 1

@Composable
fun Handson1Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Getar Perangkat (expect/actual)")

        // TODO 2: panggil vibrate() saat tombol diklik
        Button(onClick = { vibrate() }) {
            Text("Getar!")
        }

        // TODO 3: penjelasan perilaku per platform
        Text("Android dan iOS: perangkat bergetar sungguhan.")
        Text("Desktop: tidak ada motor getar, hanya mencetak log ke console.")
    }
}
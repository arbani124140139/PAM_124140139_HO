package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.di.GreetingRepository   // TODO 2
import org.koin.compose.koinInject               // TODO 1

@Composable
fun Handson3Screen() {
    // TODO 3: ambil instance dari Koin
    val repository = koinInject<GreetingRepository>()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 3: Dependency Injection dengan Koin")

        // TODO 4: tampilkan hasil greeting()
        Text(repository.greeting())
    }
}
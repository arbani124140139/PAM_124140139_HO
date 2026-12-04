package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun Handson3Screen() {
    // TODO 1: state holder
    val holder = remember { UserListStateHolder() }

    // TODO 2: collect state
    val state by holder.state.collectAsState()

    // TODO 3: load sekali saat screen pertama muncul
    LaunchedEffect(Unit) { holder.load() }

    // TODO 4: scope untuk tombol retry
    val scope = rememberCoroutineScope()

    // TODO 5: tangani 3 kasus
    Column(modifier = Modifier.padding(16.dp)) {
        when (val s = state) {
            UiState.Loading -> CircularProgressIndicator()

            is UiState.Success -> LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(s.users, key = { it.id }) { user ->
                    Column {
                        Text(user.name)
                        Text(user.email)
                    }
                }
            }

            is UiState.Error -> Column {
                Text(s.message)
                Button(onClick = { scope.launch { holder.load() } }) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}
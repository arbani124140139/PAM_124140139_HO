package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn            // TAMBAHAN
import androidx.compose.foundation.lazy.items                 // TAMBAHAN
import androidx.compose.material3.Button                      // TAMBAHAN
import androidx.compose.material3.OutlinedTextField           // TAMBAHAN
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState                // TAMBAHAN
import androidx.compose.runtime.getValue                      // TAMBAHAN
import androidx.compose.runtime.mutableStateOf                // TAMBAHAN
import androidx.compose.runtime.remember                      // TAMBAHAN
import androidx.compose.runtime.setValue                      // TAMBAHAN
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

@Composable
fun Handson3Screen(database: AppDatabase) {
    // TODO 1: repository
    val repository = remember { CatatanRepository(database) }

    // TODO 2: collect Flow sebagai Compose state
    val catatanFlow = remember(repository) { repository.getAll() }
    val catatanList by catatanFlow.collectAsState(initial = emptyList())

    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Hands-on 3: Offline-First Catatan")

        // TODO 4: form tambah catatan
        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = isi,
            onValueChange = { isi = it },
            label = { Text("Isi") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                if (judul.isNotBlank()) {
                    repository.tambah(judul.trim(), isi.trim())
                    judul = ""
                    isi = ""
                }
            },
            enabled = judul.isNotBlank()
        ) {
            Text("Tambah")
        }

        // TODO 3: daftar catatan
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(catatanList, key = { it.id }) { catatan ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(catatan.judul)
                        Text(catatan.isi)
                    }
                    Button(onClick = { repository.hapus(catatan.id) }) {
                        Text("Hapus")
                    }
                }
            }
        }
    }
}
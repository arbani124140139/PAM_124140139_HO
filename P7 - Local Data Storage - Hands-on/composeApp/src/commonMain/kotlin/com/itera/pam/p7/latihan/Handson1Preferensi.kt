package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

private const val KEY_JUMLAH_DIBUKA = "jumlah_dibuka"

@Composable
fun Handson1Screen(database: AppDatabase) {
    var jumlah by remember { mutableStateOf(0L) }

    LaunchedEffect(Unit) {
        // TODO 1: baca nilai lama (default 0 kalau belum ada)
        val nilaiLama = database.preferensiQueries
            .selectByKey(KEY_JUMLAH_DIBUKA)
            .executeAsOneOrNull()?.prefValue?.toLongOrNull() ?: 0L

        // TODO 2: nilai baru = nilai lama + 1
        val nilaiBaru = nilaiLama + 1

        // TODO 3: simpan nilai baru
        database.preferensiQueries.upsert(KEY_JUMLAH_DIBUKA, nilaiBaru.toString())

        // TODO 4: update state agar UI menampilkan nilai baru
        jumlah =
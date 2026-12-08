package com.example.ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.R
import com.example.ucp2.modeldata.Hewan
import com.example.ucp2.viewmodel.DetailViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun HalamanDetail(
    onKembali: () -> Unit,
    onEdit: (Int) -> Unit,
    onKeLogin: () -> Unit,
    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s = viewModel.uiState

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(s.terhapus) { if (s.terhapus) onKembali() }
    LaunchedEffect(s.sesiHabis) { if (s.sesiHabis) onKeLogin() }

    Scaffold(
        topBar = {
            TernakTopAppBar(
                title = stringResource(R.string.title_detail),
                canNavigateBack = true,
                navigateUp = onKembali,
                actions = {
                    s.hewan?.let { h ->
                        IconButton(onClick = { onEdit(h.id) }) {
                            Icon(Icons.Default.Edit, stringResource(R.string.desc_edit))
                        }
                        IconButton(onClick = { viewModel.tampilDialogHapus(true) }) {
                            Icon(Icons.Default.Delete, stringResource(R.string.desc_hapus))
                        }
                    }
                }
            )
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when {
                s.isLoading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                s.error != null -> Text(
                    s.error,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.Center)
                )
                s.hewan != null -> IsiDetail(s.hewan)
            }
        }
    }

    if (s.dialogHapus) {
        AlertDialog(
            onDismissRequest = { viewModel.tampilDialogHapus(false) },
            title = { Text(stringResource(R.string.dialog_hapus_title)) },
            text = { Text(stringResource(R.string.dialog_hapus_message)) },
            confirmButton = {
                TextButton(onClick = viewModel::hapus) {
                    Text(stringResource(R.string.btn_hapus))
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.tampilDialogHapus(false) }) {
                    Text(stringResource(R.string.btn_batal))
                }
            }
        )
    }
}

@Composable
private fun IsiDetail(h: Hewan) {
    val rupiah = NumberFormat.getCurrencyInstance(Locale("in", "ID")).format(h.harga)
    val status = if (h.status == "terjual") R.string.status_terjual else R.string.status_tersedia

    Column(
        Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_screen))
            .verticalScroll(rememberScrollState())
    ) {
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(dimensionResource(R.dimen.padding_screen))) {
                BarisDetail(stringResource(R.string.label_nama), h.nama)
                BarisDetail(stringResource(R.string.label_jenis), h.jenis)
                BarisDetail(
                    stringResource(R.string.label_tanggal_lahir),
                    h.tanggalLahir ?: stringResource(R.string.label_kosong)
                )
                BarisDetail(stringResource(R.string.label_harga), rupiah)
                BarisDetail(stringResource(R.string.label_status), stringResource(status))
            }
        }
    }
}

@Composable
private fun BarisDetail(label: String, nilai: String) {
    Column(Modifier.padding(vertical = 6.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium)
        Text(nilai, style = MaterialTheme.typography.bodyLarge)
    }
}
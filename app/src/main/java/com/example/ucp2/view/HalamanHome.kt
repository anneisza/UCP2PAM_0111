package com.example.ucp2.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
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
import com.example.ucp2.viewmodel.HomeViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun HalamanHome(
    onTambah: () -> Unit,
    onDetail: (Int) -> Unit,
    onKeLogin: () -> Unit,
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s = viewModel.uiState

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(s.sesiHabis) { if (s.sesiHabis) onKeLogin() }

    Scaffold(
        topBar = {
            TernakTopAppBar(
                title = stringResource(R.string.title_home),
                canNavigateBack = false,
                actions = {
                    IconButton(onClick = viewModel::muat, enabled = !s.isLoading) {
                        Icon(
                            Icons.Default.Refresh,
                            contentDescription = stringResource(R.string.desc_refresh)
                        )
                    }
                    IconButton(onClick = viewModel::logout) {
                        Icon(
                            Icons.AutoMirrored.Filled.Logout,
                            contentDescription = stringResource(R.string.desc_logout)
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onTambah) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.desc_tambah))
            }
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .padding(dimensionResource(R.dimen.padding_screen))
        ) {
            OutlinedTextField(
                value = s.query,
                onValueChange = viewModel::onQueryChange,
                placeholder = { Text(stringResource(R.string.hint_search)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(dimensionResource(R.dimen.spacing_field)))

            when {
                s.isLoading -> Box(Modifier.fillMaxSize(), Alignment.Center) {
                    CircularProgressIndicator()
                }
                s.error != null -> Box(
                    Modifier.fillMaxSize(),
                    Alignment.Center
                ) {
                    Text(s.error, color = MaterialTheme.colorScheme.error)
                    Button(onClick = viewModel::muat) {
                        Text(stringResource(R.string.btn_coba_lagi))
                    }
                }
                s.daftarTampil.isEmpty() -> Box(Modifier.fillMaxSize(), Alignment.Center) {
                    Text(stringResource(R.string.msg_empty))
                }
                else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(s.daftarTampil, key = { it.id }) { hewan ->
                        KartuHewan(hewan, onClick = { onDetail(hewan.id) })
                    }
                }
            }
        }
    }
}

@Composable
private fun KartuHewan(hewan: Hewan, onClick: () -> Unit) {
    val rupiah = NumberFormat.getCurrencyInstance(Locale("in", "ID")).format(hewan.harga)
    val status = if (hewan.status == "terjual") R.string.status_terjual else R.string.status_tersedia

    Card(Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Column(Modifier.padding(dimensionResource(R.dimen.padding_screen))) {
            Text(hewan.nama, style = MaterialTheme.typography.titleMedium)
            Text(hewan.jenis, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(4.dp))
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                Text(rupiah)
                Text(stringResource(status))
            }
        }
    }
}
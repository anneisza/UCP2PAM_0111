package com.example.ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.R
import com.example.ucp2.viewmodel.EntryViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel

@Composable
fun HalamanEntry(
    onKembali: () -> Unit,
    onBerhasil: () -> Unit,
    onKeLogin: () -> Unit,
    viewModel: EntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s = viewModel.uiState

    LaunchedEffect(s.berhasil) { if (s.berhasil) onBerhasil() }
    LaunchedEffect(s.sesiHabis) { if (s.sesiHabis) onKeLogin() }

    Scaffold(
        topBar = {
            TernakTopAppBar(
                title = stringResource(R.string.title_entry),
                canNavigateBack = true,
                navigateUp = onKembali
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .padding(dimensionResource(R.dimen.padding_screen))
                .verticalScroll(rememberScrollState())
        ) {
            FormHewan(form = s.form, onChange = viewModel::onFormChange)

            if (s.fieldKosong) {
                Text(stringResource(R.string.msg_field_kosong), color = MaterialTheme.colorScheme.error)
            }
            if (s.hargaInvalid) {
                Text(stringResource(R.string.msg_harga_invalid), color = MaterialTheme.colorScheme.error)
            }
            s.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }

            Spacer(Modifier.height(dimensionResource(R.dimen.spacing_field)))
            Button(
                onClick = viewModel::simpan,
                enabled = !s.isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(R.dimen.button_height))
            ) {
                if (s.isLoading) CircularProgressIndicator(Modifier.size(20.dp))
                else Text(stringResource(R.string.btn_simpan))
            }
        }
    }
}
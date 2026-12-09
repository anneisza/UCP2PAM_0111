package com.example.ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ucp2.R
import com.example.ucp2.viewmodel.FormHewanError
import com.example.ucp2.viewmodel.FormHewanState
import com.example.ucp2.viewmodel.Validasi
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.Calendar
private fun formatTanggal(millis: Long): String =
    SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }.format(Date(millis))

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormHewan(
    form: FormHewanState,
    onChange: (FormHewanState) -> Unit,
    modifier: Modifier = Modifier,
    errors: FormHewanError = FormHewanError()
) {
    var tampilDatePicker by remember { mutableStateOf(false) }
    val spasi = dimensionResource(R.dimen.spacing_field)

    Column(modifier) {
        OutlinedTextField(
            value = form.nama,
            onValueChange = { onChange(form.copy(nama = it)) },
            label = { Text(stringResource(R.string.label_nama)) },
            placeholder = { Text(stringResource(R.string.hint_nama)) },
            isError = errors.nama != null,
            supportingText = errors.nama?.let { { Text(stringResource(it)) } },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(spasi))
        OutlinedTextField(
            value = form.jenis,
            onValueChange = { onChange(form.copy(jenis = it)) },
            label = { Text(stringResource(R.string.label_jenis)) },
            placeholder = { Text(stringResource(R.string.hint_jenis)) },
            isError = errors.jenis != null,
            supportingText = errors.jenis?.let { { Text(stringResource(it)) } },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(spasi))
        OutlinedTextField(
            value = form.tanggalLahir,
            onValueChange = {},
            readOnly = true,
            label = { Text(stringResource(R.string.label_tanggal_lahir)) },
            placeholder = { Text(stringResource(R.string.hint_tanggal)) },
            isError = errors.tanggal != null,
            supportingText = errors.tanggal?.let { { Text(stringResource(it)) } },
            trailingIcon = {
                IconButton(onClick = { tampilDatePicker = true }) {
                    Icon(
                        Icons.Default.DateRange,
                        contentDescription = stringResource(R.string.btn_pilih_tanggal)
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(spasi))
        OutlinedTextField(
            value = form.harga,
            onValueChange = { v -> onChange(form.copy(harga = v.filter { it.isDigit() })) },
            label = { Text(stringResource(R.string.label_harga)) },
            placeholder = { Text(stringResource(R.string.hint_harga)) },
            isError = errors.harga != null,
            supportingText = errors.harga?.let { { Text(stringResource(it)) } },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(spasi))
        Text(stringResource(R.string.label_status), style = MaterialTheme.typography.labelLarge)
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = form.status == "tersedia",
                onClick = { onChange(form.copy(status = "tersedia")) }
            )
            Text(stringResource(R.string.status_tersedia))
            Spacer(Modifier.width(16.dp))
            RadioButton(
                selected = form.status == "terjual",
                onClick = { onChange(form.copy(status = "terjual")) }
            )
            Text(stringResource(R.string.status_terjual))
        }
    }

    if (tampilDatePicker) {
        val tahun = Calendar.getInstance().get(Calendar.YEAR)
        val state = rememberDatePickerState(
            yearRange = (tahun - 20)..tahun,
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    val t = formatTanggal(utcTimeMillis)
                    return t <= Validasi.hariIni() && t >= Validasi.duaPuluhTahunLalu()
                }
            }
        )
        DatePickerDialog(
            onDismissRequest = { tampilDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    state.selectedDateMillis?.let {
                        onChange(form.copy(tanggalLahir = formatTanggal(it)))
                    }
                    tampilDatePicker = false
                }) { Text(stringResource(R.string.btn_simpan)) }
            },
            dismissButton = {
                TextButton(onClick = { tampilDatePicker = false }) {
                    Text(stringResource(R.string.btn_batal))
                }
            }
        ) { DatePicker(state = state) }
    }
}
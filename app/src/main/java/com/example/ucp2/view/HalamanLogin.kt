package com.example.ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.R
import com.example.ucp2.viewmodel.LoginViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel

@Composable
fun HalamanLogin(
    onLoginBerhasil: () -> Unit,
    onKeRegister: () -> Unit,
    viewModel: LoginViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s = viewModel.uiState

    LaunchedEffect(s.berhasil) { if (s.berhasil) onLoginBerhasil() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_screen)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(stringResource(R.string.app_name), style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(dimensionResource(R.dimen.spacing_field)))
        Text(stringResource(R.string.login_title), style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(dimensionResource(R.dimen.spacing_field)))

        OutlinedTextField(
            value = s.email,
            onValueChange = viewModel::onEmailChange,
            label = { Text(stringResource(R.string.label_email)) },
            placeholder = { Text(stringResource(R.string.hint_email)) },
            isError = s.emailError != null,
            supportingText = s.emailError?.let { { Text(stringResource(it)) } },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(dimensionResource(R.dimen.spacing_field)))
        OutlinedTextField(
            value = s.password,
            onValueChange = viewModel::onPasswordChange,
            label = { Text(stringResource(R.string.label_password)) },
            placeholder = { Text(stringResource(R.string.hint_password)) },
            isError = s.passwordError != null,
            supportingText = s.passwordError?.let { { Text(stringResource(it)) } },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth()
        )


        s.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        Spacer(Modifier.height(dimensionResource(R.dimen.spacing_field)))
        Button(
            onClick = viewModel::login,
            enabled = !s.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.button_height))
        ) {
            if (s.isLoading) CircularProgressIndicator(Modifier.size(20.dp))
            else Text(stringResource(R.string.btn_login))
        }
        TextButton(onClick = onKeRegister) {
            Text(stringResource(R.string.link_to_register))
        }
    }
    if (s.alertValidasi) DialogValidasi(onDismiss = viewModel::tutupAlert)
}
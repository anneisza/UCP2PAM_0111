package com.example.ucp2.uicontroller

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ucp2.uicontroller.route.*
import com.example.ucp2.view.HalamanEntry
import com.example.ucp2.view.HalamanHome
import com.example.ucp2.view.HalamanLogin
import com.example.ucp2.view.HalamanRegister

@Composable
fun PetaNavigasi(
    startDestination: String,
    navController: NavHostController = rememberNavController()
) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(DestinasiLogin.route) {
            HalamanLogin(
                onLoginBerhasil = {
                    navController.navigate(DestinasiHome.route) {
                        popUpTo(DestinasiLogin.route) { inclusive = true }
                    }
                },
                onKeRegister = { navController.navigate(DestinasiRegister.route) }
            )
        }
        composable(DestinasiRegister.route) {
            HalamanRegister(
                onRegisterBerhasil = { navController.popBackStack() },
                onKeLogin = { navController.popBackStack() }
            )
        }
        composable(DestinasiHome.route) {
            HalamanHome(
                onTambah = { /* nanti: navController.navigate(DestinasiEntry.route) */ },
                onDetail = { id -> /* nanti: navigate ke Detail */ },
                onKeLogin = {
                    navController.navigate(DestinasiLogin.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )

            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Login berhasil")
            }
        }

        composable(DestinasiHome.route) {
            HalamanHome(
                onTambah = { navController.navigate(DestinasiEntry.route) },
                onDetail = { /* nanti */ },
                onKeLogin = {
                    navController.navigate(DestinasiLogin.route) { popUpTo(0) { inclusive = true } }
                }
            )
        }
        composable(DestinasiEntry.route) {
            HalamanEntry(
                onKembali = { navController.popBackStack() },
                onBerhasil = { navController.popBackStack() },
                onKeLogin = {
                    navController.navigate(DestinasiLogin.route) { popUpTo(0) { inclusive = true } }
                }
            )
        }
    }
}
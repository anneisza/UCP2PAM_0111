package com.example.ucp2.uicontroller

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ucp2.uicontroller.route.*
import com.example.ucp2.view.HalamanDetail
import com.example.ucp2.view.HalamanEdit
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
                onTambah = { navController.navigate(DestinasiEntry.route) },
                onDetail = { id -> navController.navigate(DestinasiDetail.buatRoute(id)) },
                onKeLogin = {
                    navController.navigate(DestinasiLogin.route) { popUpTo(0) { inclusive = true } }
                }
            )
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.ID_ARG) { type = NavType.IntType })
        ) {
            HalamanDetail(
                onKembali = { navController.popBackStack() },
                onEdit = { id -> navController.navigate(DestinasiEdit.buatRoute(id)) },
                onKeLogin = {
                    navController.navigate(DestinasiLogin.route) { popUpTo(0) { inclusive = true } }
                }
            )
        }
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.ID_ARG) { type = NavType.IntType })
        ) {
            HalamanEdit(
                onKembali = { navController.popBackStack() },
                onBerhasil = { navController.popBackStack() },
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
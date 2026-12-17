package com.example.pertemuan14.ui.halaman

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pertemuan14.ui.viewmodel.PenyediaViewModel

@Composable
fun SiswaNavHost(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(route = DestinasiHome.route) {
            HalamanHome(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                navigateToItemUpdate = { id -> navController.navigate("${DestinasiEdit.route}/$id") },
                navigateToItemDetail = { id -> navController.navigate("${DestinasiDetail.route}/$id") },
                viewModel = viewModel(factory = PenyediaViewModel.Factory)
            )
        }
        composable(route = DestinasiEntry.route) {
            HalamanEntry(
                navigateBack = { navController.popBackStack() },
                viewModel = viewModel(factory = PenyediaViewModel.Factory)
            )
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArg) { type = NavType.LongType })
        ) {
            HalamanDetail(
                navigateToEditItem = { id -> navController.navigate("${DestinasiEdit.route}/$id") },
                navigateBack = { navController.navigateUp() },
                viewModel = viewModel(factory = PenyediaViewModel.Factory)
            )
        }
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.itemIdArg) { type = NavType.LongType })
        ) {
            HalamanEdit(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() },
                viewModel = viewModel(factory = PenyediaViewModel.Factory)
            )
        }
    }
}

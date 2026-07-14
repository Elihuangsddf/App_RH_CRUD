package com.example.examen2docorte.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.examen2docorte.ui.screens.AddEditEmpleadoScreen
import com.example.examen2docorte.ui.screens.AddEditPuestoScreen
import com.example.examen2docorte.ui.screens.DashboardScreen
import com.example.examen2docorte.ui.screens.EmpleadosScreen
import com.example.examen2docorte.ui.screens.LoginScreen
import com.example.examen2docorte.ui.screens.PuestosScreen
import com.example.examen2docorte.viewmodels.EmpleadosViewModel
import com.example.examen2docorte.viewmodels.PuestosViewModel

object Routes {
    const val LOGIN = "login"
    const val DASHBOARD = "dashboard"
    const val PUESTOS = "puestos"
    const val ADD_PUESTO = "puestos/add"
    const val EDIT_PUESTO = "puestos/edit/{puestoId}"
    const val EMPLEADOS = "empleados"
    const val ADD_EMPLEADO = "empleados/add"
    const val EDIT_EMPLEADO = "empleados/edit/{empleadoId}"

    fun editEmpleadoRoute(empleadoId: String) = "empleados/edit/$empleadoId"
    fun editPuestoRoute(puestoId: String) = "puestos/edit/$puestoId"
}

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    // ViewModels compartidos para que el Flow de Firestore no se reinicie al navegar
    val empleadosViewModel: EmpleadosViewModel = viewModel()
    val puestosViewModel: PuestosViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.DASHBOARD) {
            DashboardScreen(
                onNavigateToPuestos = { navController.navigate(Routes.PUESTOS) },
                onNavigateToEmpleados = { navController.navigate(Routes.EMPLEADOS) }
            )
        }

        composable(Routes.PUESTOS) {
            PuestosScreen(
                onBack = { navController.popBackStack() },
                onAddPuesto = { navController.navigate(Routes.ADD_PUESTO) },
                onEditPuesto = { id -> navController.navigate(Routes.editPuestoRoute(id)) },
                viewModel = puestosViewModel
            )
        }

        composable(Routes.ADD_PUESTO) {
            AddEditPuestoScreen(
                puestoId = null,
                onBack = { navController.popBackStack() },
                viewModel = puestosViewModel
            )
        }

        composable(
            route = Routes.EDIT_PUESTO,
            arguments = listOf(navArgument("puestoId") { type = NavType.StringType })
        ) { backStackEntry ->
            val puestoId = backStackEntry.arguments?.getString("puestoId")
            AddEditPuestoScreen(
                puestoId = puestoId,
                onBack = { navController.popBackStack() },
                viewModel = puestosViewModel
            )
        }

        composable(Routes.EMPLEADOS) {
            EmpleadosScreen(
                onBack = { navController.popBackStack() },
                onAddEmpleado = { navController.navigate(Routes.ADD_EMPLEADO) },
                onEditEmpleado = { id -> navController.navigate(Routes.editEmpleadoRoute(id)) },
                viewModel = empleadosViewModel
            )
        }

        composable(Routes.ADD_EMPLEADO) {
            AddEditEmpleadoScreen(
                empleadoId = null,
                onBack = { navController.popBackStack() },
                viewModel = empleadosViewModel
            )
        }

        composable(
            route = Routes.EDIT_EMPLEADO,
            arguments = listOf(navArgument("empleadoId") { type = NavType.StringType })
        ) { backStackEntry ->
            val empleadoId = backStackEntry.arguments?.getString("empleadoId")
            AddEditEmpleadoScreen(
                empleadoId = empleadoId,
                onBack = { navController.popBackStack() },
                viewModel = empleadosViewModel
            )
        }
    }
}

package com.liyaqa.liyaqa_internal_app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.liyaqa.liyaqa_internal_app.features.auth.presentation.login.LoginScreen
import com.liyaqa.liyaqa_internal_app.features.auth.presentation.login.LoginViewModel
import com.liyaqa.liyaqa_internal_app.features.audit.presentation.list.AuditLogListScreen
import com.liyaqa.liyaqa_internal_app.features.audit.presentation.list.AuditLogListViewModel
import com.liyaqa.liyaqa_internal_app.features.employee.presentation.list.EmployeeListScreen
import com.liyaqa.liyaqa_internal_app.features.employee.presentation.list.EmployeeListViewModel
import com.liyaqa.liyaqa_internal_app.features.facility.presentation.list.FacilityListScreen
import com.liyaqa.liyaqa_internal_app.features.facility.presentation.list.FacilityListViewModel
import com.liyaqa.liyaqa_internal_app.features.home.presentation.HomeScreen
import com.liyaqa.liyaqa_internal_app.features.tenant.presentation.list.TenantListScreen
import com.liyaqa.liyaqa_internal_app.features.tenant.presentation.list.TenantListViewModel
import org.koin.compose.viewmodel.koinViewModel

/**
 * Main navigation graph for the app.
 * Follows Jetpack Compose navigation patterns with Material 3.
 */
@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screen.Login.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        // Auth Flow
        composable(route = Screen.Login.route) {
            val viewModel: LoginViewModel = koinViewModel()
            LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // Home/Dashboard
        composable(route = Screen.Home.route) {
            HomeScreen(
                onNavigateToEmployees = { navController.navigate(Screen.EmployeeList.route) },
                onNavigateToTenants = { navController.navigate(Screen.TenantList.route) },
                onNavigateToFacilities = { navController.navigate(Screen.FacilityList.route) },
                onNavigateToAuditLogs = { navController.navigate(Screen.AuditLogs.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) }
            )
        }

        // Employee Management
        composable(route = Screen.EmployeeList.route) {
            val viewModel: EmployeeListViewModel = koinViewModel()
            EmployeeListScreen(
                viewModel = viewModel,
                onNavigateToDetail = { id -> navController.navigate(Screen.EmployeeDetail.createRoute(id)) },
                onNavigateToCreate = { navController.navigate(Screen.EmployeeCreate.route) }
            )
        }

        // Tenant Management
        composable(route = Screen.TenantList.route) {
            val viewModel: TenantListViewModel = koinViewModel()
            TenantListScreen(
                viewModel = viewModel,
                onNavigateToDetail = { id -> navController.navigate(Screen.TenantDetail.createRoute(id)) },
                onNavigateToCreate = { navController.navigate(Screen.TenantCreate.route) }
            )
        }

        // Facility Management
        composable(route = Screen.FacilityList.route) {
            val viewModel: FacilityListViewModel = koinViewModel()
            FacilityListScreen(
                viewModel = viewModel,
                onNavigateToDetail = { id -> navController.navigate(Screen.FacilityDetail.createRoute(id)) },
                onNavigateToCreate = { navController.navigate(Screen.FacilityCreate.route) }
            )
        }

        // Audit Logs
        composable(route = Screen.AuditLogs.route) {
            val viewModel: AuditLogListViewModel = koinViewModel()
            AuditLogListScreen(viewModel = viewModel)
        }

        // Placeholder screens for detail/create views
        composable(route = Screen.EmployeeDetail.route) {
            // TODO: EmployeeDetailScreen
        }

        composable(route = Screen.EmployeeCreate.route) {
            // TODO: EmployeeCreateScreen
        }

        composable(route = Screen.TenantDetail.route) {
            // TODO: TenantDetailScreen
        }

        composable(route = Screen.TenantCreate.route) {
            // TODO: TenantCreateScreen
        }

        composable(route = Screen.FacilityDetail.route) {
            // TODO: FacilityDetailScreen
        }

        composable(route = Screen.FacilityCreate.route) {
            // TODO: FacilityCreateScreen
        }

        composable(route = Screen.Settings.route) {
            // TODO: SettingsScreen
        }
    }
}

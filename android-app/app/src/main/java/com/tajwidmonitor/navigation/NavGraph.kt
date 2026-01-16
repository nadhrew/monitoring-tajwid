package com.tajwidmonitor.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tajwidmonitor.ui.auth.LoginScreen
import com.tajwidmonitor.ui.auth.RegisterScreen
import com.tajwidmonitor.ui.auth.SplashScreen
import com.tajwidmonitor.ui.auth.UploadCertificationScreen
import com.tajwidmonitor.ui.auth.PendingApprovalScreen
import com.tajwidmonitor.ui.guru.HomeGuruScreen
import com.tajwidmonitor.ui.guru.HalaqohListScreen
import com.tajwidmonitor.ui.guru.HalaqohDetailScreen
import com.tajwidmonitor.ui.guru.CreateTaskScreen
import com.tajwidmonitor.ui.guru.SubmissionsListScreen
import com.tajwidmonitor.ui.guru.GradingScreen
import com.tajwidmonitor.ui.guru.ProfileGuruScreen
import com.tajwidmonitor.ui.santri.HomeSantriScreen
import com.tajwidmonitor.ui.santri.JoinHalaqohScreen
import com.tajwidmonitor.ui.santri.HalaqohDetailSantriScreen
import com.tajwidmonitor.ui.santri.TaskListScreen
import com.tajwidmonitor.ui.santri.DoTaskScreen
import com.tajwidmonitor.ui.santri.FeedbackDetailScreen
import com.tajwidmonitor.ui.santri.ProfileSantriScreen
import com.tajwidmonitor.ui.shared.TajwidMaterialsScreen

@Composable
fun TajwidNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Routes.Splash.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        // ==================== Authentication Flow ====================
        composable(Routes.Splash.route) {
            SplashScreen(
                onNavigateToLogin = {
                    navController.navigate(Routes.Login.route) {
                        popUpTo(Routes.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToGuruHome = {
                    navController.navigate(Routes.GuruHome.route) {
                        popUpTo(Routes.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToSantriHome = {
                    navController.navigate(Routes.SantriHome.route) {
                        popUpTo(Routes.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToPending = {
                    navController.navigate(Routes.PendingApproval.createRoute("pending")) {
                        popUpTo(Routes.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Routes.Login.route) {
            LoginScreen(
                onNavigateToRegister = { navController.navigate(Routes.Register.route) },
                onLoginSuccess = { role ->
                    val destination = when (role) {
                        "guru" -> Routes.GuruHome.route
                        "santri" -> Routes.SantriHome.route
                        "rejected" -> Routes.PendingApproval.createRoute("rejected")
                        else -> Routes.PendingApproval.createRoute("pending")
                    }
                    navController.navigate(destination) {
                        popUpTo(Routes.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Routes.Register.route) {
            RegisterScreen(
                onNavigateBack = { navController.popBackStack() },
                onRegisterSuccess = { role ->
                    when (role) {
                        "guru" -> {
                            navController.navigate(Routes.GuruHome.route) {
                                popUpTo(Routes.Login.route)
                            }
                        }
                        "pending" -> {
                            navController.navigate(Routes.PendingApproval.createRoute("pending")) {
                                popUpTo(Routes.Login.route) { inclusive = true }
                            }
                        }
                        else -> { // santri active
                            navController.navigate(Routes.SantriHome.route) {
                                popUpTo(Routes.Login.route) { inclusive = true }
                            }
                        }
                    }
                }
            )
        }
        
        composable(Routes.UploadCertification.route) {
            UploadCertificationScreen(
                onNavigateBack = { navController.popBackStack() },
                onUploadSuccess = {
                    navController.navigate(Routes.PendingApproval.createRoute("pending")) {
                        popUpTo(Routes.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(
            route = Routes.PendingApproval.route,
            arguments = listOf(navArgument(NavArgs.STATUS) { 
                type = NavType.StringType 
                defaultValue = "pending"
                nullable = true
            })
        ) { backStackEntry ->
            val status = backStackEntry.arguments?.getString(NavArgs.STATUS) ?: "pending"
            PendingApprovalScreen(
                status = status,
                onLogout = {
                    navController.navigate(Routes.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onApproved = {
                    navController.navigate(Routes.GuruHome.route) {
                        popUpTo(Routes.PendingApproval.route) { inclusive = true }
                    }
                }
            )
        }
        
        // ==================== Guru Flow ====================
        composable(Routes.GuruHome.route) {
            HomeGuruScreen(
                onNavigateToHalaqoh = { navController.navigate(Routes.GuruHalaqohList.route) },
                onNavigateToMaterials = { navController.navigate(Routes.TajwidMaterials.route) },
                onNavigateToSubmissions = { navController.navigate(Routes.GuruSubmissions.route) },
                onNavigateToProfile = { navController.navigate(Routes.GuruProfile.route) },
                onNavigateToGrading = { submissionId ->
                    navController.navigate(Routes.GuruGrading.createRoute(submissionId))
                },
                onNavigateToHalaqohDetail = { halaqohId ->
                    navController.navigate(Routes.GuruHalaqohDetail.createRoute(halaqohId))
                }
            )
        }
        
        composable(Routes.GuruHalaqohList.route) {
            HalaqohListScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDetail = { halaqohId ->
                    navController.navigate(Routes.GuruHalaqohDetail.createRoute(halaqohId))
                }
            )
        }
        
        composable(
            route = Routes.GuruHalaqohDetail.route,
            arguments = listOf(navArgument(NavArgs.HALAQOH_ID) { type = NavType.LongType })
        ) {
            HalaqohDetailScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToCreateTask = { halaqohId ->
                    navController.navigate(Routes.GuruCreateTask.createRoute(halaqohId))
                },
                onNavigateToChat = { halaqohId ->
                    navController.navigate(Routes.Chat.createRoute(halaqohId))
                }
            )
        }
        
        composable(
            route = Routes.GuruCreateTask.route,
            arguments = listOf(navArgument(NavArgs.HALAQOH_ID) { type = NavType.LongType })
        ) {
            CreateTaskScreen(
                onNavigateBack = { navController.popBackStack() },
                onTaskCreated = { navController.popBackStack() }
            )
        }
        
        composable(Routes.GuruSubmissions.route) {
            SubmissionsListScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToGrading = { submissionId ->
                    navController.navigate(Routes.GuruGrading.createRoute(submissionId))
                }
            )
        }
        
        composable(
            route = Routes.GuruGrading.route,
            arguments = listOf(navArgument(NavArgs.SUBMISSION_ID) { type = NavType.LongType })
        ) {
            GradingScreen(
                submissionId = it.arguments?.getLong(NavArgs.SUBMISSION_ID) ?: 0L,
                onNavigateBack = { navController.popBackStack() },
                onGradeSubmitted = { navController.popBackStack() }
            )
        }
        
        composable(Routes.GuruProfile.route) {
            ProfileGuruScreen(
                onNavigateBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(Routes.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        // ==================== Santri Flow ====================
        composable(Routes.SantriHome.route) {
            HomeSantriScreen(
                onNavigateToTasks = { navController.navigate(Routes.SantriTasks.route) },
                onNavigateToMaterials = { navController.navigate(Routes.TajwidMaterials.route) },
                onNavigateToJoinHalaqoh = { navController.navigate(Routes.SantriJoinHalaqoh.route) },
                onNavigateToHalaqohDetail = { halaqohId ->
                    navController.navigate(Routes.SantriHalaqohDetail.createRoute(halaqohId))
                },
                onNavigateToProfile = { navController.navigate(Routes.SantriProfile.route) },
                onNavigateToDoTask = { taskId ->
                    navController.navigate(Routes.SantriDoTask.createRoute(taskId))
                },
                onNavigateToFeedback = { gradeId ->
                    navController.navigate(Routes.SantriFeedback.createRoute(gradeId))
                }
            )
        }
        
        composable(Routes.SantriJoinHalaqoh.route) {
            JoinHalaqohScreen(
                onNavigateBack = { navController.popBackStack() },
                onJoinSuccess = { halaqohId ->
                    navController.navigate(Routes.SantriHalaqohDetail.createRoute(halaqohId)) {
                        popUpTo(Routes.SantriHome.route)
                    }
                }
            )
        }
        
        composable(
            route = Routes.SantriHalaqohDetail.route,
            arguments = listOf(navArgument(NavArgs.HALAQOH_ID) { type = NavType.LongType })
        ) {
            HalaqohDetailSantriScreen(
                onNavigateBack = { navController.popBackStack() },
                onLeaveHalaqoh = { navController.popBackStack() },
                onNavigateToChat = { halaqohId ->
                    navController.navigate(Routes.Chat.createRoute(halaqohId))
                }
            )
        }
        
        composable(Routes.SantriTasks.route) {
            TaskListScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDoTask = { taskId ->
                    navController.navigate(Routes.SantriDoTask.createRoute(taskId))
                },
                onNavigateToFeedback = { gradeId ->
                    navController.navigate(Routes.SantriFeedback.createRoute(gradeId))
                }
            )
        }
        
        composable(
            route = Routes.SantriDoTask.route,
            arguments = listOf(navArgument(NavArgs.TASK_ID) { type = NavType.LongType })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getLong(NavArgs.TASK_ID) ?: 0L
            DoTaskScreen(
                taskId = taskId,
                onNavigateBack = { navController.popBackStack() },
                onSubmitSuccess = { navController.popBackStack() }
            )
        }
        
        composable(
            route = Routes.SantriFeedback.route,
            arguments = listOf(navArgument(NavArgs.GRADE_ID) { type = NavType.LongType })
        ) { backStackEntry ->
            val submissionId = backStackEntry.arguments?.getLong(NavArgs.GRADE_ID) ?: 0L
            FeedbackDetailScreen(
                submissionId = submissionId,
                onNavigateBack = { navController.popBackStack() },
                onRetryTask = { taskId ->
                    navController.navigate(Routes.SantriDoTask.createRoute(taskId))
                }
            )
        }
        
        composable(Routes.SantriProfile.route) {
            ProfileSantriScreen(
                onNavigateBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(Routes.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        // ==================== Shared Screens ====================
        composable(Routes.TajwidMaterials.route) {
            TajwidMaterialsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDetail = { materialId ->
                    navController.navigate(Routes.TajwidMaterialDetail.createRoute(materialId))
                }
            )
        }
        
        composable(
            route = Routes.TajwidMaterialDetail.route,
            arguments = listOf(navArgument(NavArgs.MATERIAL_ID) { type = NavType.LongType })
        ) { backStackEntry ->
            val materialId = backStackEntry.arguments?.getLong(NavArgs.MATERIAL_ID) ?: 0L
            com.tajwidmonitor.ui.shared.TajwidMaterialDetailScreen(
                materialId = materialId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(
            route = Routes.Chat.route,
            arguments = listOf(
                navArgument(NavArgs.HALAQOH_ID) { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val halaqohId = backStackEntry.arguments?.getLong(NavArgs.HALAQOH_ID) ?: 0L
            com.tajwidmonitor.ui.chat.HalaqohChatScreen(
                halaqohId = halaqohId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

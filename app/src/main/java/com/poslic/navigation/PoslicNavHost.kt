package com.poslic.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.poslic.features.auth.presentation.login.LoginScreen
import com.poslic.features.auth.presentation.register.RegisterScreen
import com.poslic.features.create_job.presentation.CreateJobScreen
import com.poslic.features.edit_job.presentation.EditJobScreen
import com.poslic.features.job_details.presentation.JobDetailsScreen
import com.poslic.features.auth.presentation.change_password.ChangePasswordScreen
import com.poslic.features.auth.presentation.email_verification.EmailVerificationScreen
import com.poslic.features.auth.presentation.forgot_password.ForgotPasswordScreen
import com.poslic.features.profile.presentation.user_profile.UserProfileScreen
import com.poslic.features.splash.presentation.SplashScreen

/**
 * Main navigation host for the app.
 * Handles navigation between Auth and Main flows.
 */
@Composable
fun PoslicNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        // Splash screen - checks auth state
        composable(Routes.SPLASH) {
            SplashScreen(
                onNavigateToMain = {
                    navController.navigate(Routes.MAIN) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                },
                onNavigateToEmailVerification = { email ->
                    navController.navigate(Routes.emailVerification(email)) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        // Auth Flow
        composable(Routes.LOGIN) {
            LoginScreen(
                onNavigateToMain = {
                    navController.navigate(Routes.MAIN) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToEmailVerification = { email ->
                    navController.navigate(Routes.emailVerification(email)) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Routes.REGISTER)
                },
                onNavigateToForgotPassword = {
                    navController.navigate(Routes.FORGOT_PASSWORD)
                }
            )
        }

        composable(Routes.REGISTER) {
            RegisterScreen(
                onNavigateToEmailVerification = { email ->
                    navController.navigate(Routes.emailVerification(email)) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.FORGOT_PASSWORD) {
            ForgotPasswordScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.EMAIL_VERIFICATION) { backStackEntry ->
            val email = backStackEntry.arguments?.getString(NavArgs.EMAIL)?.let {
                java.net.URLDecoder.decode(it, "UTF-8")
            } ?: ""
            EmailVerificationScreen(
                email = email,
                onNavigateToMain = {
                    navController.navigate(Routes.MAIN) {
                        popUpTo(Routes.EMAIL_VERIFICATION) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.EMAIL_VERIFICATION) { inclusive = true }
                    }
                }
            )
        }

        // Main Flow (with Bottom Navigation)
        composable(Routes.MAIN) {
            MainNavHost(
                onNavigateToAuth = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.MAIN) { inclusive = true }
                    }
                },
                onNavigateToJobDetails = { jobId ->
                    navController.navigate(Routes.jobDetails(jobId))
                },
                onNavigateToEditJob = { jobId ->
                    navController.navigate(Routes.editJob(jobId))
                }
            )
        }

        // Standalone screens (outside of bottom nav)
        composable(Routes.JOB_DETAILS) {
            JobDetailsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToEmployerProfile = { userId ->
                    navController.navigate(Routes.userProfile(userId))
                }
            )
        }

        composable(Routes.USER_PROFILE) { backStackEntry ->
            val userId = backStackEntry.arguments?.getString(NavArgs.USER_ID) ?: ""
            UserProfileScreen(
                userId = userId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.CREATE_JOB) {
            CreateJobScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToJobDetails = { jobId ->
                    navController.navigate(Routes.jobDetails(jobId))
                }
            )
        }

        composable(Routes.EDIT_JOB) { backStackEntry ->
            val jobId = backStackEntry.arguments?.getString(NavArgs.JOB_ID) ?: ""
            EditJobScreen(
                jobId = jobId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.CHANGE_PASSWORD) {
            ChangePasswordScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

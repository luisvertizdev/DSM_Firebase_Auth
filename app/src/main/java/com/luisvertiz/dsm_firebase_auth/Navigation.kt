package com.luisvertiz.dsm_firebase_auth

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.auth.FirebaseAuth

@Composable
fun Navigation(auth: FirebaseAuth) {
    val navController = rememberNavController()
    val startDestination = if (auth.currentUser != null) NavigationRoute.Welcome.route else NavigationRoute.Login.route

    NavHost(navController = navController, startDestination = startDestination) {
        composable(NavigationRoute.Login.route) {
            LoginScreen(navController, auth)
        }
        composable(NavigationRoute.Welcome.route) {
            WelcomeScreen(navController, auth)
        }
    }
}

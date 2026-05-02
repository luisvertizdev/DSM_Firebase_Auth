package com.luisvertiz.dsm_firebase_auth

sealed class NavigationRoute(val route: String) {
    object Login : NavigationRoute("login")
    object Welcome : NavigationRoute("welcome")
}

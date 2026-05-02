package com.luisvertiz.dsm_firebase_auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth

@Composable
fun WelcomeScreen(navController: NavController, auth: FirebaseAuth) {
    val user = auth.currentUser

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "¡Hola!", fontSize = 28.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = user?.displayName ?: "Usuario", fontSize = 20.sp)
        Text(text = user?.email ?: "", fontSize = 16.sp, color = Color.Gray)

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = {
            auth.signOut()
            navController.navigate("login") {
                popUpTo("welcome") { inclusive = true }
            }
        }) {
            Text("Cerrar sesión")
        }
    }
}
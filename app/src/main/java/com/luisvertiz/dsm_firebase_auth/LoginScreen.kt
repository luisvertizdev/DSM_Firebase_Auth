package com.luisvertiz.dsm_firebase_auth

import android.content.Context
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.OAuthProvider

@Composable
fun LoginScreen(navController: NavController, auth: FirebaseAuth) {
    val context = LocalContext.current

    val googleSignInClient = getGoogleSignInClient(context)

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        handleGoogleSignInResult(result, auth, navController, context)
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Bienvenido", fontSize = 32.sp, modifier = Modifier.padding(bottom = 32.dp))

        Button(
            onClick = { launcher.launch(googleSignInClient.signInIntent) },
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDB4437))
        ) {
            Text("Iniciar sesión con Google", color = Color.White)
        }

        Button(
            onClick = { signInWithGitHub(context, auth, navController) },
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF333333))
        ) {
            Text("Iniciar sesión con GitHub", color = Color.White)
        }
    }
}

fun signInWithGitHub(context: Context, auth: FirebaseAuth, navController: NavController) {
    val provider = OAuthProvider.newBuilder("github.com")

    val pendingResultTask = auth.pendingAuthResult
    if (pendingResultTask != null) {
        pendingResultTask.addOnSuccessListener {
            navController.navigate(NavigationRoute.Welcome.route) {
                popUpTo(NavigationRoute.Login.route) { inclusive = true }
            }
        }.addOnFailureListener {
            Toast.makeText(context, "Error en GitHub: ${it.message}", Toast.LENGTH_SHORT).show()
        }
    } else {
        auth.startActivityForSignInWithProvider(context as MainActivity, provider.build())
            .addOnSuccessListener {
                navController.navigate(NavigationRoute.Welcome.route) {
                    popUpTo(NavigationRoute.Login.route) { inclusive = true }
                }
            }
            .addOnFailureListener {
                Toast.makeText(context, "Error al iniciar GitHub: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }
}

fun getGoogleSignInClient(context: Context): GoogleSignInClient {
    val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
        .requestIdToken("579507429353-f3rr80q3ce53njs10je57ilgpim6sj78.apps.googleusercontent.com")
        .requestEmail()
        .build()
    return GoogleSignIn.getClient(context, gso)
}

fun handleGoogleSignInResult(
    result: ActivityResult,
    auth: FirebaseAuth,
    navController: NavController,
    context: Context
) {
    val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
    try {
        val account = task.getResult(ApiException::class.java)!!
        val credential = GoogleAuthProvider.getCredential(account.idToken, null)
        auth.signInWithCredential(credential)
            .addOnCompleteListener { taskAuth ->
                if (taskAuth.isSuccessful) {
                    navController.navigate(NavigationRoute.Welcome.route) {
                        popUpTo(NavigationRoute.Login.route) { inclusive = true }
                    }
                } else {
                    Toast.makeText(context, "Error en Firebase Auth", Toast.LENGTH_SHORT).show()
                }
            }
    } catch (e: ApiException) {
        Toast.makeText(context, "Error de Google: ${e.message}", Toast.LENGTH_SHORT).show()
    }
}

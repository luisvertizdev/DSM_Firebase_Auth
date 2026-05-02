package com.luisvertiz.dsm_firebase_auth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.google.firebase.auth.FirebaseAuth
import com.luisvertiz.dsm_firebase_auth.ui.theme.DSM_Firebase_AuthTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DSM_Firebase_AuthTheme {
                val auth = FirebaseAuth.getInstance()
                Navigation(auth)
            }
        }
    }
}

package org.baidy.fitnessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import org.baidy.fitnessapp.ui.theme.FitnessAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            FitnessAppTheme {
                FitnessApp()
            }
        }
    }
}

@Composable
fun FitnessApp() {

    var perfil by remember {
        mutableStateOf(Perfil())
    }

    var editant by remember {
        mutableStateOf(false)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        val modifier = Modifier
            .padding(innerPadding)
            .imePadding()

        if (editant) {

            // El botón atrás cancela la edición
            BackHandler {
                editant = false
            }

            EditProfileScreen(
                perfil = perfil,
                onGuardar = { nouPerfil ->
                    perfil = nouPerfil
                    editant = false
                },
                onCancelar = {
                    editant = false
                },
                modifier = modifier
            )

        } else {

            ProfileScreen(
                perfil = perfil,
                onEditar = {
                    editant = true
                },
                modifier = modifier
            )
        }
    }
}

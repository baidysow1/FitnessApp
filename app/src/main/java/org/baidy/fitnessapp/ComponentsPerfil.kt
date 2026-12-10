package com.example.fitnessapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Dades del perfil (només en memòria)
data class Perfil(
    val nom: String = "Laia Soler",
    val correu: String = "laia@exemple.cat",
    val alcada: String = "165",
    val pes: String = "60",
    val objectiu: String = "Salut",
    val activitat: String = "Moderada"
)

// Cercle amb les inicials de l'usuari
@Composable
fun Avatar(nom: String) {
    val inicials = nom.split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") { it.first().uppercase() }

    Box(
        modifier = Modifier
            .size(96.dp)
            .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(text = inicials, style = MaterialTheme.typography.headlineMedium)
    }
}

// Targeta que mostra una dada
@Composable
fun TargetaDada(titol: String, valor: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = titol, style = MaterialTheme.typography.labelLarge)
            Text(text = valor, style = MaterialTheme.typography.titleMedium)
        }
    }
}

// Menú desplegable
@Composable
fun Selector(
    etiqueta: String,
    opcions: List<String>,
    seleccionat: String,
    onSeleccio: (String) -> Unit
) {
    var obert by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxWidth()) {
        OutlinedButton(
            onClick = { obert = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("$etiqueta: $seleccionat ▼")
        }
        DropdownMenu(expanded = obert, onDismissRequest = { obert = false }) {
            opcions.forEach { opcio ->
                DropdownMenuItem(
                    text = { Text(opcio) },
                    onClick = {
                        onSeleccio(opcio)
                        obert = false
                    }
                )
            }
        }
    }
}

package com.example.fitnessapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun EditProfileScreen(
    perfil: Perfil,
    onGuardar: (Perfil) -> Unit,
    onCancelar: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Còpies temporals: el perfil només canvia si es guarda
    var nom by remember { mutableStateOf(perfil.nom) }
    var correu by remember { mutableStateOf(perfil.correu) }
    var alcada by remember { mutableStateOf(perfil.alcada) }
    var pes by remember { mutableStateOf(perfil.pes) }
    var objectiu by remember { mutableStateOf(perfil.objectiu) }
    var activitat by remember { mutableStateOf(perfil.activitat) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Editar perfil", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = nom,
            onValueChange = { nom = it },
            label = { Text("Nom") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = correu,
            onValueChange = { correu = it },
            label = { Text("Correu") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = alcada,
            onValueChange = { alcada = it },
            label = { Text("Alçada (cm)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = pes,
            onValueChange = { pes = it },
            label = { Text("Pes (kg)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        Selector(
            etiqueta = "Objectiu",
            opcions = listOf("Salut", "Guanyar massa muscular", "Mantenir el pes", "Perdre pes"),
            seleccionat = objectiu,
            onSeleccio = { objectiu = it }
        )
        Selector(
            etiqueta = "Activitat",
            opcions = listOf("Baixa", "Moderada", "Alta"),
            seleccionat = activitat,
            onSeleccio = { activitat = it }
        )

        Button(
            onClick = {
                onGuardar(Perfil(nom, correu, alcada, pes, objectiu, activitat))
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar canvis")
        }
        OutlinedButton(onClick = onCancelar, modifier = Modifier.fillMaxWidth()) {
            Text("Cancel·lar")
        }
    }
}

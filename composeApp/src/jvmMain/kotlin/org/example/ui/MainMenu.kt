package org.example.ui

import app.Screen
import org.example.state.LibraryState
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@Composable
fun MainMenu(state: LibraryState) {
    var message by remember { mutableStateOf("") }

    /** Columna Principal */
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(250.dp))
        Text("Gestor de Biblioteca", style = MaterialTheme.typography.h1)
        Text("Escull que és el que vols gestionar...")
        Spacer(modifier = Modifier.height(100.dp))

        /** Botons que redireccionen a pàgines */
        Row(
            modifier = Modifier
                .padding(12.dp)
        ) {
            Button(onClick = { state.currentScreen = Screen.BOOKS }) { Text("Gestió de Llibres") }
            Spacer(modifier = Modifier.width(80.dp))

            Button(onClick = { state.currentScreen = Screen.READERS }) { Text("Gestió de Lectors") }
            Spacer(modifier = Modifier.width(80.dp))

            Button(onClick = { state.currentScreen = Screen.LOANS }) { Text("Préstecs") }
            Spacer(modifier = Modifier.width(80.dp))

            Button(onClick = { state.currentScreen = Screen.SEARCH }) { Text("Cerca per Autor") }
            Spacer(modifier = Modifier.width(80.dp))

            Column (
                modifier = Modifier
                    .padding(1.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button (onClick = {
                    if (state.desarJSON()) {
                        message = "Dades Guardades Correctament!"
                    } else {
                        message = "Hi ha hagut un problema guardant les dades"
                    }
                }) { Text("Desar Dades")}
                if (message.isNotEmpty()) {
                    Text(message)
                }
            }

            Spacer(modifier = Modifier.width(80.dp))
        }
        /** Peu de pàgina */
        Spacer(modifier = Modifier.height(450.dp))
        Text("by Pablo Díaz González - DAM1")
    }
}


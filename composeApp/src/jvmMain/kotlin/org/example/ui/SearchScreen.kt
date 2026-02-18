package ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material.TextField
import app.Screen
import models.Llibre
import org.example.state.LibraryState

@Composable
fun SearchScreen(state: LibraryState) {

    /** Estats Mutables */
    var autor by remember {mutableStateOf("")}
    var message by remember {mutableStateOf("")}
    var resultats by remember { mutableStateOf<List<Llibre>>(emptyList()) }

    /** Columna Principal */
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(50.dp))
        Text("Cercar per Autor", style = MaterialTheme.typography.h2)
        Text("Cercar per l'autor que tu vulguis...")
        Spacer(modifier = Modifier.height(100.dp))

        Row {
            /** Columna per introduir el nom */
            Column (
                modifier = Modifier
                    .width(500.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Introdueix el nom de l'autor:", style = MaterialTheme.typography.h6)
                Spacer(modifier = Modifier.height(10.dp))

                TextField(
                    singleLine = true,
                    value = autor,
                    onValueChange = { autor = it },
                    label = { Text("Autor") }
                )

                Button(onClick = {
                    if (autor.isNotBlank()) {
                        resultats = state.cercarPerAutor(autor)
                        autor = ""
                        message = ""
                    } else {
                        message = "Completa correctament el camp"
                    }
                }) {
                    Text("Buscar Llibres")
                }
                if (message.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(message)
                }
            }

            Spacer(modifier = Modifier.width(100.dp))

            /** Columna de llista de resultats */
            Column (
                modifier = Modifier
                    .width(400.dp),
                horizontalAlignment = Alignment.CenterHorizontally){

                Text("Llibres del autor:", style = MaterialTheme.typography.h6)
                LazyColumn {
                    items(resultats) { llibre ->
                        Card(
                            modifier = Modifier
                                .padding(4.dp)
                                .width(200.dp),
                        ) {
                            Row(
                                modifier = Modifier.padding(4.dp)
                            ) {
                                Text("Llibre: ${llibre.titol}")
                            }
                        }
                    }
                }
            }
        }
        /** Botó sortir al menú */
        Spacer(modifier = Modifier.height(200.dp))

        Button(onClick = {
            state.currentScreen = Screen.MAIN_MENU
        }) {
            Text("Tornar al menú")
        }
    }
}
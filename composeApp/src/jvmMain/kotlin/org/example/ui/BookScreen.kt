package ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.Screen
import org.example.state.LibraryState

@Composable
fun BookScreen(state: LibraryState) {

    /** Estats Mutables */
    var id by remember { mutableStateOf("") }
    var titol by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    /** Columna Principal */
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(250.dp))
        Text("Gestió de Llibres", style = MaterialTheme.typography.h2)

        Text("Escull que és el que vols fer:")
        Spacer(modifier = Modifier.height(40.dp))

        Row(
            modifier = Modifier
                .padding(12.dp)
        ) {
            /** Columna Registrar Llibre */
            Column(
                modifier = Modifier
                    .padding(16.dp),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Registrar Llibre:", style = MaterialTheme.typography.h6)
                Spacer(modifier = Modifier.height(10.dp))

                TextField(
                    singleLine = true,
                    value = id,
                    onValueChange = { id = it },
                    label = { Text("ID") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                TextField(
                    singleLine = true,
                    value = titol,
                    onValueChange = { titol = it },
                    label = { Text("Títol") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                TextField(
                    singleLine = true,
                    value = autor,
                    onValueChange = { autor = it },
                    label = { Text("Autor") }
                )

                Button(onClick = {
                    if (titol.isNotBlank() && autor.isNotBlank() && id.isNotBlank()) {
                        state.registrarLlibre(id, titol, autor)
                        id = ""
                        titol = ""
                        autor = ""
                        message = ""
                    } else {
                        message = "Has d'omplir els camps correctament"
                    }

                }) {
                    Text("Enviar")
                }
                if (message.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(message)
                }
            }

            Spacer(modifier = Modifier.width(200.dp))

            /** Columna Llistar Llibres */
            Column (
                modifier = Modifier
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Llistar Llibres:", style = MaterialTheme.typography.h6)
                Spacer(modifier = Modifier.height(10.dp))

                LazyColumn {
                    items(state.cataleg) { llibre ->
                        Card(
                            modifier = Modifier
                                .padding(4.dp),
                            elevation = 4.dp
                        ) {
                            Row (
                                modifier = Modifier
                                    .padding(4.dp)
                                    .width(500.dp)
                            ) {
                                Text("Llibre ${llibre.id}: Títol: ${llibre.titol}, del Autor: ${llibre.autor}")
                            }
                        }

                    }
                }
            }
        }
        /** Botó per tornar al menú */
        Spacer(modifier = Modifier.height(200.dp))

        Button(
            onClick = { state.currentScreen = Screen.MAIN_MENU }
        ) {
            Text("Tornar al menú")
        }
    }
}



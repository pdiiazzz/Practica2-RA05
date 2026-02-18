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
fun ReaderScreen(state: LibraryState) {

    /** Estats Mutables */
    var id by remember { mutableStateOf("") }
    var nom by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    /** Columna Principal */
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(250.dp))
        Text("Gestió de Lectors", style = MaterialTheme.typography.h2)

        Text("Escull que és el que vols fer:")
        Spacer(modifier = Modifier.height(40.dp))

        Row(
            modifier = Modifier
                .padding(12.dp)
        ) {
            /** Columna Registrar Lector */
            Column(
                modifier = Modifier
                    .padding(16.dp),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Registrar Lector:", style = MaterialTheme.typography.h6)
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .padding(12.dp)
                ) {
                    TextField(
                        singleLine = true,
                        value = id,
                        onValueChange = { id = it },
                        label = { Text("ID") }
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    TextField(
                        singleLine = true,
                        value = nom,
                        onValueChange = { nom = it },
                        label = { Text("Nom del Lector") }
                    )
                }
                Button(onClick = {
                    if (nom.isNotBlank()) {
                        state.registrarLector(id, nom)
                        nom = ""
                        message = ""
                    } else {
                        message = "Has d'omplir el camp correctament"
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

            /** Columna Llistar Lectors */
            Column (
                modifier = Modifier
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Llistar Lectors:", style = MaterialTheme.typography.h6)
                Spacer(modifier = Modifier.height(10.dp))

                LazyColumn {
                    items(state.lectors) { lector ->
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
                                Text("Lector ${lector.id}: ${lector.nom}")
                            }
                        }

                    }
                }
            }
        }
        /** Botó Tornar al Menú */
        Spacer(modifier = Modifier.height(200.dp))

        Button(
            onClick = { state.currentScreen = Screen.MAIN_MENU }
        ) {
            Text("Tornar al menú")
        }
    }
}




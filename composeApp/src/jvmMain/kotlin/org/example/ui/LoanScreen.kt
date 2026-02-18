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
fun LoanScreen(state: LibraryState) {
    /** Estats Mutables */
    var idLlib by remember { mutableStateOf("") }
    var idLect by remember { mutableStateOf("") }

    var idLlibRetorn by remember { mutableStateOf("") }
    var idLectRetorn by remember { mutableStateOf("") }

    var message by remember { mutableStateOf("") }
    var messageRetorn by remember { mutableStateOf("") }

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

        Row {
            /** Columna Per Fer Préstec */
            Column(
                modifier = Modifier
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Fer Préstec:", style = MaterialTheme.typography.h6)
                Spacer(modifier = Modifier.height(10.dp))

                TextField(
                    singleLine = true,
                    value = idLlib,
                    onValueChange = { idLlib = it },
                    label = { Text("Id del llibre") }
                )

                Spacer(modifier = Modifier.height(10.dp))

                TextField(
                    singleLine = true,
                    value = idLect,
                    onValueChange = { idLect = it },
                    label = { Text("Id del lector") }
                )

                Button(
                    onClick = {
                        if (idLect.isNotBlank() && idLlib.isNotBlank()) {
                            state.prestec(idLlib, idLect)
                            idLect = ""
                            idLlib = ""
                            message = ""
                        } else {
                            message = "Error en omplir els camps"
                        }
                    }
                ) {
                    Text("Enviar")
                }
                if (message.isNotEmpty()) {
                    Spacer(Modifier.height(4.dp))
                    Text(message)
                }
            }
            /** Columna per Retornar Llibre */
            Column(
                modifier = Modifier
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Retornar Llibre:", style = MaterialTheme.typography.h6)
                Spacer(modifier = Modifier.height(10.dp))

                TextField(
                    singleLine = true,
                    value = idLlibRetorn,
                    onValueChange = { idLlibRetorn = it },
                    label = { Text("Id del llibre") }
                )

                Spacer(modifier = Modifier.height(10.dp))

                TextField(
                    singleLine = true,
                    value = idLectRetorn,
                    onValueChange = { idLectRetorn = it },
                    label = { Text("Id del lector") }
                )

                Button(
                    onClick = {
                        if (idLectRetorn.isNotBlank() && idLlibRetorn.isNotBlank()) {
                            state.retornar(idLlibRetorn, idLectRetorn)
                            idLectRetorn = ""
                            idLlibRetorn = ""
                            messageRetorn = ""
                        } else {
                            messageRetorn = "Error en omplir els camps"
                        }
                    }
                ) {
                    Text("Enviar")
                }
                if (messageRetorn.isNotEmpty()) {
                    Spacer(Modifier.height(4.dp))
                    Text(messageRetorn)
                }
            }
            /** Columna per Mostrar préstecs */
            Column(
                modifier = Modifier
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Mostrar Préstecs:", style = MaterialTheme.typography.h6)
                Spacer(modifier = Modifier.height(10.dp))

                LazyColumn {
                    items(state.prestecs) { prestec ->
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
                                Text("ID Llibre: ${prestec.idLlibre}, ID Lector: ${prestec.idLector}")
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

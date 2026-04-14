package com.example.materialdesign

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

enum class EstadoTarea {
    PENDIENTE,
    EN_CURSO,
    COMPLETADA
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTareas()
        }
    }
}

@Composable
fun AppTareas() {
    var darkTheme by remember { mutableStateOf(false) }

    val lightColors = lightColorScheme(
        primary = Color(0xFF6750A4),
        onPrimary = Color.White,
        secondary = Color(0xFF625B71),
        background = Color(0xFFF7F2FA),
        surface = Color.White,
        onBackground = Color(0xFF1C1B1F),
        onSurface = Color(0xFF1C1B1F)
    )

    val darkColors = darkColorScheme(
        primary = Color(0xFFD0BCFF),
        onPrimary = Color(0xFF381E72),
        secondary = Color(0xFFCCC2DC),
        background = Color(0xFF141218),
        surface = Color(0xFF1D1B20),
        onBackground = Color(0xFFE6E1E5),
        onSurface = Color(0xFFE6E1E5)
    )

    MaterialTheme(
        colorScheme = if (darkTheme) darkColors else lightColors,
        typography = MaterialTheme.typography
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            PantallaTareas(
                darkTheme = darkTheme,
                onToggleTheme = { darkTheme = !darkTheme }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaTareas(
    darkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    var nombreTarea by remember { mutableStateOf("") }
    var fechaInicio by remember { mutableStateOf("") }
    var fechaFin by remember { mutableStateOf("") }
    var prioridadAlta by remember { mutableStateOf(false) }
    var estadoTarea by remember { mutableStateOf(EstadoTarea.PENDIENTE) }
    var mensaje by remember { mutableStateOf("Escribe una tarea, sus fechas y selecciona su estado.") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Gestor de tareas",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "Organiza tus tareas",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Ingresa una tarea, define sus fechas, marca su prioridad y cambia su estado.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    OutlinedTextField(
                        value = nombreTarea,
                        onValueChange = { nombreTarea = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Nombre de la tarea") },
                        placeholder = { Text("Ejemplo: Estudiar Jetpack Compose") },
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = fechaInicio,
                        onValueChange = { fechaInicio = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Fecha de inicio") },
                        placeholder = { Text("Ejemplo: 14/04/2026") },
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = fechaFin,
                        onValueChange = { fechaFin = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Fecha de fin") },
                        placeholder = { Text("Ejemplo: 20/04/2026") },
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Prioridad alta",
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Text(
                                text = "Activa esta opción si la tarea es urgente.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }

                        Switch(
                            checked = prioridadAlta,
                            onCheckedChange = { prioridadAlta = it }
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Estado de la tarea",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = { estadoTarea = EstadoTarea.PENDIENTE },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Pendiente")
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = { estadoTarea = EstadoTarea.EN_CURSO },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("En curso")
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = { estadoTarea = EstadoTarea.COMPLETADA },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Completada")
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {
                            mensaje = when {
                                nombreTarea.isBlank() -> "Debes escribir una tarea."
                                fechaInicio.isBlank() -> "Debes ingresar la fecha de inicio."
                                fechaFin.isBlank() -> "Debes ingresar la fecha de fin."
                                estadoTarea == EstadoTarea.PENDIENTE && prioridadAlta ->
                                    "Tarea pendiente y marcada como prioridad alta."
                                estadoTarea == EstadoTarea.PENDIENTE ->
                                    "La tarea está pendiente."
                                estadoTarea == EstadoTarea.EN_CURSO && prioridadAlta ->
                                    "La tarea está en curso y es de prioridad alta."
                                estadoTarea == EstadoTarea.EN_CURSO ->
                                    "La tarea está en curso."
                                estadoTarea == EstadoTarea.COMPLETADA && prioridadAlta ->
                                    "La tarea fue completada y era de prioridad alta."
                                else ->
                                    "La tarea fue completada."
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Guardar tarea")
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Resumen",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (nombreTarea.isBlank()) "Tarea: No ingresada" else "Tarea: $nombreTarea",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = if (fechaInicio.isBlank()) "Fecha de inicio: No ingresada" else "Fecha de inicio: $fechaInicio",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = if (fechaFin.isBlank()) "Fecha de fin: No ingresada" else "Fecha de fin: $fechaFin",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Estado actual: ${
                            when (estadoTarea) {
                                EstadoTarea.PENDIENTE -> "Pendiente"
                                EstadoTarea.EN_CURSO -> "En curso"
                                EstadoTarea.COMPLETADA -> "Completada"
                            }
                        }",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = if (prioridadAlta) "Prioridad: Alta" else "Prioridad: Normal",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = mensaje,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Modo oscuro",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = if (darkTheme) "Activado" else "Desactivado",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Switch(
                        checked = darkTheme,
                        onCheckedChange = { onToggleTheme() }
                    )
                }
            }
        }
    }
}
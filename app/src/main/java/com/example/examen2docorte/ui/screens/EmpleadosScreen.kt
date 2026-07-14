package com.example.examen2docorte.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.examen2docorte.R
import com.example.examen2docorte.models.Empleado
import com.example.examen2docorte.viewmodels.EmpleadosUiState
import com.example.examen2docorte.viewmodels.EmpleadosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmpleadosScreen(
    onBack: () -> Unit,
    onAddEmpleado: () -> Unit,
    onEditEmpleado: (String) -> Unit,
    viewModel: EmpleadosViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var empleadoToDelete by remember { mutableStateOf<Empleado?>(null) }

    // Diálogo de confirmación de borrado
    empleadoToDelete?.let { emp ->
        AlertDialog(
            onDismissRequest = { empleadoToDelete = null },
            shape = RoundedCornerShape(20.dp),
            containerColor = Color.White,
            icon = {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFFEBEE)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Delete, contentDescription = null, tint = Color(0xFFB00020))
                }
            },
            title = {
                Text(
                    "¿Eliminar empleado?",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            },
            text = {
                Text(
                    "Se eliminará a ${emp.nombre} ${emp.apellido} de forma permanente.",
                    color = Color(0xFF6C757D),
                    fontSize = 14.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteEmpleado(emp.id)
                        empleadoToDelete = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB00020)),
                    shape = RoundedCornerShape(10.dp)
                ) { Text("Eliminar") }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = { empleadoToDelete = null },
                    shape = RoundedCornerShape(10.dp)
                ) { Text("Cancelar") }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = stringResource(R.string.employees_title),
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        if (uiState is EmpleadosUiState.Success) {
                            Text(
                                text = "${(uiState as EmpleadosUiState.Success).empleados.size} registros",
                                fontSize = 12.sp,
                                color = Color(0xFF6C757D)
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = Color(0xFF212529),
                    navigationIconContentColor = Color(0xFF212529)
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddEmpleado,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar empleado")
            }
        },
        containerColor = Color(0xFFF8F9FA)
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (val state = uiState) {
                is EmpleadosUiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.primary,
                        strokeWidth = 2.dp
                    )
                }

                is EmpleadosUiState.Error -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "⚠️ ${stringResource(R.string.error_loading)}",
                            color = Color(0xFF6C757D),
                            fontSize = 15.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        FilledTonalButton(onClick = viewModel::loadEmpleados) {
                            Icon(Icons.Default.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Reintentar")
                        }
                    }
                }

                is EmpleadosUiState.Success -> {
                    if (state.empleados.isEmpty()) {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("👥", fontSize = 48.sp)
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Sin empleados registrados",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF495057)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Toca el botón + para agregar el primero",
                                fontSize = 13.sp,
                                color = Color(0xFF6C757D)
                            )
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(
                                start = 20.dp,
                                end = 20.dp,
                                top = 16.dp,
                                bottom = 88.dp // espacio para el FAB
                            ),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(
                                items = state.empleados,
                                key = { it.id }
                            ) { empleado ->
                                EmpleadoSwipeCard(
                                    empleado = empleado,
                                    onEdit = { onEditEmpleado(empleado.id) },
                                    onDelete = { empleadoToDelete = empleado }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EmpleadoSwipeCard(
    empleado: Empleado,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart) {
                onDelete()
                false // No eliminamos la card hasta confirmar en el diálogo
            } else false
        }
    )

    SwipeToDismissBox(
        state = dismissState,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            val color by animateColorAsState(
                targetValue = when (dismissState.targetValue) {
                    SwipeToDismissBoxValue.EndToStart -> Color(0xFFFFEBEE)
                    else -> Color(0xFFF8F9FA)
                },
                label = "swipe_bg"
            )
            val scale by animateFloatAsState(
                targetValue = if (dismissState.targetValue == SwipeToDismissBoxValue.Settled) 0.75f else 1f,
                label = "icon_scale"
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(16.dp))
                    .background(color)
                    .padding(end = 20.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar",
                    modifier = Modifier.scale(scale),
                    tint = Color(0xFFB00020)
                )
            }
        }
    ) {
        EmpleadoCard(empleado = empleado, onEdit = onEdit, onDelete = onDelete)
    }
}

@Composable
private fun EmpleadoCard(
    empleado: Empleado,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val initials = "${empleado.nombre.firstOrNull() ?: ""}${empleado.apellido.firstOrNull() ?: ""}"
    val avatarColors = listOf(
        Color(0xFF3F51B5), Color(0xFF1E88E5), Color(0xFF00897B),
        Color(0xFF7B1FA2), Color(0xFFE53935)
    )
    val avatarColor = avatarColors[empleado.id.hashCode().and(0xF) % avatarColors.size]

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar circular
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(avatarColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = initials.uppercase(),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${empleado.nombre} ${empleado.apellido}",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp,
                    color = Color(0xFF212529)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = empleado.email,
                    fontSize = 12.sp,
                    color = Color(0xFF6C757D)
                )
                Spacer(modifier = Modifier.height(8.dp))
                // Chip de puesto
                empleado.puesto?.let { puesto ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(50.dp),
                            color = Color(0xFFE8EAF6)
                        ) {
                            Text(
                                text = puesto.nombre,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF3F51B5)
                            )
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "· ${puesto.departamento}",
                            fontSize = 11.sp,
                            color = Color(0xFF9E9E9E)
                        )
                    }
                } ?: Text(
                    text = "Sin puesto asignado",
                    fontSize = 12.sp,
                    color = Color(0xFF9E9E9E)
                )
            }

            // Acciones
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                IconButton(
                    onClick = onEdit,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = "Editar",
                        tint = Color(0xFF3F51B5),
                        modifier = Modifier.size(18.dp)
                    )
                }
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Eliminar",
                        tint = Color(0xFFE53935),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

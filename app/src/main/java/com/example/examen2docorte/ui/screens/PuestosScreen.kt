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
import com.example.examen2docorte.models.Puesto
import com.example.examen2docorte.viewmodels.PuestosUiState
import com.example.examen2docorte.viewmodels.PuestosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PuestosScreen(
    onBack: () -> Unit,
    onAddPuesto: () -> Unit,
    onEditPuesto: (String) -> Unit,
    viewModel: PuestosViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var puestoToDelete by remember { mutableStateOf<Puesto?>(null) }

    // Diálogo de confirmación de borrado
    puestoToDelete?.let { puesto ->
        AlertDialog(
            onDismissRequest = { puestoToDelete = null },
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
                    "¿Eliminar puesto?",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            },
            text = {
                Text(
                    "Se eliminará el puesto '${puesto.nombre}' de forma permanente.",
                    color = Color(0xFF6C757D),
                    fontSize = 14.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deletePuesto(puesto.id)
                        puestoToDelete = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB00020)),
                    shape = RoundedCornerShape(10.dp)
                ) { Text("Eliminar") }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = { puestoToDelete = null },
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
                            text = stringResource(R.string.positions_title),
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        if (uiState is PuestosUiState.Success) {
                            Text(
                                text = "${(uiState as PuestosUiState.Success).puestos.size} registros",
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
                onClick = onAddPuesto,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar puesto")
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
                is PuestosUiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.primary,
                        strokeWidth = 2.dp
                    )
                }

                is PuestosUiState.Error -> {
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
                        FilledTonalButton(onClick = viewModel::loadPuestos) {
                            Icon(Icons.Default.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Reintentar")
                        }
                    }
                }

                is PuestosUiState.Success -> {
                    if (state.puestos.isEmpty()) {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("🏢", fontSize = 48.sp)
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Sin puestos registrados",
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
                                items = state.puestos,
                                key = { it.id }
                            ) { puesto ->
                                PuestoSwipeCard(
                                    puesto = puesto,
                                    onEdit = { onEditPuesto(puesto.id) },
                                    onDelete = { puestoToDelete = puesto }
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
private fun PuestoSwipeCard(
    puesto: Puesto,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart) {
                onDelete()
                false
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
        PuestoCard(puesto = puesto, onEdit = onEdit, onDelete = onDelete)
    }
}

@Composable
private fun PuestoCard(
    puesto: Puesto,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val initial = puesto.nombre.firstOrNull()?.uppercase() ?: "P"
    val avatarColors = listOf(
        Color(0xFF3F51B5), Color(0xFF1E88E5), Color(0xFF00897B),
        Color(0xFF7B1FA2), Color(0xFFF57C00)
    )
    val avatarColor = avatarColors[puesto.id.hashCode().and(0xF) % avatarColors.size]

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
            // Avatar con inicial
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(avatarColor.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = initial,
                    color = avatarColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = puesto.nombre,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp,
                    color = Color(0xFF212529)
                )
                Spacer(modifier = Modifier.height(2.dp))
                if (puesto.descripcion.isNotBlank()) {
                    Text(
                        text = puesto.descripcion,
                        fontSize = 13.sp,
                        color = Color(0xFF6C757D),
                        lineHeight = 18.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = avatarColor.copy(alpha = 0.1f)
                ) {
                    Text(
                        text = puesto.departamento,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = avatarColor
                    )
                }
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

package com.example.examen2docorte.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examen2docorte.models.Puesto
import com.example.examen2docorte.ui.components.HrButton
import com.example.examen2docorte.ui.components.HrTextField
import com.example.examen2docorte.viewmodels.CrudResult
import com.example.examen2docorte.viewmodels.PuestosUiState
import com.example.examen2docorte.viewmodels.PuestosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditPuestoScreen(
    puestoId: String?,           // null = modo Agregar, non-null = modo Editar
    onBack: () -> Unit,
    viewModel: PuestosViewModel
) {
    val crudResult by viewModel.crudResult.collectAsState()
    val puestosState by viewModel.uiState.collectAsState()

    // Pre-cargar datos si editamos
    val puestoActual = remember(puestoId, puestosState) {
        if (puestoId != null && puestosState is PuestosUiState.Success) {
            (puestosState as PuestosUiState.Success).puestos.find { it.id == puestoId }
        } else null
    }

    // Estado del formulario
    var nombre by remember { mutableStateOf(puestoActual?.nombre ?: "") }
    var departamento by remember { mutableStateOf(puestoActual?.departamento ?: "") }
    var descripcion by remember { mutableStateOf(puestoActual?.descripcion ?: "") }

    // Actualizar campos cuando cargue el puesto actual
    LaunchedEffect(puestoActual) {
        puestoActual?.let {
            nombre = it.nombre
            departamento = it.departamento
            descripcion = it.descripcion
        }
    }

    // Validaciones
    var nombreError by remember { mutableStateOf(false) }
    var departamentoError by remember { mutableStateOf(false) }

    // Navegar atrás si la operación fue exitosa
    LaunchedEffect(crudResult) {
        if (crudResult is CrudResult.Success) {
            viewModel.resetCrudResult()
            onBack()
        }
    }

    val isLoading = crudResult is CrudResult.Loading
    val isEditing = puestoId != null
    val title = if (isEditing) "Editar Puesto" else "Nuevo Puesto"

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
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
        containerColor = Color(0xFFF8F9FA)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SectionLabel("Detalles del Puesto")

            HrTextField(
                value = nombre,
                onValueChange = { nombre = it; nombreError = false },
                label = "Nombre del Puesto",
                isError = nombreError
            )
            if (nombreError) ErrorText("El nombre es obligatorio")

            HrTextField(
                value = departamento,
                onValueChange = { departamento = it; departamentoError = false },
                label = "Departamento",
                isError = departamentoError
            )
            if (departamentoError) ErrorText("El departamento es obligatorio")
            
            SectionLabel("Información Adicional")

            HrTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = "Descripción breve (Opcional)"
            )

            // ─── Error general del CRUD ───
            if (crudResult is CrudResult.Error) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "⚠️ ${(crudResult as CrudResult.Error).message}",
                        color = Color(0xFFB00020),
                        fontSize = 13.sp,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            HrButton(
                text = if (isEditing) "Guardar Cambios" else "Registrar Puesto",
                isLoading = isLoading,
                onClick = {
                    nombreError = nombre.isBlank()
                    departamentoError = departamento.isBlank()

                    if (!nombreError && !departamentoError) {
                        val puesto = Puesto(
                            id = puestoId ?: "",
                            nombre = nombre.trim(),
                            departamento = departamento.trim(),
                            descripcion = descripcion.trim()
                        )
                        if (isEditing) viewModel.updatePuesto(puesto)
                        else viewModel.addPuesto(puesto)
                    }
                }
            )
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text.uppercase(),
        fontSize = 11.sp,
        fontWeight = FontWeight.SemiBold,
        color = Color(0xFF6C757D),
        letterSpacing = 1.2.sp
    )
}

@Composable
private fun ErrorText(text: String) {
    Text(
        text = text,
        color = MaterialTheme.colorScheme.error,
        fontSize = 12.sp,
        modifier = Modifier.padding(start = 4.dp)
    )
}

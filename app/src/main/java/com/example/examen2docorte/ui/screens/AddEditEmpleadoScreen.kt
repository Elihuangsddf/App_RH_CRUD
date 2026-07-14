package com.example.examen2docorte.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examen2docorte.models.Empleado
import com.example.examen2docorte.models.Puesto
import com.example.examen2docorte.ui.components.HrButton
import com.example.examen2docorte.ui.components.HrTextField
import com.example.examen2docorte.viewmodels.CrudResult
import com.example.examen2docorte.viewmodels.EmpleadosUiState
import com.example.examen2docorte.viewmodels.EmpleadosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditEmpleadoScreen(
    empleadoId: String?,           // null = modo Agregar, non-null = modo Editar
    onBack: () -> Unit,
    viewModel: EmpleadosViewModel
) {
    val crudResult by viewModel.crudResult.collectAsState()
    val puestos by viewModel.puestos.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    // Pre-cargar datos si editamos
    val empleadoActual = remember(empleadoId, uiState) {
        if (empleadoId != null && uiState is EmpleadosUiState.Success) {
            (uiState as EmpleadosUiState.Success).empleados.find { it.id == empleadoId }
        } else null
    }

    // Estado del formulario
    var nombre by remember { mutableStateOf(empleadoActual?.nombre ?: "") }
    var apellido by remember { mutableStateOf(empleadoActual?.apellido ?: "") }
    var email by remember { mutableStateOf(empleadoActual?.email ?: "") }
    var selectedPuesto by remember { mutableStateOf<Puesto?>(empleadoActual?.puesto) }
    var dropdownExpanded by remember { mutableStateOf(false) }

    // Actualizar campos cuando cargue el empleado actual
    LaunchedEffect(empleadoActual) {
        empleadoActual?.let {
            nombre = it.nombre
            apellido = it.apellido
            email = it.email
            selectedPuesto = it.puesto
        }
    }

    // Validaciones
    var nombreError by remember { mutableStateOf(false) }
    var apellidoError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var puestoError by remember { mutableStateOf(false) }

    // Navegar atrás si la operación fue exitosa
    LaunchedEffect(crudResult) {
        if (crudResult is CrudResult.Success) {
            viewModel.resetCrudResult()
            onBack()
        }
    }

    val isLoading = crudResult is CrudResult.Loading
    val isEditing = empleadoId != null
    val title = if (isEditing) "Editar Empleado" else "Nuevo Empleado"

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
            // ─── Sección: Datos Personales ───
            SectionLabel("Datos Personales")

            HrTextField(
                value = nombre,
                onValueChange = { nombre = it; nombreError = false },
                label = "Nombre",
                isError = nombreError
            )
            if (nombreError) ErrorText("El nombre es obligatorio")

            HrTextField(
                value = apellido,
                onValueChange = { apellido = it; apellidoError = false },
                label = "Apellido",
                isError = apellidoError
            )
            if (apellidoError) ErrorText("El apellido es obligatorio")

            // ─── Sección: Contacto ───
            SectionLabel("Contacto")

            HrTextField(
                value = email,
                onValueChange = { email = it; emailError = false },
                label = "Correo electrónico",
                isError = emailError
            )
            if (emailError) ErrorText("Ingresa un correo válido")

            // ─── Sección: Puesto ───
            SectionLabel("Puesto Asignado")

            // Dropdown de puestos
            ExposedDropdownMenuBox(
                expanded = dropdownExpanded,
                onExpandedChange = { dropdownExpanded = !dropdownExpanded }
            ) {
                OutlinedTextField(
                    value = selectedPuesto?.nombre ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Seleccionar Puesto") },
                    trailingIcon = {
                        Icon(Icons.Default.ExpandMore, contentDescription = null)
                    },
                    isError = puestoError,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(MenuAnchorType.PrimaryEditable),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color(0xFFDEE2E6),
                        focusedLabelColor = MaterialTheme.colorScheme.primary,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color(0xFFF8F9FA)
                    )
                )
                ExposedDropdownMenu(
                    expanded = dropdownExpanded,
                    onDismissRequest = { dropdownExpanded = false },
                    modifier = Modifier.background(Color.White)
                ) {
                    puestos.forEach { puesto ->
                        DropdownMenuItem(
                            text = {
                                Column {
                                    Text(
                                        text = puesto.nombre,
                                        fontWeight = FontWeight.Medium,
                                        fontSize = 14.sp
                                    )
                                    Text(
                                        text = puesto.departamento,
                                        fontSize = 12.sp,
                                        color = Color(0xFF6C757D)
                                    )
                                }
                            },
                            onClick = {
                                selectedPuesto = puesto
                                puestoError = false
                                dropdownExpanded = false
                            },
                            leadingIcon = if (selectedPuesto?.id == puesto.id) {
                                {
                                    Icon(
                                        Icons.Default.Check,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            } else null
                        )
                    }
                }
            }
            if (puestoError) ErrorText("Selecciona un puesto")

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

            // ─── Botón de Guardar ───
            HrButton(
                text = if (isEditing) "Guardar Cambios" else "Registrar Empleado",
                isLoading = isLoading,
                onClick = {
                    // Validar
                    nombreError = nombre.isBlank()
                    apellidoError = apellido.isBlank()
                    emailError = email.isBlank() || !email.contains("@")
                    puestoError = selectedPuesto == null

                    if (!nombreError && !apellidoError && !emailError && !puestoError) {
                        val emp = Empleado(
                            id = empleadoId ?: "",
                            nombre = nombre.trim(),
                            apellido = apellido.trim(),
                            email = email.trim(),
                            puestoId = selectedPuesto!!.id
                        )
                        if (isEditing) viewModel.updateEmpleado(emp)
                        else viewModel.addEmpleado(emp)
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


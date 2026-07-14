package com.example.examen2docorte.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen2docorte.models.Empleado
import com.example.examen2docorte.models.Puesto
import com.example.examen2docorte.services.HrRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class EmpleadosUiState {
    object Loading : EmpleadosUiState()
    data class Success(val empleados: List<Empleado>) : EmpleadosUiState()
    data class Error(val message: String) : EmpleadosUiState()
}

sealed class CrudResult {
    object Idle : CrudResult()
    object Loading : CrudResult()
    object Success : CrudResult()
    data class Error(val message: String) : CrudResult()
}

class EmpleadosViewModel(
    private val repository: HrRepository = HrRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<EmpleadosUiState>(EmpleadosUiState.Loading)
    val uiState: StateFlow<EmpleadosUiState> = _uiState

    private val _crudResult = MutableStateFlow<CrudResult>(CrudResult.Idle)
    val crudResult: StateFlow<CrudResult> = _crudResult

    // Lista de puestos para el dropdown en el formulario
    private val _puestos = MutableStateFlow<List<Puesto>>(emptyList())
    val puestos: StateFlow<List<Puesto>> = _puestos

    init {
        loadEmpleados()
        loadPuestos()
    }

    /** Escucha en tiempo real los cambios de Firestore */
    fun loadEmpleados() {
        viewModelScope.launch {
            _uiState.value = EmpleadosUiState.Loading
            repository.getEmpleadosFlow().collect { result ->
                _uiState.value = result.fold(
                    onSuccess = { EmpleadosUiState.Success(it) },
                    onFailure = { EmpleadosUiState.Error(it.message ?: "Error al cargar empleados") }
                )
            }
        }
    }

    fun loadPuestos() {
        viewModelScope.launch {
            repository.getPuestos().onSuccess { _puestos.value = it }
        }
    }

    /** Agregar nuevo empleado */
    fun addEmpleado(empleado: Empleado) {
        viewModelScope.launch {
            _crudResult.value = CrudResult.Loading
            _crudResult.value = repository.addEmpleado(empleado).fold(
                onSuccess = { CrudResult.Success },
                onFailure = { CrudResult.Error(it.message ?: "Error al guardar") }
            )
        }
    }

    /** Actualizar empleado existente */
    fun updateEmpleado(empleado: Empleado) {
        viewModelScope.launch {
            _crudResult.value = CrudResult.Loading
            _crudResult.value = repository.updateEmpleado(empleado).fold(
                onSuccess = { CrudResult.Success },
                onFailure = { CrudResult.Error(it.message ?: "Error al actualizar") }
            )
        }
    }

    /** Eliminar empleado por ID */
    fun deleteEmpleado(empleadoId: String) {
        viewModelScope.launch {
            _crudResult.value = CrudResult.Loading
            _crudResult.value = repository.deleteEmpleado(empleadoId).fold(
                onSuccess = { CrudResult.Success },
                onFailure = { CrudResult.Error(it.message ?: "Error al eliminar") }
            )
        }
    }

    fun resetCrudResult() {
        _crudResult.value = CrudResult.Idle
    }
}

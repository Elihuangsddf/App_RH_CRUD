package com.example.examen2docorte.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen2docorte.models.Puesto
import com.example.examen2docorte.services.HrRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class PuestosUiState {
    object Loading : PuestosUiState()
    data class Success(val puestos: List<Puesto>) : PuestosUiState()
    data class Error(val message: String) : PuestosUiState()
}

class PuestosViewModel(
    private val repository: HrRepository = HrRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<PuestosUiState>(PuestosUiState.Loading)
    val uiState: StateFlow<PuestosUiState> = _uiState

    private val _crudResult = MutableStateFlow<CrudResult>(CrudResult.Idle)
    val crudResult: StateFlow<CrudResult> = _crudResult

    init {
        loadPuestos()
    }

    fun loadPuestos() {
        viewModelScope.launch {
            _uiState.value = PuestosUiState.Loading
            repository.getPuestosFlow().collect { result ->
                _uiState.value = result.fold(
                    onSuccess = { PuestosUiState.Success(it) },
                    onFailure = { PuestosUiState.Error(it.message ?: "Error desconocido") }
                )
            }
        }
    }

    fun addPuesto(puesto: Puesto) {
        viewModelScope.launch {
            _crudResult.value = CrudResult.Loading
            val result = repository.addPuesto(puesto)
            _crudResult.value = result.fold(
                onSuccess = { CrudResult.Success },
                onFailure = { CrudResult.Error(it.message ?: "Error al agregar") }
            )
        }
    }

    fun updatePuesto(puesto: Puesto) {
        viewModelScope.launch {
            _crudResult.value = CrudResult.Loading
            val result = repository.updatePuesto(puesto)
            _crudResult.value = result.fold(
                onSuccess = { CrudResult.Success },
                onFailure = { CrudResult.Error(it.message ?: "Error al actualizar") }
            )
        }
    }

    fun deletePuesto(id: String) {
        viewModelScope.launch {
            // No cambiamos _crudResult aquí para no bloquear la pantalla principal,
            // pero podríamos manejar el error si es necesario.
            repository.deletePuesto(id)
        }
    }

    fun resetCrudResult() {
        _crudResult.value = CrudResult.Idle
    }
}

package com.mesaya.app.presentation

import com.mesaya.app.domain.model.Reserva

/**
 * Estado de la UI que el ViewModel expone mediante StateFlow.
 * La pantalla solo reacciona a este estado — nunca llama lógica directamente.
 */
data class ReservasUiState(
    val reservas: List<Reserva> = emptyList(),
    val mensaje: String? = null,          // mensaje temporal (éxito, error)
    val mostrarFormulario: Boolean = false // controla si se muestra el form de nueva reserva
)

package com.mesaya.app.presentation

import com.mesaya.app.domain.model.Reserva

/**
 * Estado de la UI que el ViewModel expone mediante StateFlow.
 * La pantalla solo reacciona a este estado — nunca llama lógica directamente.
 *
 * OPTIMIZACIÓN (Fase 3):
 * Se agrega el campo [cargando] para manejar la restricción de conectividad.
 * Cuando sea true la UI muestra un indicador de carga en lugar de una lista vacía,
 * lo que mejora la experiencia cuando el repositorio tarde en responder (red lenta).
 */
data class ReservasUiState(
    val reservas: List<Reserva> = emptyList(),
    val mensaje: String? = null,
    val mostrarFormulario: Boolean = false,
    val cargando: Boolean = false        // optimización: indicador de carga
)

package com.mesaya.app.presentation

import androidx.lifecycle.ViewModel
import com.mesaya.app.domain.repository.ReservasRepository
import com.mesaya.app.domain.usecase.CancelarReserva
import com.mesaya.app.domain.usecase.CrearReserva
import com.mesaya.app.domain.usecase.ObtenerReservas
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDateTime

/**
 * ViewModel de la pantalla principal.
 *
 * Recibe el repositorio por constructor (inyección de dependencias manual).
 * Nunca crea el repositorio adentro — eso es responsabilidad de quien lo construye.
 *
 * Expone un StateFlow<ReservasUiState> que la vista observa.
 * El ViewModel sobrevive la rotación de pantalla porque extiende ViewModel.
 *
 * OPTIMIZACIÓN (Fase 3 — restricción de conectividad):
 * La app trabaja con datos en memoria local. Si en el futuro se conecta a
 * un servidor remoto, el ViewModel ya está preparado para manejar el estado
 * de carga (cargando = true) y mostrar los datos locales mientras espera la red.
 * Esto evita que la UI quede en blanco sin conexión.
 */
class ReservasViewModel(repository: ReservasRepository) : ViewModel() {

    // Casos de uso instanciados con el repositorio recibido por constructor
    private val obtenerReservas = ObtenerReservas(repository)
    private val crearReserva    = CrearReserva(repository)
    private val cancelarReserva = CancelarReserva(repository)

    // Estado interno mutable — solo el ViewModel lo modifica
    private val _uiState = MutableStateFlow(ReservasUiState())

    // Estado público inmutable — la vista solo puede leer
    val uiState: StateFlow<ReservasUiState> = _uiState.asStateFlow()

    init {
        cargarReservas()
    }

    /**
     * Carga la lista desde el repositorio local.
     * Activa el indicador de carga brevemente para preparar
     * la UI ante una futura fuente remota.
     */
    fun cargarReservas() {
        _uiState.update { it.copy(cargando = true) }
        val lista = obtenerReservas()
        _uiState.update { it.copy(reservas = lista, cargando = false) }
    }

    fun crearNuevaReserva(nombre: String, fechaHora: LocalDateTime, personas: Int) {
        crearReserva(nombre, fechaHora, personas)
        _uiState.update {
            it.copy(
                reservas = obtenerReservas(),
                mensaje = "Reserva creada para $nombre",
                mostrarFormulario = false,
                cargando = false
            )
        }
    }

    fun cancelar(id: String) {
        val resultado = cancelarReserva(id)
        val mensaje = when (resultado) {
            CancelarReserva.Result.Exitoso       -> "Reserva cancelada correctamente"
            CancelarReserva.Result.FueraDeTiempo -> "No se puede cancelar: faltan 2 horas o menos"
            CancelarReserva.Result.YaCancelada   -> "Esta reserva ya estaba cancelada"
            CancelarReserva.Result.NoEncontrada  -> "Reserva no encontrada"
        }
        _uiState.update {
            it.copy(reservas = obtenerReservas(), mensaje = mensaje)
        }
    }

    fun mostrarFormulario() {
        _uiState.update { it.copy(mostrarFormulario = true, mensaje = null) }
    }

    fun ocultarFormulario() {
        _uiState.update { it.copy(mostrarFormulario = false) }
    }

    fun limpiarMensaje() {
        _uiState.update { it.copy(mensaje = null) }
    }
}

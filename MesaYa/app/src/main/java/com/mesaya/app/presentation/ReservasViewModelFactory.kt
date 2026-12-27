package com.mesaya.app.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.mesaya.app.domain.repository.ReservasRepository

/**
 * Factory para construir el ViewModel con el repositorio por constructor.
 * Android no sabe cómo pasar parámetros al ViewModel por defecto,
 * por eso se necesita esta factory — es la forma estándar de inyección manual.
 */
class ReservasViewModelFactory(
    private val repository: ReservasRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ReservasViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ReservasViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
    }
}

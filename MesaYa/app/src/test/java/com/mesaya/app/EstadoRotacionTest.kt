package com.mesaya.app

import com.mesaya.app.domain.model.Reserva
import com.mesaya.app.domain.usecase.CrearReserva
import com.mesaya.app.domain.usecase.ObtenerReservas
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.time.LocalDateTime

/**
 * Prueba que verifica que el estado de la lista no se pierde.
 *
 * En la app real el ViewModel sobrevive la rotación porque extiende ViewModel
 * y Android lo mantiene vivo. Aquí simulamos ese comportamiento:
 * el mismo repositorio se consulta dos veces (como si fueran dos instancias
 * de la vista apuntando al mismo ViewModel) y la lista debe ser idéntica.
 */
class EstadoRotacionTest {

    private lateinit var repository: FakeReservasRepository
    private lateinit var crearReserva: CrearReserva
    private lateinit var obtenerReservas: ObtenerReservas

    @Before
    fun setUp() {
        repository = FakeReservasRepository()
        crearReserva = CrearReserva(repository)
        obtenerReservas = ObtenerReservas(repository)
    }

    /**
     * PRUEBA 11: La lista antes y después de "rotar" es la misma.
     * Simula que el ViewModel sobrevive la rotación — el repositorio
     * mantiene los datos y la nueva vista obtiene exactamente la misma lista.
     */
    @Test
    fun `la lista se mantiene igual despues de rotar la pantalla`() {
        // Agregar reservas antes de rotar
        crearReserva("Ana", LocalDateTime.now().plusHours(5), 2)
        crearReserva("Luis", LocalDateTime.now().plusHours(8), 4)

        // Primera consulta — antes de la rotación
        val antesDeRotar = obtenerReservas()

        // Simular rotación: la vista se destruye y se recrea,
        // pero el ViewModel sigue vivo con el mismo repositorio
        val despuesDeRotar = obtenerReservas()

        // La lista debe ser idéntica
        assertEquals(antesDeRotar.size, despuesDeRotar.size)
        assertEquals(antesDeRotar[0].nombre, despuesDeRotar[0].nombre)
        assertEquals(antesDeRotar[1].nombre, despuesDeRotar[1].nombre)
    }
}

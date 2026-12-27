package com.mesaya.app

import com.mesaya.app.domain.usecase.CrearReserva
import com.mesaya.app.domain.usecase.ObtenerReservas
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.time.LocalDateTime

/**
 * Pruebas unitarias del caso de uso CrearReserva.
 */
class CrearReservaTest {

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
     * PRUEBA 8: Crear una reserva la agrega a la lista.
     */
    @Test
    fun `crear reserva la agrega correctamente a la lista`() {
        crearReserva("Carlos", LocalDateTime.now().plusHours(5), 3)

        val resultado = obtenerReservas()

        assertEquals(1, resultado.size)
        assertEquals("Carlos", resultado[0].nombre)
        assertEquals(3, resultado[0].personas)
    }

    /**
     * PRUEBA 9: Crear dos reservas distintas — ambas aparecen en la lista.
     */
    @Test
    fun `crear dos reservas las muestra ambas en la lista`() {
        crearReserva("Pedro", LocalDateTime.now().plusHours(3), 2)
        crearReserva("Sofía", LocalDateTime.now().plusHours(6), 5)

        val resultado = obtenerReservas()

        assertEquals(2, resultado.size)
    }

    /**
     * PRUEBA 10: La reserva creada NO viene cancelada por defecto.
     */
    @Test
    fun `reserva recien creada no esta cancelada`() {
        crearReserva("María", LocalDateTime.now().plusHours(4), 2)

        val resultado = obtenerReservas()

        assertEquals(false, resultado[0].cancelada)
    }
}

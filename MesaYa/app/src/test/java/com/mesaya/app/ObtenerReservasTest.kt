package com.mesaya.app

import com.mesaya.app.domain.model.Reserva
import com.mesaya.app.domain.usecase.ObtenerReservas
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.time.LocalDateTime

/**
 * Pruebas unitarias del caso de uso ObtenerReservas.
 */
class ObtenerReservasTest {

    private lateinit var repository: FakeReservasRepository
    private lateinit var obtenerReservas: ObtenerReservas

    @Before
    fun setUp() {
        repository = FakeReservasRepository()
        obtenerReservas = ObtenerReservas(repository)
    }

    /**
     * PRUEBA 6: La lista solo muestra reservas NO canceladas.
     */
    @Test
    fun `obtener reservas filtra las canceladas`() {
        repository.agregarDirecto(
            Reserva("1", "Ana", LocalDateTime.now().plusHours(5), 2, cancelada = false)
        )
        repository.agregarDirecto(
            Reserva("2", "Luis", LocalDateTime.now().plusHours(3), 4, cancelada = true)
        )

        val resultado = obtenerReservas()

        assertEquals(1, resultado.size)
        assertEquals("Ana", resultado[0].nombre)
    }

    /**
     * PRUEBA 7: Si no hay reservas, retorna lista vacía.
     */
    @Test
    fun `obtener reservas sin datos retorna lista vacia`() {
        val resultado = obtenerReservas()
        assertEquals(0, resultado.size)
    }
}

package com.mesaya.app

import com.mesaya.app.domain.model.Reserva
import com.mesaya.app.domain.usecase.CancelarReserva
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.time.LocalDateTime

/**
 * Pruebas unitarias del caso de uso CancelarReserva.
 * Usan FakeReservasRepository — sin Android, sin emulador, sin red.
 */
class CancelarReservaTest {

    private lateinit var repository: FakeReservasRepository
    private lateinit var cancelarReserva: CancelarReserva
    private val ahora = LocalDateTime.of(2025, 1, 1, 12, 0)

    @Before
    fun setUp() {
        repository = FakeReservasRepository()
        cancelarReserva = CancelarReserva(repository)
    }

    /**
     * PRUEBA 1: Se puede cancelar si faltan MÁS de 2 horas.
     */
    @Test
    fun `cancelar reserva con mas de dos horas devuelve Exitoso`() {
        repository.agregarDirecto(
            Reserva(id = "A", nombre = "Test", fechaHora = ahora.plusHours(5), personas = 2)
        )

        val resultado = cancelarReserva("A", ahora)

        assertEquals(CancelarReserva.Result.Exitoso, resultado)
    }

    /**
     * PRUEBA 2: NO se puede cancelar si faltan 2 horas o menos.
     */
    @Test
    fun `cancelar reserva con dos horas o menos devuelve FueraDeTiempo`() {
        repository.agregarDirecto(
            Reserva(id = "B", nombre = "Test", fechaHora = ahora.plusHours(1), personas = 2)
        )

        val resultado = cancelarReserva("B", ahora)

        assertEquals(CancelarReserva.Result.FueraDeTiempo, resultado)
    }

    /**
     * PRUEBA 3: Cancelar con exactamente 2 horas de diferencia → FueraDeTiempo.
     * El límite es ESTRICTO: debe ser MÁS de 2 horas.
     */
    @Test
    fun `cancelar reserva con exactamente dos horas devuelve FueraDeTiempo`() {
        repository.agregarDirecto(
            Reserva(id = "C", nombre = "Test", fechaHora = ahora.plusHours(2), personas = 3)
        )

        val resultado = cancelarReserva("C", ahora)

        assertEquals(CancelarReserva.Result.FueraDeTiempo, resultado)
    }

    /**
     * PRUEBA 4: Cancelar una reserva que no existe → NoEncontrada.
     */
    @Test
    fun `cancelar reserva inexistente devuelve NoEncontrada`() {
        val resultado = cancelarReserva("ID_FALSO", ahora)

        assertEquals(CancelarReserva.Result.NoEncontrada, resultado)
    }

    /**
     * PRUEBA 5: Cancelar una reserva ya cancelada → YaCancelada.
     */
    @Test
    fun `cancelar reserva ya cancelada devuelve YaCancelada`() {
        repository.agregarDirecto(
            Reserva(id = "D", nombre = "Test", fechaHora = ahora.plusHours(5), personas = 2, cancelada = true)
        )

        val resultado = cancelarReserva("D", ahora)

        assertEquals(CancelarReserva.Result.YaCancelada, resultado)
    }
}

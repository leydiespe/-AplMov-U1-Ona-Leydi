package com.mesaya.app.presentation

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.mesaya.app.R
import com.mesaya.app.data.ReservasRepositoryImpl
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Pantalla principal de MesaYa.
 *
 * Responsabilidades de esta clase:
 *  - Observar el StateFlow del ViewModel y actualizar la UI
 *  - Registrar los callbacks del ciclo de vida con Log.d (pedido por la tarea)
 *  - Delegar TODA la lógica al ViewModel — nunca toma decisiones aquí
 */
class MainActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "MesaYa_Lifecycle"
    }

    // El ViewModel se crea con la Factory que inyecta el repositorio por constructor.
    // viewModels() garantiza que sobreviva la rotación de pantalla.
    private val viewModel: ReservasViewModel by viewModels {
        ReservasViewModelFactory(ReservasRepositoryImpl())
    }

    private lateinit var listaReservas: ListView
    private lateinit var btnNuevaReserva: Button
    private lateinit var formNuevaReserva: LinearLayout
    private lateinit var etNombre: EditText
    private lateinit var etPersonas: EditText
    private lateinit var btnGuardar: Button
    private lateinit var btnCancelarForm: Button
    private lateinit var tvMensaje: TextView
    private lateinit var progressCargando: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate: actividad creada")
        setContentView(R.layout.activity_main)

        inicializarVistas()
        configurarBotones()
        observarEstado()
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume: actividad visible e interactiva")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause: actividad en segundo plano")
    }

    private fun inicializarVistas() {
        listaReservas    = findViewById(R.id.listaReservas)
        btnNuevaReserva  = findViewById(R.id.btnNuevaReserva)
        formNuevaReserva = findViewById(R.id.formNuevaReserva)
        etNombre         = findViewById(R.id.etNombre)
        etPersonas       = findViewById(R.id.etPersonas)
        btnGuardar       = findViewById(R.id.btnGuardar)
        btnCancelarForm  = findViewById(R.id.btnCancelarForm)
        tvMensaje        = findViewById(R.id.tvMensaje)
        progressCargando = findViewById(R.id.progressCargando)
    }

    private fun configurarBotones() {
        btnNuevaReserva.setOnClickListener {
            viewModel.mostrarFormulario()
        }

        btnCancelarForm.setOnClickListener {
            viewModel.ocultarFormulario()
        }

        btnGuardar.setOnClickListener {
            val nombre   = etNombre.text.toString().trim()
            val personas = etPersonas.text.toString().toIntOrNull() ?: 0

            if (nombre.isEmpty() || personas <= 0) {
                Toast.makeText(this, "Completa todos los campos correctamente", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Fecha fija: 5 horas desde ahora para la demo
            val fechaHora = LocalDateTime.now().plusHours(5)
            viewModel.crearNuevaReserva(nombre, fechaHora, personas)
            etNombre.text.clear()
            etPersonas.text.clear()
        }
    }

    private fun observarEstado() {
        lifecycleScope.launch {
            viewModel.uiState.collect { estado ->

                // OPTIMIZACIÓN: mostrar indicador de carga mientras llegan los datos
                // Mitiga la restricción de conectividad — el usuario sabe que la app trabaja
                progressCargando.visibility =
                    if (estado.cargando) View.VISIBLE else View.GONE

                // Actualizar visibilidad del formulario
                formNuevaReserva.visibility =
                    if (estado.mostrarFormulario) View.VISIBLE else View.GONE

                // Mostrar mensaje si hay uno
                if (estado.mensaje != null) {
                    tvMensaje.text = estado.mensaje
                    tvMensaje.visibility = View.VISIBLE
                    tvMensaje.postDelayed({
                        tvMensaje.visibility = View.GONE
                        viewModel.limpiarMensaje()
                    }, 3000)
                }

                // Actualizar lista de reservas
                val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
                val items = estado.reservas.map { reserva ->
                    "${reserva.nombre} — ${reserva.fechaHora.format(formatter)} (${reserva.personas} personas)"
                }

                val adapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_list_item_1, items)
                listaReservas.adapter = adapter

                // Tap en un ítem → cancelar esa reserva
                listaReservas.setOnItemClickListener { _, _, position, _ ->
                    val reserva = estado.reservas[position]
                    viewModel.cancelar(reserva.id)
                }
            }
        }
    }
}

# MesaYa — App de Reservas de Mesas

Aplicación Android nativa desarrollada en Kotlin como parte de la Actividad 1 de la asignatura **Aplicaciones Móviles** (UPS Virtual 2026).

---

## Descripción

MesaYa permite a los usuarios **listar, crear y cancelar reservas de mesas** en un restaurante ficticio. La cancelación solo es posible si faltan más de dos horas para la reserva.

---

## Diagrama de Capas

```
┌─────────────────────────────────────────┐
│          PRESENTACIÓN                   │
│  MainActivity + ReservasViewModel       │
│  Observa StateFlow<ReservasUiState>     │
└─────────────┬───────────────────────────┘
              │ llama casos de uso
              ▼
┌─────────────────────────────────────────┐
│            DOMINIO (Kotlin puro)        │
│  Reserva · ReservasRepository           │
│  CancelarReserva · CrearReserva         │
│  ObtenerReservas                        │
└─────────────┬───────────────────────────┘
              │ implementa interfaz
              ▼
┌─────────────────────────────────────────┐
│              DATOS                      │
│  ReservasRepositoryImpl                 │
│  (lista en memoria)                     │
└─────────────────────────────────────────┘
```

**Regla de dependencia:** Presentación → Dominio ← Datos. El dominio no depende de nadie.

---

## Patrón Elegido: MVVM

| Por qué MVVM | Detalle |
|---|---|
| Sobrevive rotación | El ViewModel mantiene el estado al girar el dispositivo |
| Bajo acoplamiento | La vista solo observa el StateFlow, no llama lógica directamente |
| Testeable | El dominio no tiene imports de Android — se prueba con JUnit puro |

---

## Requisitos Funcionales

| # | Requisito | Descripción |
|---|-----------|-------------|
| RF-01 | Listar reservas | Muestra todas las reservas activas |
| RF-02 | Crear reserva | Agrega una nueva reserva con nombre, fecha y personas |
| RF-03 | Cancelar reserva | Cancela solo si faltan más de 2 horas |

---

## Instrucciones de Ejecución

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/leydiespe/-AplMov-U1-Ona-Leydi.git
   ```
2. Abrir la carpeta `MesaYa` en **Android Studio Hedgehog** o superior.
3. Esperar a que Gradle sincronice las dependencias.
4. Ejecutar en un emulador con **API 26** o superior (minSdk 26 por `LocalDateTime`).
5. Para correr las pruebas unitarias: `./gradlew test` o desde Android Studio → Run Tests.

---

## Capturas de Pantalla

<table>
  <tr>
    <td align="center">
      <img src="screenshots/pantalla_principal.jpg" width="200"/>
      <br/><sub>Pantalla principal con lista de reservas</sub>
    </td>
    <td align="center">
      <img src="screenshots/formulario_nueva.jpg" width="200"/>
      <br/><sub>Formulario para crear una nueva reserva</sub>
    </td>
    <td align="center">
      <img src="screenshots/reserva_creada.jpg" width="200"/>
      <br/><sub>Confirmación tras guardar una reserva</sub>
    </td>
  </tr>
  <tr>
    <td align="center">
      <img src="screenshots/error_cancelar.jpg" width="200"/>
      <br/><sub>Error: no se puede cancelar con menos de 2 horas</sub>
    </td>
    <td align="center">
      <img src="screenshots/cancelar_exitoso.jpg" width="200"/>
      <br/><sub>Cancelación exitosa con más de 2 horas</sub>
    </td>
    <td></td>
  </tr>
</table>

---

## Datos del Autor

- **Nombre:** Leydi Ona  
- **Asignatura:** Aplicaciones Móviles — AplMov  
- **Universidad:** Universidad Politécnica Salesiana  
- **Período:** 2026 

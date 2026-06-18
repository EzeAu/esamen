package ar.edu.grupo10

import java.time.LocalDateTime

class ViajeProgramado(
    recorrido: Recorrido,
    fechaHora: LocalDateTime,
    calculadorCosto: CalculadorCosto,
    val topePersonas: Int,
    val deudaPermitida: Double
) : Teletransportacion(recorrido, fechaHora, calculadorCosto) {

    override fun puedeIngresar(cliente: Cliente): Boolean {
        return fechaHora.isAfter(LocalDateTime.now()) &&
                LocalDateTime.now().isBefore(fechaHora.minusHours(2)) &&
                clientes.size < topePersonas &&
                cliente.billetera.deudaActual() <= deudaPermitida
    }
}
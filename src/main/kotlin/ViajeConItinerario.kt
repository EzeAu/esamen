package ar.edu.grupo10

import java.time.LocalDateTime

class ViajeConItinerario(
    recorrido: Recorrido,
    fechaHora: LocalDateTime,
    calculadorCosto: CalculadorCosto
) : Teletransportacion(recorrido, fechaHora, calculadorCosto) {

    override fun puedeIngresar(cliente: Cliente): Boolean {
        val costo = calculadorCosto.calcular(cliente, this)

        return cliente.billetera.tieneSaldoSuficiente(costo) &&
                cliente.tarjeta.tieneMasDeSeisMeses()
    }
}
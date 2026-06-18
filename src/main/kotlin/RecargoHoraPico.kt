package ar.edu.grupo10

class RecargoHoraPico : ModificadorCosto {
    override fun aplicar(costoActual: Double, cliente: Cliente, viaje: Teletransportacion): Double {
        return if (viaje.esHorarioPico()) {
            costoActual + 2.0
        } else {
            costoActual
        }
    }
}

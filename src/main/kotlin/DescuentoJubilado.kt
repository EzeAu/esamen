package ar.edu.grupo10

class DescuentoJubilado : ModificadorCosto {
    override fun aplicar(costoActual: Double, cliente: Cliente, viaje: Teletransportacion): Double {
        return if (cliente.edad() > 65) {
            costoActual * 0.50
        } else {
            costoActual
        }
    }
}
package ar.edu.grupo10

class DescuentoMenorEdad : ModificadorCosto {
    override fun aplicar(costoActual: Double, cliente: Cliente, viaje: Teletransportacion): Double {
        return if (cliente.edad() < 18) {
            costoActual * 0.70
        } else {
            costoActual
        }
    }
}
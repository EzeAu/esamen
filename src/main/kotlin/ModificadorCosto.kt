package ar.edu.grupo10

interface ModificadorCosto {
    fun aplicar(costoActual: Double, cliente: Cliente, viaje: Teletransportacion): Double
}
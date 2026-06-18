package ar.edu.grupo10

class Tramo(
    val origen: PuntoTeletransporte,
    val destino: PuntoTeletransporte
) : Recorrido {

    override fun distanciaKm(calculadorDistancia: CalculadorDistancia): Double {
        return calculadorDistancia.distanciaKm(origen, destino)
    }
}
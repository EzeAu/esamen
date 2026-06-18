package ar.edu.grupo10

interface ServicioDistanciaExterno {
    fun distanciaDirecta(
        x1: Float,
        y1: Float,
        x2: Float,
        y2: Float,
        tipoCalculo: Int
    ): DistanciaEnMillas
}
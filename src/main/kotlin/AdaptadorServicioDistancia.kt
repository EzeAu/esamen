package ar.edu.grupo10

class AdaptadorServicioDistancia(
    private val servicioExterno: ServicioDistanciaExterno
) : CalculadorDistancia {

    override fun distanciaKm(origen: PuntoTeletransporte, destino: PuntoTeletransporte): Double {
        val distanciaEnMillas = servicioExterno.distanciaDirecta(
            x1 = origen.x,
            y1 = origen.y,
            x2 = destino.x,
            y2 = destino.y,
            tipoCalculo = 18
        )


        val millas = distanciaEnMillas.parteEntera +
                distanciaEnMillas.parteDecimal / 100.0

        return millas * 1.609344
    }
}
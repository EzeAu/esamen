package ar.edu.grupo10

class Itinerario(
    val recorridos: MutableList<Recorrido> = mutableListOf()
) : Recorrido {

    override fun distanciaKm(calculadorDistancia: CalculadorDistancia): Double {
        return recorridos.sumOf {
            it.distanciaKm(calculadorDistancia)
        }
    }

    fun agregarRecorrido(recorrido: Recorrido) {
        recorridos.add(recorrido)
    }
}
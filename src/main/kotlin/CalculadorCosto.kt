package ar.edu.grupo10

class CalculadorCosto(
    val modificadores: MutableList<ModificadorCosto> = mutableListOf()
) {
    fun calcular(cliente: Cliente, viaje: Teletransportacion): Double {
        var costo = 5.0

        modificadores.forEach {
            costo = it.aplicar(costo, cliente, viaje)
        }

        return costo
    }

    fun agregarModificador(modificador: ModificadorCosto) {
        modificadores.add(modificador)
    }

    fun quitarModificador(modificador: ModificadorCosto) {
        modificadores.remove(modificador)
    }
}
package ar.edu.grupo10

import java.time.YearMonth

class GeneradorReporteDistancias {

    fun generarPara(cliente: Cliente, mes: YearMonth): ReporteDistancia {
        val distancia = cliente.viajesRealizados
            .filter {
                YearMonth.from(it.fecha) == mes
            }
            .sumOf { it.distanciaKm }

        return ReporteDistancia(
            cliente = cliente,
            mes = mes,
            distanciaKm = distancia
        )
    }

    fun generarPara(clientes: List<Cliente>, mes: YearMonth): List<ReporteDistancia> {
        return clientes.map {
            generarPara(it, mes)
        }
    }
}
package ar.edu.grupo10

import java.time.LocalDate
import java.time.Period

class Cliente(
    val nombre: String,
    val apellido: String,
    val fechaNacimiento: LocalDate,
    val mail: String,
    val tarjeta: TarjetaViajera = TarjetaViajera(),
    val billetera: Billetera = Billetera(),
    val viajesRealizados: MutableList<ViajeRealizado> = mutableListOf()
) {
    fun edad(): Int {
        return Period.between(fechaNacimiento, LocalDate.now()).years
    }

    fun registrarViaje(viajeRealizado: ViajeRealizado) {
        viajesRealizados.add(viajeRealizado)
    }

    fun distanciaRecorridaEnMes(mes: Int, anio: Int): Double {
        return viajesRealizados
            .filter { it.fecha.monthValue == mes && it.fecha.year == anio }
            .sumOf { it.distanciaKm }
    }

    fun nombreCompleto(): String {
        return "$nombre $apellido"
    }
}
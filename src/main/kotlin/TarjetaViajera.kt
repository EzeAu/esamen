package ar.edu.grupo10

import java.time.LocalDate
import java.time.temporal.ChronoUnit

class TarjetaViajera(
    val fechaAlta: LocalDate = LocalDate.now()
) {
    fun antiguedadEnMeses(): Long {
        return ChronoUnit.MONTHS.between(fechaAlta, LocalDate.now())
    }

    fun tieneMasDeSeisMeses(): Boolean {
        return antiguedadEnMeses() > 6
    }
}
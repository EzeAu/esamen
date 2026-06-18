package ar.edu.grupo10

import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.doubles.shouldBeExactly
import java.time.LocalDate
import java.time.LocalDateTime

class CalculadorCostoTests : DescribeSpec({

    isolationMode = IsolationMode.InstancePerTest

    val origen = PuntoTeletransporte("Obelisco", 1f, 1f)
    val destino = PuntoTeletransporte("Rosedal", 2f, 2f)
    val tramo = Tramo(origen, destino)

    fun clienteMenor() = Cliente(
        nombre = "Pedro",
        apellido = "Menor",
        fechaNacimiento = LocalDate.now().minusYears(15),
        mail = "pedro@mail.com"
    )

    fun clienteAdulto() = Cliente(
        nombre = "Ana",
        apellido = "Adulta",
        fechaNacimiento = LocalDate.now().minusYears(30),
        mail = "ana@mail.com"
    )

    fun clienteJubilado() = Cliente(
        nombre = "Carlos",
        apellido = "Jubilado",
        fechaNacimiento = LocalDate.now().minusYears(70),
        mail = "carlos@mail.com"
    )

    fun viajeEnHorarioPico(calculadorCosto: CalculadorCosto) = ViajeProgramado(
        recorrido = tramo,
        fechaHora = LocalDateTime.of(2026, 7, 1, 8, 0),
        calculadorCosto = calculadorCosto,
        topePersonas = 10,
        deudaPermitida = 100.0
    )

    fun viajeFueraDeHorarioPico(calculadorCosto: CalculadorCosto) = ViajeProgramado(
        recorrido = tramo,
        fechaHora = LocalDateTime.of(2026, 7, 1, 12, 0),
        calculadorCosto = calculadorCosto,
        topePersonas = 10,
        deudaPermitida = 100.0
    )

    describe("calculo de costo") {

        it("si no tiene modificadores cobra solamnte el costo base") {
            val calculador = CalculadorCosto()

            val viaje = viajeFueraDeHorarioPico(calculador)

            calculador.calcular(clienteAdulto(), viaje) shouldBeExactly 5.0
        }

        it("aplica descuento del 30 a menores de edad") {
            val calculador = CalculadorCosto(
                mutableListOf(DescuentoMenorEdad())
            )

            val viaje = viajeFueraDeHorarioPico(calculador)

            calculador.calcular(clienteMenor(), viaje) shouldBeExactly 3.5
        }

        it("aplica descuento del 50 a mayores de 65") {
            val calculador = CalculadorCosto(
                mutableListOf(DescuentoJubilado())
            )

            val viaje = viajeFueraDeHorarioPico(calculador)

            calculador.calcular(clienteJubilado(), viaje) shouldBeExactly 2.5
        }

        it("aplica recargo de 2 mangos en horario pico") {
            val calculador = CalculadorCosto(
                mutableListOf(RecargoHoraPico())
            )

            val viaje = viajeEnHorarioPico(calculador)

            calculador.calcular(clienteAdulto(), viaje) shouldBeExactly 7.0
        }

        it("el orden descuento y recargo altera el resultado") {
            val cliente = clienteMenor()

            val calculadorDescuentoLuegoRecargo = CalculadorCosto(
                mutableListOf(
                    DescuentoMenorEdad(),
                    RecargoHoraPico()
                )
            )

            val calculadorRecargoLuegoDescuento = CalculadorCosto(
                mutableListOf(
                    RecargoHoraPico(),
                    DescuentoMenorEdad()
                )
            )

            val viaje1 = viajeEnHorarioPico(calculadorDescuentoLuegoRecargo)
            val viaje2 = viajeEnHorarioPico(calculadorRecargoLuegoDescuento)

            calculadorDescuentoLuegoRecargo.calcular(cliente, viaje1) shouldBeExactly 5.5
            calculadorRecargoLuegoDescuento.calcular(cliente, viaje2) shouldBeExactly 4.8999999999999995
        }
    }
})
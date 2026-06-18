package ar.edu.grupo10

import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.doubles.shouldBeExactly
import io.kotest.matchers.shouldBe
import java.time.LocalDate
import java.time.YearMonth

class ReporteDistanciaTests : DescribeSpec({

    isolationMode = IsolationMode.InstancePerTest

    fun cliente() = Cliente(
        nombre = "Pedro",
        apellido = "Aguilar",
        fechaNacimiento = LocalDate.now().minusYears(30),
        mail = "pedro@mail.com"
    )

    describe("distancia recorrida por usuario y mes") {

        it("calcula la distancia recorrida por un cliente en un mes") {
            val cliente = cliente()

            cliente.registrarViaje(
                ViajeRealizado(
                    fecha = LocalDate.of(2026, 7, 1),
                    distanciaKm = 100.0,
                    costo = 5.0
                )
            )

            cliente.registrarViaje(
                ViajeRealizado(
                    fecha = LocalDate.of(2026, 7, 15),
                    distanciaKm = 32.5,
                    costo = 5.0
                )
            )

            cliente.registrarViaje(
                ViajeRealizado(
                    fecha = LocalDate.of(2026, 8, 1),
                    distanciaKm = 50.0,
                    costo = 5.0
                )
            )

            cliente.distanciaRecorridaEnMes(7, 2026) shouldBeExactly 132.5
        }

        it("genera reporte mensual de distancia") {
            val cliente = cliente()

            cliente.registrarViaje(
                ViajeRealizado(
                    fecha = LocalDate.of(2026, 7, 1),
                    distanciaKm = 132.5,
                    costo = 5.0
                )
            )

            val generador = GeneradorReporteDistancias()

            val reporte = generador.generarPara(cliente, YearMonth.of(2026, 7))

            reporte.cliente shouldBe cliente
            reporte.mes shouldBe YearMonth.of(2026, 7)
            reporte.distanciaKm shouldBeExactly 132.5
        }
    }
})
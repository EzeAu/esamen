package ar.edu.grupo10

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.collections.shouldHaveSize
import java.time.LocalDate
import java.time.LocalDateTime

class ViajeProgramadoTests : DescribeSpec({

    isolationMode = IsolationMode.InstancePerTest

    val origen = PuntoTeletransporte("Obelisco", 1f, 1f)
    val destino = PuntoTeletransporte("Rosedal", 2f, 2f)
    val tramo = Tramo(origen, destino)

    val calculadorCosto = CalculadorCosto()

    fun cliente(
        saldo: Double = 100.0
    ) = Cliente(
        nombre = "Pedro",
        apellido = "Aguilar",
        fechaNacimiento = LocalDate.now().minusYears(30),
        mail = "pedro@mail.com",
        billetera = Billetera(saldo)
    )

    describe("viaje programado") {

        it("permite agregar cliente si cumple las reglas") {
            val viaje = ViajeProgramado(
                recorrido = tramo,
                fechaHora = LocalDateTime.now().plusDays(1),
                calculadorCosto = calculadorCosto,
                topePersonas = 10,
                deudaPermitida = 100.0
            )

            viaje.agregarCliente(cliente())

            viaje.clientes shouldHaveSize 1
        }

        it("rechaza cliente si el viaje esta lleno") {
            val viaje = ViajeProgramado(
                recorrido = tramo,
                fechaHora = LocalDateTime.now().plusDays(1),
                calculadorCosto = calculadorCosto,
                topePersonas = 1,
                deudaPermitida = 100.0
            )

            viaje.agregarCliente(cliente("".length.toDouble()))

            shouldThrow<ClienteNoPuedeIngresarException> {
                viaje.agregarCliente(cliente())
            }
        }

        it("rechaza cliente si supera la deuda permitida") {
            val viaje = ViajeProgramado(
                recorrido = tramo,
                fechaHora = LocalDateTime.now().plusDays(1),
                calculadorCosto = calculadorCosto,
                topePersonas = 10,
                deudaPermitida = 100.0
            )

            val clienteConMuchaDeuda = cliente(saldo = -120.0)

            shouldThrow<ClienteNoPuedeIngresarException> {
                viaje.agregarCliente(clienteConMuchaDeuda)
            }
        }

        it("rechaza cliente si falta menos de dos horas") {
            val viaje = ViajeProgramado(
                recorrido = tramo,
                fechaHora = LocalDateTime.now().plusHours(1),
                calculadorCosto = calculadorCosto,
                topePersonas = 10,
                deudaPermitida = 100.0
            )

            shouldThrow<ClienteNoPuedeIngresarException> {
                viaje.agregarCliente(cliente())
            }
        }
    }
})
package ar.edu.grupo10

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.collections.shouldHaveSize
import java.time.LocalDate
import java.time.LocalDateTime

class ViajeConItinerarioTests : DescribeSpec({

    isolationMode = IsolationMode.InstancePerTest

    val origen = PuntoTeletransporte("Plaza Miserere", 1f, 1f)
    val destino = PuntoTeletransporte("Rosedal", 2f, 2f)

    val itinerario = Itinerario(
        mutableListOf(
            Tramo(origen, destino)
        )
    )

    val calculadorCosto = CalculadorCosto()

    fun cliente(
        saldo: Double = 100.0,
        fechaAltaTarjeta: LocalDate = LocalDate.now().minusMonths(7)
    ) = Cliente(
        nombre = "Pedro",
        apellido = "Aguilar",
        fechaNacimiento = LocalDate.now().minusYears(30),
        mail = "pedro@mail.com",
        tarjeta = TarjetaViajera(fechaAltaTarjeta),
        billetera = Billetera(saldo)
    )

    describe("viaje con itinerario") {

        it("permite agregar cliente si tiene saldo y tarjeta de mas de seis meses") {
            val viaje = ViajeConItinerario(
                recorrido = itinerario,
                fechaHora = LocalDateTime.now().plusDays(1),
                calculadorCosto = calculadorCosto
            )

            viaje.agregarCliente(cliente())

            viaje.clientes shouldHaveSize 1
        }

        it("rechaza cliente si no tiene saldo suficiente") {
            val viaje = ViajeConItinerario(
                recorrido = itinerario,
                fechaHora = LocalDateTime.now().plusDays(1),
                calculadorCosto = calculadorCosto
            )

            shouldThrow<ClienteNoPuedeIngresarException> {
                viaje.agregarCliente(
                    cliente(
                        saldo = 2.0,
                        fechaAltaTarjeta = LocalDate.now().minusMonths(7)
                    )
                )
            }
        }

        it("rechaza cliente si la tarjeta tiene menos de seis meses") {
            val viaje = ViajeConItinerario(
                recorrido = itinerario,
                fechaHora = LocalDateTime.now().plusDays(1),
                calculadorCosto = calculadorCosto
            )

            shouldThrow<ClienteNoPuedeIngresarException> {
                viaje.agregarCliente(
                    cliente(
                        saldo = 100.0,
                        fechaAltaTarjeta = LocalDate.now().minusMonths(2)
                    )
                )
            }
        }
    }
})
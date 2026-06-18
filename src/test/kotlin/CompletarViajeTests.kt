package ar.edu.grupo10

import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.doubles.shouldBeExactly
import io.kotest.matchers.shouldBe
import java.time.LocalDate
import java.time.LocalDateTime

class CompletarViajeTests : DescribeSpec({

    isolationMode = IsolationMode.InstancePerTest

    class CalculadorDistanciaFake : CalculadorDistancia {
        override fun distanciaKm(origen: PuntoTeletransporte, destino: PuntoTeletransporte): Double {
            return 132.5
        }
    }

    data class MailEnviado(
        val destinatario: String,
        val asunto: String,
        val cuerpo: String
    )

    class MailSenderFake : MailSender {
        val mails = mutableListOf<MailEnviado>()

        override fun enviarMail(destinatario: String, asunto: String, cuerpo: String) {
            mails.add(MailEnviado(destinatario, asunto, cuerpo))
        }
    }

    val origen = PuntoTeletransporte("Obelisco", 1f, 1f)
    val destino = PuntoTeletransporte("Corrientes y Dorrego", 2f, 2f)
    val tramo = Tramo(origen, destino)

    fun cliente(
        saldo: Double = 100.0
    ) = Cliente(
        nombre = "Pedro",
        apellido = "Aguilar",
        fechaNacimiento = LocalDate.now().minusYears(30),
        mail = "pedro@mail.com",
        billetera = Billetera(saldo)
    )

    describe("completar viaje") {

        it("cobra el costo del viaje en la billetera del cliente") {
            val cliente = cliente(saldo = 100.0)

            val viaje = ViajeProgramado(
                recorrido = tramo,
                fechaHora = LocalDateTime.now().plusDays(1),
                calculadorCosto = CalculadorCosto(),
                topePersonas = 10,
                deudaPermitida = 100.0
            )

            viaje.agregarCliente(cliente)

            viaje.completarViaje(
                calculadorDistancia = CalculadorDistanciaFake(),
                mailSender = MailSenderFake()
            )

            cliente.billetera.saldo shouldBeExactly 95.0
        }

        it("registra el viaje realizado con distancia y costo") {
            val cliente = cliente(saldo = 100.0)

            val viaje = ViajeProgramado(
                recorrido = tramo,
                fechaHora = LocalDateTime.of(2026, 7, 1, 12, 0),
                calculadorCosto = CalculadorCosto(),
                topePersonas = 10,
                deudaPermitida = 100.0
            )

            viaje.agregarCliente(cliente)

            viaje.completarViaje(
                calculadorDistancia = CalculadorDistanciaFake(),
                mailSender = MailSenderFake()
            )

            cliente.viajesRealizados shouldHaveSize 1
            cliente.viajesRealizados.first().distanciaKm shouldBeExactly 132.5
            cliente.viajesRealizados.first().costo shouldBeExactly 5.0
            cliente.viajesRealizados.first().fecha shouldBe LocalDate.of(2026, 7, 1)
        }

        it("envia mail si el cliente supera el limite de deuda") {
            ConfiguracionSistema.limiteDeudaParaNotificar = 50.0

            val cliente = cliente(saldo = -100.0)

            val viaje = ViajeProgramado(
                recorrido = tramo,
                fechaHora = LocalDateTime.now().plusDays(1),
                calculadorCosto = CalculadorCosto(),
                topePersonas = 10,
                deudaPermitida = 200.0
            )

            val mailSender = MailSenderFake()

            viaje.agregarCliente(cliente)

            viaje.completarViaje(
                calculadorDistancia = CalculadorDistanciaFake(),
                mailSender = mailSender
            )

            mailSender.mails shouldHaveSize 1
            mailSender.mails.first().destinatario shouldBe "pedro@mail.com"
        }
    }
})
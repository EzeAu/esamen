package ar.edu.grupo10

import java.time.LocalDateTime

abstract class Teletransportacion(
    val recorrido: Recorrido,
    val fechaHora: LocalDateTime,
    val calculadorCosto: CalculadorCosto,
    val clientes: MutableList<Cliente> = mutableListOf()
) {
    fun agregarCliente(cliente: Cliente) {
        if (!puedeIngresar(cliente)) {
            throw ClienteNoPuedeIngresarException("El cliente no puede ingresar al viaje")
        }

        clientes.add(cliente)
    }

    fun bajarCliente(cliente: Cliente) {
        clientes.remove(cliente)
    }

    abstract fun puedeIngresar(cliente: Cliente): Boolean

    fun completarViaje(
        calculadorDistancia: CalculadorDistancia,
        mailSender: MailSender
    ) {
        val distancia = recorrido.distanciaKm(calculadorDistancia)

        clientes.forEach { cliente ->
            val costo = calculadorCosto.calcular(cliente, this)

            cliente.billetera.cobrar(costo)

            cliente.registrarViaje(
                ViajeRealizado(
                    fecha = fechaHora.toLocalDate(),
                    distanciaKm = distancia,
                    costo = costo
                )
            )

            if (cliente.billetera.deudaActual() > ConfiguracionSistema.limiteDeudaParaNotificar) {
                mailSender.enviarMail(
                    destinatario = cliente.mail,
                    asunto = "Saldo deudor elevado",
                    cuerpo = "Tu saldo deudor superó los ${ConfiguracionSistema.limiteDeudaParaNotificar} mangos."
                )
            }
        }
    }

    fun esHorarioPico(): Boolean {
        val hora = fechaHora.hour
        return hora in 7..9 || hora in 16..18
    }
}
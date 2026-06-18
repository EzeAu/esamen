package ar.edu.grupo10

interface MailSender {
    fun enviarMail(
        destinatario: String,
        asunto: String,
        cuerpo: String
    )
}
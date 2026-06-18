package ar.edu.grupo10

class Billetera(
    var saldo: Double = 0.0
) {
    fun cobrar(monto: Double) {
        saldo -= monto
    }

    fun deudaActual(): Double {
        return if (saldo < 0) -saldo else 0.0
    }

    fun tieneSaldoSuficiente(monto: Double): Boolean {
        return saldo >= monto
    }
}
package ar.edu.grupo10

class ClienteNoPuedeIngresarException(message: String) : RuntimeException(message)

class ViajeNoDisponibleException(message: String) : RuntimeException(message)
package ar.edu.grupo10

import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.doubles.plusOrMinus
import io.kotest.matchers.shouldBe

class RecorridoDistanciaTests : DescribeSpec({

    isolationMode = IsolationMode.InstancePerTest

    class CalculadorDistanciaFake(
        private val distancia: Double
    ) : CalculadorDistancia {
        override fun distanciaKm(origen: PuntoTeletransporte, destino: PuntoTeletransporte): Double {
            return distancia
        }
    }

    class ServicioDistanciaExternoFake : ServicioDistanciaExterno {
        override fun distanciaDirecta(
            x1: Float,
            y1: Float,
            x2: Float,
            y2: Float,
            tipoCalculo: Int
        ): DistanciaEnMillas {
            return DistanciaEnMillas(
                parteEntera = 10,
                parteDecimal = 50
            )
        }
    }

    val obelisco = PuntoTeletransporte("Obelisco", 1f, 1f)
    val rosedal = PuntoTeletransporte("Rosedal", 2f, 2f)
    val tortoni = PuntoTeletransporte("Cafe Tortoni", 3f, 3f)
    val miserere = PuntoTeletransporte("Plaza Miserere", 4f, 4f)

    describe("recorridos") {

        it("un tramo simple calcula su distancia") {
            val tramo = Tramo(obelisco, rosedal)
            val calculador = CalculadorDistanciaFake(10.0)

            tramo.distanciaKm(calculador) shouldBe 10.0
        }

        it("un itinerario suma la distancia de sus tramos") {
            val itinerario = Itinerario(
                mutableListOf(
                    Tramo(obelisco, rosedal),
                    Tramo(rosedal, tortoni)
                )
            )

            val calculador = CalculadorDistanciaFake(10.0)

            itinerario.distanciaKm(calculador) shouldBe 20.0
        }

        it("un itinerario puede contener otro itinerario") {
            val subItinerario = Itinerario(
                mutableListOf(
                    Tramo(obelisco, rosedal),
                    Tramo(rosedal, tortoni)
                )
            )

            val itinerarioGrande = Itinerario(
                mutableListOf(
                    subItinerario,
                    Tramo(tortoni, miserere)
                )
            )

            val calculador = CalculadorDistanciaFake(10.0)

            itinerarioGrande.distanciaKm(calculador) shouldBe 30.0
        }
    }

    describe("adapter de distancia externa") {

        it("convierte la distancia externa de millas a kilometros") {
            val servicioExterno = ServicioDistanciaExternoFake()
            val adapter = AdaptadorServicioDistancia(servicioExterno)

            val distanciaKm = adapter.distanciaKm(obelisco, rosedal)

            distanciaKm shouldBe (16.898112 plusOrMinus 0.0001)
        }
    }
})
fun main() {
    var distancia: Double
    var disponible: Boolean

    println("Ingresa la distancia en KM del uber/conductor:")
        distancia = readln().toDouble()

        println("Ingrese la disponibilidad del conductor (true/false):")
        disponible = readln().toBoolean()

        if (distancia <= 0.5 && disponible) {
            println("Listo para iniciar recorrido")
        }
        else if (distancia <= 0.5 && !disponible) {
            println("Conductor cercano, pero no disponible")
        }
        else if (distancia > 0.5 && disponible) {
            println("Conductor disponible pero muy lejos, aplicarán tarifas más altas")
        }
        else {
            println("No hay conductores disponibles")
        }
}
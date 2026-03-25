// Funciones de una sola línea
fun celsiusAFahrenheit(c: Double) = (c * 9/5) + 32
fun fahrenheitACelsius(f: Double) = (f - 32) * 5/9
fun celsiusAKelvin(c: Double) = c + 273.15

// Función principal
fun convertir(valor: Double, desde: String, hasta: String): Double {
    return when {
        desde == "C" && hasta == "F" -> celsiusAFahrenheit(valor)
        desde == "F" && hasta == "C" -> fahrenheitACelsius(valor)
        desde == "C" && hasta == "K" -> celsiusAKelvin(valor)
        else -> valor
    }
}

fun main() {
    println("100°C → ${convertir(100.0, "C", "F")}°F")
    println("0°C → ${convertir(0.0, "C", "K")}K")
    println("32°F → ${convertir(32.0, "F", "C")}°C")
}
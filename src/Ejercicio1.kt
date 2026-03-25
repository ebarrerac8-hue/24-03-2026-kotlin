fun main() {
    val peso = 60.0       // kg
    val altura = 1.68     // metros

    val imc = peso / (altura * altura)

    val categoria = when {
        imc < 18.5 -> "Bajo peso"
        imc in 18.5..24.9 -> "Normal"
        imc in 25.0..29.9 -> "Sobrepeso"
        else -> "Obesidad"
    }

    println("IMC: ${String.format("%.2f", imc)}")
    println("Categoría: $categoria")
}
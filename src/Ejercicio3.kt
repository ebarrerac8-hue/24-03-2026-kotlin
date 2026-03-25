data class Estudiante(
    val nombre: String,
    val grado: String,
    val notas: List<Double>
) {
    val promedio: Double
        get() = notas.average()
}

fun main() {
    val estudiantes = listOf(
        Estudiante("Josvin", "5to", listOf(80.0, 90.0, 85.0)),
        Estudiante("Boris", "5to", listOf(60.0, 70.0, 65.0)),
        Estudiante("Eliana", "5to", listOf(95.0, 92.0, 88.0)),
        Estudiante("Carl", "5to", listOf(75.0, 70.0, 80.0)),
        Estudiante("Nina", "5to", listOf(50.0, 60.0, 55.0))
    )

    val aprobados = estudiantes.filter { it.promedio >= 70.0 }

    val ordenados = aprobados.sortedByDescending { it.promedio }

    val top3 = ordenados.take(3)

    println("TOP 3:")
    top3.forEach {
        println("${it.nombre} - ${String.format("%.1f", it.promedio)}")
    }
}
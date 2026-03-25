data class Contacto(
    val nombre: String,
    val telefono: String?,
    val email: String?
)

val contactos = mapOf(
    "1" to Contacto("Boris", "56848961", "Boris@gmail.com"),
    "2" to Contacto("Lesther", null, "Lesther@gmail.com"),
    "3" to Contacto("Carlos", "87789524", null),
    "4" to null
)

fun buscarContacto(id: String): Contacto? {
    return contactos[id]
}

fun main() {
    val contacto = buscarContacto("2")

    // ?. acceso seguro
    val telefono = contacto?.telefono ?: "No disponible"
    val email = contacto?.email ?: "No disponible"

    println("Teléfono: $telefono")
    println("Email: $email")

    // let {}
    contacto?.let {
        println("Contacto encontrado: ${it.nombre}")
    } ?: println("No existe el contacto")
}
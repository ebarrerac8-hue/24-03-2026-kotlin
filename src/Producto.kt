// Data class
data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double,
    var stock: Int
)

// Sealed class
sealed class OpInventario {
    data class Exito(val mensaje: String) : OpInventario()
    data class Error(val mensaje: String) : OpInventario()
    object SinStock : OpInventario()
}

// Base de datos en memoria
val inventario = mutableListOf<Producto>()

// CRUD
fun agregarProducto(producto: Producto): OpInventario {
    inventario.add(producto)
    return OpInventario.Exito("Producto agregado")
}

fun buscarPorId(id: Int): Producto? {
    return inventario.find { it.id == id }
}

fun actualizarStock(id: Int, cantidad: Int): OpInventario {
    val producto = buscarPorId(id)
    return if (producto != null) {
        producto.stock += cantidad
        OpInventario.Exito("Stock actualizado: ${producto.stock}")
    } else {
        OpInventario.Error("Producto no encontrado")
    }
}

fun listarDisponibles(): List<Producto> {
    return inventario.filter { it.stock > 0 }
}

// Extensiones
fun List<Producto>.valorTotal(): Double {
    return this.sumOf { it.precio * it.stock }
}

fun List<Producto>.buscarPorNombre(query: String): List<Producto> {
    return this.filter {
        it.nombre.contains(query, ignoreCase = true)
    }
}

// MAIN
fun main() {
    agregarProducto(Producto(1, "Leche", 10.0, 5))
    agregarProducto(Producto(2, "Pan", 2.0, 20))
    agregarProducto(Producto(3, "Huevos", 1.0, 30))
    agregarProducto(Producto(4, "Queso", 15.0, 3))
    agregarProducto(Producto(5, "Café", 25.0, 0))

    println("Buscar ID 1: ${buscarPorId(1)}")

    println(actualizarStock(1, 5))

    println("Disponibles:")
    listarDisponibles().forEach {
        println("${it.nombre} - Stock: ${it.stock}")
    }

    println("Valor total inventario: ${inventario.valorTotal()}")

    println("Buscar 'pa':")
    inventario.buscarPorNombre("pa").forEach {
        println(it.nombre)
    }
}
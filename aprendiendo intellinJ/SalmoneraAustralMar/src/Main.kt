import kotlinx.coroutines.runBlocking

fun main() {
    val gestor = GestorCentros()

    var opcion: Int
    do {
        mostrarMenu()
        opcion = readLine()?.toIntOrNull() ?: -1

        when (opcion) {
            1 -> registrarCentro(gestor)
            2 -> gestor.listarCentros()
            3 -> buscarCentro(gestor)
            4 -> consultarServidor(gestor)
            5 -> println("Saliendo del programa...")
            else -> println("Opción inválida, intenta de nuevo.")
        }
    } while (opcion != 5)
}

fun mostrarMenu() {
    println("\n===== MENÚ AUSTRALMAR =====")
    println("1. Registrar centro")
    println("2. Listar centros")
    println("3. Buscar centro por ID")
    println("4. Consultar producción en servidor")
    println("5. Salir")
    print("Elige una opción: ")
}
fun registrarCentro(gestor: GestorCentros) {
    print("ID: ")
    val id = readLine()?.toIntOrNull()
    if (id == null) {
        println("ID inválido.")
        return
    }

    print("Nombre: ")
    val nombre = readLine() ?: ""

    print("Ubicación: ")
    val ubicacion = readLine() ?: ""

    print("Producción (toneladas): ")
    val produccion = readLine()?.toDoubleOrNull()
    if (produccion == null) {
        println("Producción inválida.")
        return
    }

    print("Encargado (Enter si no tiene): ")
    val encargadoInput = readLine()
    val encargado = if (encargadoInput.isNullOrBlank()) null else encargadoInput

    val centro = CentroCultivo(id, nombre, ubicacion, produccion, encargado).apply {
        // apply nos deja "configurar" el objeto recién creado y lo devuelve a sí mismo
    }

    gestor.agregarCentro(centro)

    centro.also {
        println("Centro '${it.nombre}' registrado con éxito.")
    }
}

fun buscarCentro(gestor: GestorCentros) {
    print("Ingresa el ID a buscar: ")
    val id = readLine()?.toIntOrNull()
    if (id == null) {
        println("ID inválido.")
        return
    }

    val centro = gestor.buscarPorId(id)

    centro?.let {
        println("Encontrado: ID: ${it.id} | Nombre: ${it.nombre} | Ubicación: ${it.ubicacion} | Producción: ${it.produccionToneladas} ton")
        it.encargado?.let { enc -> println("Encargado: $enc") } ?: println("Encargado no asignado.")
    } ?: println("No existe un centro con ID $id.")
}


fun consultarServidor(gestor: GestorCentros) {
    print("Ingresa el ID del centro a consultar: ")
    val id = readLine()?.toIntOrNull()
    if (id == null) {
        println("ID inválido.")
        return
    }

    val centro = gestor.buscarPorId(id)

    centro?.let {
        runBlocking {
            ServidorSalmonera.consultarProduccion(it)
        }
    } ?: println("No existe un centro con ID $id.")
}
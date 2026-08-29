fun main () {

    //apply = aplicar / crear  una lista y retornar a la vez
    // codigo de una tienda de videojuegos
    println("Bienvenido a Puerto games")
    val productos = mutableListOf<String>().apply {
        add("Nintendo Swicht")
        add("Minecraft")
        add("Control de Xbox")
        add("Audifonos Gamer")
        add("Sega Genesis")
    }

    // 2-also = tambien permite realizar una accion adicional

    // informamos que el catalogo fue creado

    productos.also {
        println("Catalogo creado con : ${it.size} productos")
    }

    //3 - with = con. permite trabajar con una lista sin repetir su nombre

    with(productos) {
        println("Cantidad de Productos: $size")
        // foreach = por cada uno
        forEach { producto ->
            println("- $producto")
        }


    }

    println("\n Busqueda de productos")
    println("Ingresa el producto que desea buscar")
    val nombreBuscado = readln()
    // fin = Buscar / Busca un producto y lo devuelve

    val productoEncontrado = productos.find {
        it.equals(nombreBuscado, ignoreCase = true)
    }

    //4- let = dejar / solamente se ejecuta si el dato no es nulo o null
    productoEncontrado?.let {
        println("Producto encontrado: $it")
    } ?: print("Producto no encontrado.")


    //5- run = ejecutar o correr / va ejecutar operacions y devolver un resultado
    val resumen = productos.run {
        val accesorios = count{
            it.contains("Control") || it.contains("Audifonos")

        }
        """
            TOTAL DE PRODUCTOS: $size
            Accesorios disponibles: $accesorios
            Primer producto de la lista ${first ()}
        """.trim()
    }

}
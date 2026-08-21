import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

// el main de ¿bo agregaR RUNbLOCKING despues del mani () <-

fun main () = runBlocking{
    println("Buscando producto...")

    println("TECHSTORE")
    // llamando a una funcion normal
    //val producto = obtenerProducto()
    //println("Producto Recibido: $producto")

    //Funcion sincronica que va aentregar un resukltado posteriormente

    val tareaProducto = async {
        obtenerProducto()
    }

    println("FIN DEL PROGRAMA")

    // Mientras la tarea esta esperando podemos ejecutar otra funcion
    println("La Aplicacion sigue funcionando")
    println("Mostrando menu: ")
    println("Mostrando promocion....")
    // await = espera/r el resultado de la tarea
    val producto = tareaProducto.await()
    println("Producto recibido: $producto")
    println("FIN DEL PROGRAMA")

}

suspend  fun obtenerProducto():String{
    println("Consultando el servidor")

    // delay simuyla una operacion lenta o que tarda
    delay(6000)

    return "Teclado Gamer RedDragon"

}





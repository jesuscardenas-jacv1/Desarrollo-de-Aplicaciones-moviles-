import kotlinx.coroutines.delay
object ServidorSalmonera {

    suspend fun consultarProduccion(centro: CentroCultivo) {
        println("Consultando producción del centro ${centro.nombre}...")
        delay(2000)
        println("Producción actual: ${centro.produccionToneladas} toneladas")
    }
}
class GestorCentros {
    private val centros = mutableListOf<CentroCultivo>()

    fun agregarCentro(centro: CentroCultivo) {
        centros.add(centro)
    }

    fun listarCentros() {
        if (centros.isEmpty()) {
            println("No hay centros registrados.")
            return
        }
        for (centro in centros) {
            println("ID: ${centro.id} | Nombre: ${centro.nombre} | Ubicación: ${centro.ubicacion} | Producción: ${centro.produccionToneladas} ton")
            centro.encargado?.let {
                println("  Encargado: $it")
            } ?: println("  Encargado no asignado.")
        }
    }

    fun buscarPorId(id: Int): CentroCultivo? {
        return centros.find { it.id == id }
    }
}
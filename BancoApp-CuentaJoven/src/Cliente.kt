class Cliente (
    var nombre: String,
    val rut: String
){
    // Crea una funcion para mostrar informacion
    fun mostrarinformacion(){
        println("Nombre: $nombre")
        println("Rut: $rut")
    }
}
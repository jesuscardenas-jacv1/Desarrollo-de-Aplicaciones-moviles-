fun main(){
    val nombreProducto: String = "Neumático Aro 15"
    var cantidad: Int = 4
    val precio: Double = 45990.0
    val disponible: Boolean = true
    val categoria: Char = 'N'
    val total: Double = precio * cantidad
    println("========================")
    println("       PRODUCTO")
    println("========================")
    println("Producto: $nombreProducto")
    println("Precio: $precio")
    println("Cantidad: $cantidad")
    println("Disponible: $disponible")
    println("Categoría: $categoria")
    println("Total: $total")
}
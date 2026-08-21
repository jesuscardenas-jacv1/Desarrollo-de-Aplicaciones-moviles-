fun main(){

    val notas = listOf(6.5, 3.2, 5.0, 2.8, 4.5)
    for (nota in notas){
        println(nota)
    }
    val notasAprobadas = notas.filter{ nota -> nota >= 4.0 }
    println(notasAprobadas)

    val promedio = notas.average()
    println(promedio)

    val resultado= estaAprobado(5.0)
    println("Esta aprobado: $resultado")

}

fun estaAprobado(nota: Double): Boolean {
    return nota >= 4.0
}
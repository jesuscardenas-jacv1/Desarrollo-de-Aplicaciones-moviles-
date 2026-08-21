class CuentaAhorro(
    numeroCuenta: Int,
    cliente: Cliente,
    saldoInicial: Double,
    //atributo específico de la clase
    val tasaInteres: Double
    // () : nombreClasePadre(atributos a heredar....)
) : CuentaBancaria(numeroCuenta, cliente, saldoInicial) {

    //heredar el método de la clase padre
    //sobreescribir un método en java = @override
    override fun mostrarTipoCuenta(){
        println("Cuenta de Ahorro")
        println("Tasa de Interés: $tasaInteres")
    }
}
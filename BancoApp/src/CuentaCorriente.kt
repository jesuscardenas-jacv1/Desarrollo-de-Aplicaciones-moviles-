class CuentaCorriente(
    numeroCuenta: Int,
    cliente: Cliente,
    saldoInicial: Double,
    // atributo espesifico de la clase
    val limiteTransferencia : Double,
    // heredar ():
): CuentaBancaria(numeroCuenta, cliente, saldoInicial){

    //heredar el método de la clase padre
    //sobreescribir un método en java = @override
    override fun mostrarTipoCuenta(){
        println("Cuenta Corriente")
        println("Limite de transferencia: $limiteTransferencia")
    }


}
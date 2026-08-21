class CuentaJoven (
    numeroCuenta : Int,
    cliente : Cliente,
    saldoinicial : Double,
    val descuento: Double
): CuentaBancaria (numeroCuenta, cliente, saldoinicial) {

    override fun mostrarTipoCuenta() {
        println("Cuenta joven")
        println("Descuento: $descuento %")
    }

}
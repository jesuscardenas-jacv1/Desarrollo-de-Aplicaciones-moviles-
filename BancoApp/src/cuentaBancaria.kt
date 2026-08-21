//Clase padre = open para que otras clases hijas puedan heredar
open class CuentaBancaria(
    val numeroCuenta: Int,
    //los datos del cliente = objeto Cliente
    val cliente: Cliente,
    saldoInicial: Double
) {
    //private = encapsulamiento =
    private var saldo: Double = saldoInicial

    //Permita consultar el saldo
    fun obtenerSaldo(): Double{
        return saldo
    }

    //depositar dinero
    fun depositar(monto: Double){
        if (monto <= 0){
            throw IllegalArgumentException("El monto debe ser mayor a 0")
        }
        //Si pasa por acá el monto es mayor a 0
        //saldo = saldo + monto
        saldo += monto
        println("Deposito realizado de : $monto Saldo total: $saldo")
    }

    //Retirar dinero
    fun retirar(monto: Double){
        //validamos que el saldo no sea menor a el monto de retiro
        if(monto > saldo){
            throw SaldoInsuficienteException("Saldo insuficiente")
        }
        //saldo es mayor o igual al monto de retiro
        saldo -= monto
        println("Retiro realizado por el monto de: $ $monto")
    }

    //Método que se pueda heredar open -> Polimorfismo
    open fun mostrarTipoCuenta(){
        println("Cuenta Bancaria")
    }

}
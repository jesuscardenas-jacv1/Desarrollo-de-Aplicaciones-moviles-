fun main(){

    println("BIENVENIDO A BANCOAPP")

    //CREAR UN CLIENTE
    val cliente = Cliente(
        "Jesus",
        "16.415.234-5"
    )
    //CREAR CUENTAS
    val cuentaAhorro = CuentaAhorro(
        100164454,
        cliente,
        300000.0,
        3.5
    )
    val cuentaCorriente = CuentaCorriente(
        200161616,
        cliente,
        300000.0,
        500000.0
    )
    val cuentaJoven = CuentaJoven(
        numeroCuenta = 300192837,
        cliente,
        saldoinicial = 150000.0,
        descuento = 0.15
    )
    //Lista para aplicar polimorfismo
    val cuentas : List<CuentaBancaria> = listOf(
        cuentaAhorro,
        cuentaCorriente,
        cuentaJoven
    )






    //recorremos la lista con FOR
    for(cuenta in cuentas ){
        println("------------")
        cuenta.mostrarTipoCuenta()
    }

    //Manejo de errores
    try{
        println("Ingresa el monto a retirar")
        val monto = readln().toDouble()
        cuentaAhorro.retirar(monto)
    }catch (error: NumberFormatException){
        println("Debes ingresar un número ")
    }catch (error: SaldoInsuficienteException){
        println("Error : ${error.message}")
        println("El saldo es insuficiente")
    }finally {
        println("Operación finalizada")
    }
    println("Programa finalizado sin errores de ejecución")
}

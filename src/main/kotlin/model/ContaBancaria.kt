package model

class ContaBancaria (var nomeTitular: String) {
    private var saldo: Double = 0.0

    //De
    fun depositarValor (valorDepositado: Double) {
        saldo += valorDepositado
    }

    fun sacarValor (valorSacado: Double) {
        if (saldo > valorSacado) {
            saldo -= valorSacado
        } else {
            println("Saldo Insuficiente")
        }
    }

    fun checarSaldo(){
        println("Seu valor é de ${saldo}")
    }

}
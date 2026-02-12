package model

fun main() {
    var usuario = ContaBancaria("Matheus")

    usuario.depositarValor(1000.0)
    usuario.sacarValor(10.0)
    usuario.nomeTitular

}
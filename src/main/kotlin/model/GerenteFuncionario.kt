package model

fun main() {
    val gerente = Gerente("Enti",2000.0)

    gerente.nome
    gerente.salario

    println("O funcionario ${gerente.nome} recebe ${gerente.verSalario()}")

}
package model

open class Funcionario(
    var nome: String = "",
    var salario: Double = 0.0
) {
    open fun verSalario (): Double {
        return salario
    }
}
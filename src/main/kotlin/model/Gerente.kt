package model

class Gerente(nome: String, salario: Double):
    Funcionario (nome, salario){

    override fun verSalario(): Double {
        return salario * 1.2

    }
}
package model

class Pessoa (nome: String, idade: Int, cidade: String) {
    var nome: String = ""
    var idade: Int = 0
    var cidade: String = ""

    init {
        println("$nome tem $idade e mora na cidade de $cidade")
    }
}
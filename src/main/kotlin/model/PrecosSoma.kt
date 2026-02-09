package model

fun main() {
    val listaDePrecos = listOf(35.90, 45, 80.99, 743.01)

    val resultadoDaSoma = listaDePrecos.sumOf {preco -> preco.toDouble() }

    println("O valor dos produtos é de $resultadoDaSoma O Gloria!!!")
}
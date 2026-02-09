package model

fun main() {
    val idades = arrayOf(12, 35, 87, 18, 45)

        val maioresIdades = idades.filter { idade -> idade >= 18 }
//        .map { maiorIdade -> maiorIdade }
//        .sum()

        val somaMaioresIdades = maioresIdades.sum()
        val quantidadeMaiores = maioresIdades.size

        val resultadoMedia = somaMaioresIdades / quantidadeMaiores

    println(resultadoMedia)

}
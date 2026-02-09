import model.CarroTunado

fun main () {
    val carroTunado = CarroTunado()

    carroTunado.modelo = "silvia"
    carroTunado.ano = 1233
    carroTunado.ranking = "s"

    carroTunado.acelerar()
}

package model

open class Carro (){

    var modelo: String = ""

        get() {
            return field.uppercase()
        }

    var ano: Int = 0

        set(value) {
           field = if (value > 0) value else 0
        }

    private var kilometragem: Double = 0.0

    open fun acelerar(){
        println("vrm - vrum")
    }

    fun rodar (km: Double){
        kilometragem += km
    }

    fun verificarKm(): Double{
        return kilometragem
    }
}
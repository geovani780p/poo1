fun main() {
    val lampara = Lampara()
    println(lampara.estado())
    lampara.encender()
    println(lampara.estado())
}

class Lampara {

    var encendida: Boolean = false

    fun encender() {
        encendida = true
    }

    fun apagar() {
        encendida = false
    }

    fun estado(): String {
        if (encendida == true) {
            return "Encendida"
        } else {
            return "Apagada"
        }
    }
}


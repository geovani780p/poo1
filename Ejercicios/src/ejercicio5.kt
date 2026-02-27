fun main() {
    val puerta = Puerta()

    puerta.abrir()
    println(puerta.estado())
}
class Puerta {

    var abierta: Boolean = false

    fun abrir() {
        abierta = true
    }

    fun cerrar() {
        abierta = false
    }

    fun estado(): String {
        if (abierta == true) {
            return "Abierta"
        } else {
            return "Cerrada"
        }
    }
}

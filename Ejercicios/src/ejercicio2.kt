class Semaforo {

    var color: String = "rojo"

    fun cambiarRojo() {
        color = "rojo"
    }

    fun cambiarAmarillo() {
        color = "amarillo"
    }

    fun cambiarVerde() {
        color = "verde"
    }

    fun mostrarColor(): String {
        return color
    }
}

fun main() {
    val semaforo = Semaforo()

    semaforo.cambiarAmarillo()
    println(semaforo.mostrarColor())
}
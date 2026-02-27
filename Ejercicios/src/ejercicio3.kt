fun main() {
    val rep = Reproductor()

    rep.reproducir("Imagine")
    println(rep.estado())

    rep.pausar()
    println(rep.estado())
}
class Reproductor {

    var cancion: String = ""
    var reproduciendo: Boolean = false

    fun reproducir(nombreCancion: String) {
        cancion = nombreCancion
        reproduciendo = true
    }

    fun pausar() {
        reproduciendo = false
    }

    fun estado(): String {
        if (reproduciendo == true) {
            return "Reproduciendo $cancion"
        } else {
            return "Pausado"
        }
    }
}


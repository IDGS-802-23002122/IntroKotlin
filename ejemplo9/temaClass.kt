/*
La estructura básica en kotlin de una clase es:

class NombreClase {
    // Propiedades (variables)
    // Métodos (funciones)
}
*/

class Persona {
    var nombre: String = ""
    var edad: Int = 0

    fun inicializar(nombre: String, edad: Int) {
        this.nombre = nombre
        this.edad = edad
    }

    fun imprimir() {
        println("Nombre: $nombre y tiene una edad de $edad")
    }

    fun esMayorEdad() {
        if (edad >= 18)
            println("Es mayor de edad $nombre")
        else
            println("No es menor de edad $nombre")
    }
}

fun main() {
    val persona1 = Persona
    persona1 = Persona()
    persona1.inicializar("Juan", 25)
    persona1.imprimir()
    persona1.esMayorEdad()
    val persona2 = Persona
    persona2 = Persona()
    persona2.inicializar("Ana", 15)
    persona2.imprimir()
    persona2.esMayorEdad()
}
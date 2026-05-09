/* Problema1: Un programa sl=olicita al usuario ingresar el diametro de una tuberia.
 No se permiten valores negativos o cero. El programa debe pedir el dato repetidamente 
 hasta que el usuario ingrese un valor valido. */

fun main(){
    var diametro: Double
    do {
        println("Ingresa el diametro de la tuberia (valor positivo):")
        diametro = readln().toDouble()
        if (diametro <= 0){
            println("Valor no valido. El diametro debe ser mayor que cero.")
        }
    } while (diametro <= 0)
    println("El diametro ingresado es: $diametro")
}
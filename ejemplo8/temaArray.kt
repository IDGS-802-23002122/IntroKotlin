/*
---Tipo--- --Arreglo--
int        intArray
Double     DoubleArray
Float      FloatArray
Boolean    BooleanArray
*/

fun main(){

    //numeros
    val numeros = intArrayOf(1, 2, 3, 4, 5)
    println(numeros[0]) 
    //cadenas
    val nombres = arrayOf("Juan", "Maria", "Pedro")
    println(nombres[1])

    //Recorrer arreglos
    val frutas = arrayOf("Manzana", "Banana", "Naranja")

    for(fruta in frutas){
        println(fruta)
    }

    //Arreglo vacio
    val numeros= Array(5){0} //Arreglo de 5 elementos inicializados en 0

    //matriz
    val matriz = arrayOf(
        intArrayOf(1, 2),
        intArrayOf(3, 4)

        println(matriz[1][0]) 
    )
}
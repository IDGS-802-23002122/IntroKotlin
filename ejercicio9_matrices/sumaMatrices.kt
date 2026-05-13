/*
---- Suma de dos matrices 3x3 en kotlin----
Crear un programa que permita al usuario ingresar por teclado los valores de
dos matrices de tamaño 3x3 y posteriormente realiza la suma de ambas matrices,
mostrando el resultado en pantalla.

----Explicacion del programa----
    - matriz1 para almacenar la primera matriz
    - matriz2 para almacenar la segunda matriz
    - resultado para almacenar la suma de las dos matrices
*/

fun main() {
    val matriz1 = Array(3) { IntArray(3) }
    val matriz2 = Array(3) { IntArray(3) }
    val resultado = Array(3) { IntArray(3) }

    println("Valores de la primera matriz:")
    for (i in 0..2) {
        for (j in 0..2) {
            print("Elemento [$i][$j]: ")
            matriz1[i][j] = readLine()!!.toInt()
        }
    }

    println("Valores de la segunda matriz:")
    for (i in 0..2) {
        for (j in 0..2) {
            print("Elemento [$i][$j]: ")
            matriz2[i][j] = readLine()!!.toInt()
        }
    }

    for (i in 0..2) {
        for (j in 0..2) {
            resultado[i][j] = matriz1[i][j] + matriz2[i][j]
        }
    }

    // Mostrar el resultado
    println("La suma de las dos matrices es:")
    for (i in 0..2) {
        for (j in 0..2) {
            print("${resultado[i][j]} ")
        }
        println()
    }
}
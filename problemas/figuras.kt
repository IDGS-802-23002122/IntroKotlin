/*
Crear un programa que permita calcular el área de 4 figuras, mostrara un menú para elegir la figura a calcular el área, tambien crear
una función para cada figura que realice el cálculo del área,
pedirá los valores necesarios y mostrara el resultado, a continuación, mostrara nuevamente el menú termina al elegir opción 5
*/

fun circulo ( radio: Double): Double {
    return Math.PI * radio * radio
}

fun rectangulo (base: Double, altura: Double): Double {
    return base * altura
}

fun triangulo (base: Double, altura: Double): Double {
    return (base * altura) / 2
}

fun cuadrado (lado: Double): Double {
    return lado * lado
}


fun main(){
    var opcion: Int
    do {
        println("Calculadora de áreas")
        println("1. Área de un círculo")
        println("2. Área de un rectángulo")
        println("3. Área de un triángulo")
        println("4. Área de un cuadrado")
        println("5. Salir")
        print("Elige una opción:")
        opcion = readln().toInt()

        when (opcion) {
            1 -> {
                print("Ingresa el radio del círculo:")
                val radio = readln().toDouble()
                val areaCirculo = circulo(radio)
                println("El área del círculo es: $areaCirculo")
            }
            2 -> {
                print("Ingresa la base del rectángulo:")
                val base = readln().toDouble()
                print("Ingresa la altura del rectángulo:")
                val altura = readln().toDouble()
                val areaRectangulo = rectangulo(base, altura)
                println("El área del rectángulo es: $areaRectangulo")
            }
            3 -> {
                print("Ingresa la base del triángulo:")
                val base = readln().toDouble()
                print("Ingresa la altura del triángulo:")
                val altura = readln().toDouble()
                val areaTriangulo = triangulo(base, altura)
                println("El área del triángulo es: $areaTriangulo")
            }
            4 -> {
                print("Ingresa el lado del cuadrado:")
                val lado = readln().toDouble()
                val areaCuadrado = cuadrado(lado)
                println("El área del cuadrado es: $areaCuadrado")
            }
            5 -> println("Saliendo...")
            else -> println("Opción no válida. Por favor, elige una opción entre 1 y 5.")
        }
        println() // Imprime una línea en blanco para separar las iteraciones
    } while (opcion != 5)
}
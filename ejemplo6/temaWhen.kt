fun main(parametro: Array<String>) {
    println("Ingresa una coordenada x del punto:")
    val x = readln().toInt()
    println("Ingresa una coordenada y del punto:")
    val y = readln().toInt()
    when {
        x > 0 && y > 0 -> println("El punto ($x, $y) esta en el primer cuadrante")
        x < 0 && y > 0 -> println("El punto ($x, $y) esta en el segundo cuadrante")
        x < 0 && y < 0 -> println("El punto ($x, $y) esta en el tercer cuadrante")
        x > 0 && y < 0 -> println("El punto ($x, $y) esta en el cuarto cuadrante")
        else -> println("El punto se encuentra en un eje")
    }

}

fun main(){ 

    val saludo="hola" // Inmutable
    var nombre: String = "kotlin"  // Mutable (Si puede cambiar su valor o no)
    println("$saludo $nombre")

    // Para suma de valores
    println("Ingresa primer numero")
    var num1 = readln().toInt()
    println("Ingresa segundo numero")
    var num2 = readln().toInt()
    var res = num1 + num2
    println("El resultado de la suma es: $res")
}
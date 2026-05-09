/* Problema3: Un controlador PLC bloquea el acceso tras 3 intentos fallidos de ingresar
una clave de seguridad.
*/

fun main(){
    val claveSeguridad = "1234"
    var intentos = 0
    var accesoBloqueado = false

    while (intentos < 3 && !accesoBloqueado){
        println("Ingresa la clave de seguridad:")
        val claveIngresada = readln()
        if (claveIngresada == claveSeguridad){
            println("Acceso concedido.")
            break
        } else {
            intentos++
            println("Clave incorrecta. Intento $intentos de 3.")
            if (intentos == 3){
                accesoBloqueado = true
                println("Acceso bloqueado tras 3 intentos fallidos.")
            }
        }
    }
}
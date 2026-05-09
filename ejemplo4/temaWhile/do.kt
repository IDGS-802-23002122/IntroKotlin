
fun main(){
    var x = 1

    while (x <= 10){
        println(x)
        x+=1
    }

    // do while

    var cant = 0
    var suma = 0
    do {
        println("Ingresa un valor (0 para finalizar)")
        var valor = readln().toInt()
        if (valor != 0){
            suma += valor
            cant++
        }
    } while (valor != 0)
    if(cant !=0){
        val promedio = suma /cant
        println("El promedio es: $promedio")
    
    }else
        println("No se ingresaron valores")
}

/*
Problema1: Un programa sl=olicita al usuario ingresar el diametro de una tuberia.
 No se permiten valores negativos o cero. El programa debe pedir el dato repetidamente 
 hasta que el usuario ingrese un valor valido.

Problema2: Una batería comienza con \(0\%\) de carga. 
Un cargador añade \(15\%\) cada minuto. Se debe detener el ciclo cuando la carga llegue o supere el \(100\%\).

Problema3: Un controlador PLC bloquea el acceso tras 3 intentos fallidos de ingresar
una clave de seguridad.
*/
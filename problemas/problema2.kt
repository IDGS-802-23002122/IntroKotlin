/* Problema2: Una batería comienza con \(0\%\) de carga. 
Un cargador añade \(15\%\) cada minuto. Se debe detener el ciclo cuando la carga llegue o supere el \(100\%\). */

fun main(){
    var carga = 0
    var minutos = 0

    while (carga < 100){
        carga += 15
        minutos++
        println("Minuto $minutos: Carga = $carga%")
    }
    println("La batería se ha cargado completamente en $minutos minutos.")
}
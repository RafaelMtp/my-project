// Tema 4: Control de flujo
// Conceptos: if, when, rangos, for, while, break y continue.
fun main() {
    println("=== EJERCICIO 1: Expresión if ===")
    val edad = 20
    val resultado = if (edad >= 18) "Mayor de edad" else "Menor de edad"
    println(resultado)

    println("\n=== EJERCICIO 2: Expresión when ===")
    val calificacion = 9
    val nivel = when (calificacion) {
        10 -> "Excelente"
        9, 8 -> "Muy bien"
        7, 6 -> "Suficiente"
        in 0..5 -> "No acreditado"
        else -> "Calificación no válida"
    }
    println("Resultado: $nivel")

    println("\n=== EJERCICIO 3: Rangos y ciclo for ===")
    for (numero in 1..5) print("$numero ")
    println()

    println("\n=== EJERCICIO 4: Ciclo while ===")
    var contador = 3
    while (contador > 0) {
        println("Cuenta regresiva: $contador")
        contador--
    }

    println("\n=== EJERCICIO 5: continue y break ===")
    for (numero in 1..10) {
        if (numero == 3) continue
        if (numero == 7) break
        print("$numero ")
    }
    println()
}
// CONCLUSIÓN: El control de flujo permite tomar decisiones y repetir instrucciones.
// if y when seleccionan acciones; for y while repiten bloques. Los rangos facilitan
// trabajar con secuencias y break/continue controlan las iteraciones.

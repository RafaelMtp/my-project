// Tema 5: Funciones
// Conceptos: parámetros, retorno, argumentos nombrados, valores predeterminados,
// funciones de expresión única y expresiones lambda.
fun saludar(nombre: String, mensaje: String = "Bienvenido"): String {
    return "$mensaje, $nombre"
}
fun sumar(a: Int, b: Int): Int = a + b
fun mostrarInformacion(materia: String) {
    println("Materia: $materia")
}
fun main() {
    println("=== EJERCICIO 1: Función con parámetros ===")
    println(saludar("Rafael"))

    println("\n=== EJERCICIO 2: Argumentos nombrados ===")
    println(saludar(nombre = "Rafael", mensaje = "Hola"))

    println("\n=== EJERCICIO 3: Función con retorno ===")
    println("La suma es: ${sumar(8, 7)}")

    println("\n=== EJERCICIO 4: Función sin retorno útil ===")
    mostrarInformacion("Introducción a Kotlin")

    println("\n=== EJERCICIO 5: Expresión lambda ===")
    val numeros = listOf(1, 2, 3, 4, 5)
    val cuadrados = numeros.map { numero -> numero * numero }
    println("Cuadrados: $cuadrados")
}
// CONCLUSIÓN: Las funciones dividen un programa en tareas reutilizables. Pueden
// recibir parámetros, devolver resultados o ejecutar acciones. Los argumentos
// nombrados/predeterminados mejoran la legibilidad y las lambdas expresan operaciones.

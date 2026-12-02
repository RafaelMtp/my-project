// Tema 3: Colecciones
// Conceptos: List, MutableList, Set, Map y operaciones comunes.
fun main() {
    println("=== EJERCICIO 1: Contar elementos de listas ===")
    val greenNumbers = listOf(1, 4, 23)
    val redNumbers = listOf(17, 2)
    val totalCount = greenNumbers.count() + redNumbers.count()
    println("Cantidad total de números: $totalCount")

    println("\n=== EJERCICIO 2: Comprobar un elemento en un Set ===")
    val supported = setOf("HTTP", "HTTPS", "FTP")
    val requested = "smtp"
    val isSupported = requested.uppercase() in supported
    println("Soporte para $requested: $isSupported")

    println("\n=== EJERCICIO 3: Diccionario de números ===")
    val number2word: Map<Int, String> = mapOf(1 to "one", 2 to "two", 3 to "three")
    val n = 2
    println("$n se escribe como '${number2word[n]}'")

    println("\n=== EJERCICIO 4: Lista modificable ===")
    val materias = mutableListOf("Programación", "Bases de datos")
    materias.add("Introducción a Kotlin")
    println("Materias: $materias")
    materias.remove("Bases de datos")
    println("Después de eliminar una materia: $materias")
}
// CONCLUSIÓN: Las colecciones almacenan y organizan varios elementos. Las listas
// conservan el orden y permiten repetidos; Set evita duplicados; Map relaciona
// claves con valores. También se practicaron colecciones de lectura y modificables.

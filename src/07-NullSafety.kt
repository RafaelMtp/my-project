// Tema 7: Null Safety
// Conceptos: tipos anulables (?), comprobación de null, llamada segura (?.)
// y operador Elvis (?:).
data class Employee(val name: String, var salary: Int)
fun employeeById(id: Int): Employee? = when (id) {
    1 -> Employee("Mary", 20)
    2 -> null
    3 -> Employee("John", 21)
    4 -> Employee("Ann", 23)
    else -> null
}
// Ejercicio del recorrido: salario del empleado o 0 si no existe.
fun salaryById(id: Int): Int = employeeById(id)?.salary ?: 0
fun describeString(text: String?): String {
    return if (text != null && text.isNotEmpty()) {
        "Texto de longitud ${text.length}"
    } else {
        "El texto está vacío o es null"
    }
}
fun main() {
    println("=== EJERCICIO 1: Tipo anulable ===")
    val nombre: String? = null
    println("Nombre recibido: $nombre")

    println("\n=== EJERCICIO 2: Comprobar null ===")
    println(describeString("Kotlin"))
    println(describeString(null))

    println("\n=== EJERCICIO 3: Llamada segura ===")
    val texto: String? = "Programación"
    println("Longitud: ${texto?.length}")
    val textoNulo: String? = null
    println("Longitud nula: ${textoNulo?.length}")

    println("\n=== EJERCICIO 4: Operador Elvis ===")
    println("Longitud o valor por defecto: ${textoNulo?.length ?: 0}")

    println("\n=== EJERCICIO 5: Salario por identificador ===")
    for (id in 1..5) println("Empleado $id: salario = ${salaryById(id)}")
}
// CONCLUSIÓN: Kotlin permite indicar qué variables pueden contener null con ?.
// ?. accede de forma segura y ?: proporciona un valor alternativo. Estas
// herramientas ayudan a prevenir errores cuando la información no está disponible.

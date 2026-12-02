// Tema 1: Variables
// Conceptos: val (solo lectura), var (modificable) y plantillas de texto.
fun main() {
    println("=== EJERCICIO 1: Declarar variables ===")
    val nombre: String = "Rafael"
    val materia = "Introducción a Kotlin"
    var semestre = 4
    println("Estudiante: $nombre")
    println("Materia: $materia")
    println("Semestre inicial: $semestre")

    println("\n=== EJERCICIO 2: Modificar una variable ===")
    semestre = 5
    println("Semestre actualizado: $semestre")

    println("\n=== EJERCICIO 3: Plantillas de texto ===")
    val calificacion = 9.5
    println("$nombre cursa $materia y obtuvo $calificacion")
    println("El próximo semestre será: ${semestre + 1}")
}
// CONCLUSIÓN: Las variables almacenan información. val evita reasignaciones y
// var permite modificar el valor. La inferencia de tipos y las plantillas de
// texto hacen que el código sea más claro y breve.

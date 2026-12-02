// Tema 2: Tipos básicos
// Conceptos: Int, Long, Double, Float, Boolean, Char, String y conversiones.
fun main() {
    println("=== EJERCICIO 1: Tipos de datos ===")
    val edad: Int = 20
    val poblacion: Long = 500000L
    val estatura: Double = 1.75
    val temperatura: Float = 25.5f
    val estaInscrito: Boolean = true
    val inicial: Char = 'R'
    val nombre: String = "Rafael"
    println("Nombre: $nombre ($inicial)")
    println("Edad: $edad")
    println("Población de ejemplo: $poblacion")
    println("Estatura: $estatura m")
    println("Temperatura: $temperatura °C")
    println("¿Está inscrito?: $estaInscrito")

    println("\n=== EJERCICIO 2: Operaciones numéricas ===")
    val precio = 125.50
    val cantidad = 3
    println("Total de la compra: ${precio * cantidad}")

    println("\n=== EJERCICIO 3: Conversión de tipos ===")
    val numeroTexto = "42"
    val numero = numeroTexto.toInt()
    val numeroDecimal = numero.toDouble()
    println("Texto convertido a entero: $numero")
    println("Entero convertido a decimal: $numeroDecimal")
}
// CONCLUSIÓN: Kotlin dispone de tipos para representar números, caracteres,
// textos y valores lógicos. Elegir el tipo adecuado ayuda a representar los
// datos correctamente. Las conversiones como toInt() y toDouble() son explícitas.

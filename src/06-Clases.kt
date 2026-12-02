// Tema 6: Clases
// Conceptos: clases, propiedades, instancias, funciones miembro y data classes.
class Contacto(val id: Int, var correo: String) {
    val categoria: String = "Personal"
    fun mostrar() {
        println("Contacto #$id: $correo ($categoria)")
    }
}
data class Empleado(val nombre: String, var salario: Int)
fun main() {
    println("=== EJERCICIO 1: Crear una clase e instancia ===")
    val contacto = Contacto(1, "rafael@example.com")
    contacto.mostrar()

    println("\n=== EJERCICIO 2: Modificar una propiedad ===")
    contacto.correo = "rafael.kotlin@example.com"
    contacto.mostrar()

    println("\n=== EJERCICIO 3: Data class ===")
    val empleado = Empleado("Mary", 20)
    println("Empleado inicial: $empleado")

    println("\n=== EJERCICIO 4: Actualizar y copiar un objeto ===")
    empleado.salario += 10
    println("Empleado con aumento: $empleado")
    val copia = empleado.copy(nombre = "María")
    println("Copia del empleado: $copia")
}
// CONCLUSIÓN: Las clases son plantillas para crear objetos que agrupan propiedades
// y comportamientos. Las instancias son objetos concretos. data class proporciona
// funciones útiles para mostrar, comparar y copiar objetos que almacenan información.

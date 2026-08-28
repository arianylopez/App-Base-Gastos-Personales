class EjemplosKotlin {
    val nombre = "ana"
    var edad = 27

    var telefono: String? = "77205461"
    // FUNCIONES
    // Version Larga
    fun sumar(a: Int, b: Int): Int {
        return a + b
    }
    // Version corta
    fun sumar2(a:Int, b: Int) = a + b

    // CONDICIONALES
    fun comparacion() {
        if(edad >= 18) {
            println("Mayor de edad")
        } else {
            println("Menor de edad")
        }
    }

    fun casos() {
        var prioridad = 5
        when(prioridad){
            1 -> println("Prioridad mas alta")
            2 -> println("Prioridad alta")
            5 -> println("Prioridad baja")
            else -> println("Utilice una prioridad valida")
            // 0 -> return
        }
    }

    class Usuario(
        val nombre: String,
        val apellido: String
    )

    val nuevoUsuario = Usuario(
        "Ariany",
        "Lopez"
    )

    data class Tarea ( // Tienen representacion, como si ya estuviera instanciado
        val titulo: String,
        val descripcion: String,
        val completado: Boolean
    )

    val nuevaTarea = Tarea(
        "La dama y el vagabundo",
        "Un libro infantil",
        true
    )

    // LISTAS
    val numerosImpares = listOf(1,3,5,7,9)
    var listaTareas = listOf<Tarea>(nuevaTarea)

    fun recorrerLista() {
        listaTareas.forEach { tarea -> println(tarea) }
    }

    fun filtarListado() {
        val listaNumerosMayoresACinco = numerosImpares.filter { numero -> numero >= 5 }
    }

    data class Productos (
        val nombre: String,
        val descripcion: String,
        val Precio: Int
    )

    val listaProductos = listOf(
        Productos("iPhone 15", "Dispositivo Apple", 15),
        Productos("Lenovo ideapad i5", "Computadora tactil", 100),
        Productos("Audifonos Airpods", "Audifonos marca Apple", 20)
    )

    fun mostrarProductos (){
        listaProductos.forEach { producto -> println(producto) }
    }



    // Crear una lista de productos que tenga: Nombre, Descripcion, Precio
    // Mostrar la lista en pantall, utilizando el foreach, y los componentes: Row, Column, Text
    // Se debe crear una clase llamada Productos

}

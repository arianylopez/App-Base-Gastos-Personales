class KotlinBases {
    var nombre: String = "Ariany Lopez"

    val edad: Int = 27
    val promedio: Double = 35.8
    val bandera: Boolean = false

    var telefono: String = "77205461"

    fun cambiarTelefono() {
        telefono = "123"
        print(telefono)
    }

    fun cambiarNombre() {
        nombre = ""
    }

    fun calcularTotal(
            precio: Double,
            cantidad: Int
    ): Double {
        return precio * cantidad
    }
}

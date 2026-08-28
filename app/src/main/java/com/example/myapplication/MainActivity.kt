package com.example.myapplication

import KotlinBases
import EjemplosKotlin
import EjemplosKotlin.Productos
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Button

enum class TipoMovimiento {
    INGRESO,
    EGRESO
}

data class Movimiento(
    val descripcion: String,
    val monto: Double,
    val categoria: String,
    val tipo: TipoMovimiento
)

// FUNCIONES
fun calcularIngresos(movimientos: List<Movimiento>): Double {
    return movimientos.filter{
        it.tipo == TipoMovimiento.INGRESO
    }.sumOf { it.monto }
}

fun calcularEgresos(movimientos: List<Movimiento>): Double {
    return movimientos.filter{
        it.tipo == TipoMovimiento.EGRESO
    }.sumOf { it.monto }
}

fun calcularSaldo(movimientos: List<Movimiento>): Double {
    return calcularIngresos(movimientos) - calcularEgresos(movimientos)
}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        mostrarListado()
        setContent {
            // mostrarMovimientos()
            MaterialTheme() {
                AplicacionGastos()
                /* Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                    // MostrarDatos(
                        // modifier = Modifier.padding(innerPadding)
                    // )
                    // PantallaInicio(
                        //modifier = Modifier.padding(innerPadding)
                    // )
                    // MostrarListaProductos(
                       // modifier = Modifier.padding(innerPadding)
                    //)
                }*/
            }
        }
    }
}

@Composable
fun AplicacionGastos() {
    // ESTADOS DEL FORMULARIO
    var descripcion by remember { mutableStateOf("") }
    var monto by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf(TipoMovimiento.EGRESO) } // Usamos by remember para variables casadas con un input

    var mensaje by remember { mutableStateOf("")}
    // LISTA DE MOVIMIENTOS DINAMICA
    val movimientos = remember { mutableStateListOf<Movimiento>() } // Cuando vamos a agarrar y cambiar un valor de un listado, una variable

    // CALCULOS
    val totalIngresos = calcularIngresos(movimientos)
    val totalEgresos = calcularEgresos(movimientos)
    val totalSaldo = calcularSaldo(movimientos)

    // DISEÑO DE LA INTERFAZ
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)
    ) {
        Text(
            text = "Control de Gastos",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )

        // AQUI VA EL FORMULARIO
        OutlinedTextField(
            value = descripcion,
            onValueChange = {
                descripcion = it
            },
            label = {
                Text(text = "Descripcion")
            },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        OutlinedTextField(
            value = monto,
            onValueChange = { valor ->
                if(valor.all { it.isDigit() })
                monto = valor
            },
            label = {
                Text(text = "Monto")
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        OutlinedTextField(
            value = categoria,
            onValueChange = {
                categoria = it
            },
            label = {
                Text(text = "Categoria")
            },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        Text(
            text = "Tipo de movimiento:"
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    tipo = TipoMovimiento.INGRESO
                }
            ) {
                Text(
                    text = "Ingreso"
                )
            }
            Button(
                onClick = {
                    tipo = TipoMovimiento.EGRESO
                }
            ) {
                Text(
                    text = "Egreso"
                )
            }
        }
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        Text(
            text = "Se ha seleccionado: $tipo"
        )
        // BOTON DE REGISTRO
        Button(
            onClick = {
                val montoNum = monto.replace(",", ".").toDoubleOrNull()

                if (
                    descripcion.isBlank() ||
                    categoria.isBlank() ||
                    montoNum == null ||
                    montoNum < 0
                ) {
                    mensaje = "Completa los campos"
                } else {
                    val nuevoMovimiento = Movimiento(
                        descripcion = descripcion,
                        monto = montoNum,
                        categoria = categoria,
                        tipo = tipo
                    )

                    movimientos.add(nuevoMovimiento)
                    mensaje = "Movimiento creado correctamente"

                    // BORRAR LOS DATOS DEL FORMULARIO
                    descripcion = ""
                    monto = ""
                    categoria = ""
                    tipo = TipoMovimiento.EGRESO
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Registrar"
            )
        }

        // GENERAR EL MENSAJE DE TEXTO
        if(mensaje.isNotBlank()) {
            Text(
                text = mensaje
            )
        }

        // MOSTRAR RESUMEN
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        Text(
            text = "RESUMEN",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        Column() {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Ingresos: ${"%.2f".format(totalIngresos)} Bs"
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Egresos: ${"%.2f".format(totalEgresos)} Bs"
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Saldo: ${"%.2f".format(totalSaldo)} Bs"
                )
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            // VISTA DE MOVIMIENTOS
            Text(
                text = "MOVIMIENTOS"
            )
            Spacer(
                modifier = Modifier.height(16.dp)
            )
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                // ESTRUCTURA DEL ENCABEZADO
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Descripcion",
                        modifier = Modifier.weight(2f)
                    )
                    Text(
                        text = "Categoria",
                        modifier = Modifier.weight(2f)
                    )
                    Text(
                        text = "Monto",
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "Tipo",
                        modifier = Modifier.weight(1f)
                    )
                }

                movimientos.forEach { mov ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = mov.descripcion,
                            modifier = Modifier.weight(2f)
                        )
                        Text(
                            text = mov.categoria,
                            modifier = Modifier.weight(2f)
                        )
                        Text(
                            text = "Bs ${"%.2f".format(mov.monto)}",
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = mov.tipo.name,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

/*
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
        // MostrarDatos()
    }
}

/*
@Composable
fun MostrarDatos(modifier: Modifier = Modifier) {
    val bases = KotlinBases()
    val totalCalculado = bases.calcularTotal(precio = 15.5, cantidad = 3)
    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Informacion Usuario: ", modifier = Modifier.padding(bottom = 8.dp))
        Text(text = "Nombre: ${bases.nombre}")
        Text(text = "Edad: ${bases.edad} años")
        Text(text = "Promedio: ${bases.promedio}")
        Text(text = "Telefono Inicial: ${bases.telefono}")

        bases.cambiarTelefono()
        Text(text = "Nuevo Telefono: ${bases.telefono}", modifier = Modifier.padding(top = 8.dp))
        Text(text = "Total de Compra: $$totalCalculado", modifier = Modifier.padding(top = 16.dp))
    }
}

@Composable
fun PantallaInicio(modifier: Modifier = Modifier) {
    Column() {
        Text(
            text = "Bienvenido a mi primera aplicacion movil",
            modifier = modifier
        )
        Text(
            text = "Esta es parte de la materia de aplicaciones moviles",
            modifier = modifier
        )
        Text(
            text = "El creador es un crack",
            modifier = modifier
        )
    }
}

data class Producto (
    val nombre: String,
    val descripcion: String,
    val precio: Int
)

val producto1 = Producto("Monitor", "Pantalla Curva de 32'", 500)
val producto2 = Producto("Telefono", "Telefono Celular iPhone 15", 1500)
val listaProductos = listOf<Producto>(producto1, producto2)
@Composable
fun MostrarListaProductos(modifier: Modifier) {
    listaProductos.forEach{ producto -> Column(modifier = modifier){
        Row() {
            Text(text = producto.nombre)
            Text(text = producto.descripcion)
            Text(text = producto.precio.toString())
        }
    }
    }

    // Crear una lista de productos que tenga: Nombre, Descripcion, Precio
    // Mostrar la lista en pantall, utilizando el foreach, y los componentes: Row, Column, Text
    // Se debe crear una clase llamada Productos

}
*/
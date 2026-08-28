package com.example.myapplication

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// App Gastos Personales
// - Se debe crear la clase Movimientos
// - Se debe crear el enum class para los tipos de Movimientos
// - Se debe crear al menos 5 movimientos
// - Mostrar ingresos, egresos y montos (incluyendo una descripcion)
// Archivo llamar desde el mainActivity
// - DEBEN CONECTAR CON LO AVANZADO EN LA CLASE ANTERIOR
// - MOSTRANDO EN PANTALLA ESA INFORMACION

enum class Tipos {
    INGRESO,
    EGRESO,
    CREDITO,
    RETIRO_ATM
}

data class Movimientos(
    val nombre: String,
    val tipo: Tipos,
    val monto: Double,
    val descripcion: String
)

fun modificarTipos(tipo: Tipos): String {
    return when (tipo) {
        Tipos.INGRESO -> "Ingreso"
        Tipos.EGRESO -> "Egreso"
        Tipos.CREDITO -> "Credito"
        Tipos.RETIRO_ATM -> "Retiro ATM"
    }
}

val listaMovimientos = listOf(
    Movimientos(
        "Yohani Melgar",
        Tipos.INGRESO,
        200.00,
        "Pago Mensual"
    ),
    Movimientos(
        "Ariany Lopez",
        Tipos.RETIRO_ATM,
        100.00,
        "Retiro Cajero Automatico"
    ),
    Movimientos(
        "Banco Union",
        Tipos.CREDITO,
        500.00,
        "Pago Credito de Casa"
    ),
    Movimientos(
        "Leandro Miranda",
        Tipos.INGRESO,
        150.00,
        "Pago por trabajo"
    ),
    Movimientos(
        "Maria Mendez",
        Tipos.EGRESO,
        12.00,
        "Pago de Galleta"
    ),
    Movimientos(
        "Supermercado Hipermaxi",
        Tipos.EGRESO,
        85.50,
        "Compra de alimentos"
    ),
    Movimientos(
        "Empresa Tigo",
        Tipos.EGRESO,
        120.00,
        "Pago de internet"
    ),
    Movimientos(
        "Carlos Perez",
        Tipos.INGRESO,
        300.00,
        "Transferencia recibida"
    ),
    Movimientos(
        "Farmacia",
        Tipos.EGRESO,
        45.00,
        "Compra de medicamentos"
    ),
    Movimientos(
        "Banco Union",
        Tipos.INGRESO,
        250.00,
        "Deposito bancario"
    )
)

// Función total de ingresos
fun obtenerTotalIngresos(): Double {

    var total = 0.0

    listaMovimientos.forEach { movimiento ->
        if (movimiento.tipo == Tipos.INGRESO) {
            total += movimiento.monto
        }
    }

    return total
}

// Función total de egresos
fun obtenerTotalEgresos(): Double {

    var total = 0.0

    listaMovimientos.forEach { movimiento ->
        if (movimiento.tipo == Tipos.EGRESO) {
            total += movimiento.monto
        }
    }

    return total
}

// Función para calcular el saldo total
fun calcularSaldoTotal(): Double {

    return obtenerTotalIngresos() - obtenerTotalEgresos()
}

// Función donde se utiliza FILTER
fun obtenerEgresos(): List<Movimientos> {
    return listaMovimientos.filter {
        it.tipo == Tipos.EGRESO
    }
}

// Función donde se utiliza MAP
fun obtenerDescripciones(): List<String> {
    return listaMovimientos.map {
        it.descripcion
    }
}

// Mostrar movimientos en pantalla
@Composable
fun mostrarMovimientos() {

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text("APP GASTOS PERSONALES")

        Text(
            "Total ingresos: ${obtenerTotalIngresos()}",
            modifier = Modifier.padding(top = 16.dp)
        )

        Text(
            "Total egresos: ${obtenerTotalEgresos()}"
        )

        Text(
            "Saldo total: ${calcularSaldoTotal()}"
        )

        Text(
            "MOVIMIENTOS",
            modifier = Modifier.padding(top = 16.dp)
        )

        listaMovimientos.forEach { movimiento ->

            Row(
                modifier = Modifier.padding(top = 8.dp)
            ) {

                Text(movimiento.nombre)

                Text(
                    "    ${modificarTipos(movimiento.tipo)}"
                )

                Text(
                    "    ${movimiento.monto}"
                )

                Text(
                    "    ${movimiento.descripcion}"
                )
            }
        }

        Text(
            "EGRESOS OBTENIDOS CON FILTER",
            modifier = Modifier.padding(top = 20.dp)
        )

        obtenerEgresos().forEach { movimiento ->

            Text(
                "${movimiento.nombre} - ${movimiento.monto} - ${movimiento.descripcion}",
                modifier = Modifier.padding(top = 5.dp)
            )
        }

        Text(
            "DESCRIPCIONES OBTENIDAS CON MAP",
            modifier = Modifier.padding(top = 20.dp)
        )

        obtenerDescripciones().forEach { descripcion ->

            Text(
                descripcion,
                modifier = Modifier.padding(top = 5.dp)
            )
        }
    }
}

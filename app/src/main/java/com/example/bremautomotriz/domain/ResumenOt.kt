package com.example.bremautomotriz.domain

import com.example.bremautomotriz.model.Linea
import com.example.bremautomotriz.model.Orden

object ResumenOt {

    fun texto(orden: Orden, lineas: List<Linea>, iva: Int, total: Int): String {
        val detalle = if (lineas.isEmpty()) {
            "Sin trabajos ni repuestos registrados."
        } else {
            lineas.joinToString("\n") {
                "- ${it.descripcion}: ${Textos.pesos(it.cobrado)}"
            }
        }

        return buildString {
            appendLine("BREM Automotriz")
            appendLine("Orden de trabajo N° ${orden.id}")
            appendLine("Estado: ${Textos.estado(orden.estado)}")
            appendLine("Patente: ${orden.patente}")
            appendLine("Cliente: ${orden.nombreCliente}")
            appendLine("Ingreso: ${Textos.fecha(orden.fechaIngreso)}")
            appendLine("Kilometraje: ${orden.kilometraje} km")
            appendLine("Motivo: ${orden.observacionIngreso}")
            appendLine()
            appendLine("Detalle:")
            appendLine(detalle)
            appendLine("Total: ${Textos.pesos(total)}")
            append("El IVA de esta boleta es ${Textos.pesos(iva)}")
        }
    }
}

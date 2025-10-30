package com.example.cafe.Presentador

import com.example.cafe.Contratos.ContratoCafe
import com.example.cafe.Modelo.RepositorioCafe
import java.text.NumberFormat
import java.util.Locale

class DetallePresentador(
    private val vista: ContratoCafe.VistaDetalle,
    private val repositorio: RepositorioCafe = RepositorioCafe()
) : ContratoCafe.PresentadorDetalle {

    private var cafe = null as? com.example.cafe.Modelo.Cafe
    private val formato = NumberFormat.getCurrencyInstance(Locale("es", "MX"))

    override fun cargarCafe(id: Int) {
        cafe = repositorio.obtenerCafePorId(id)
        cafe?.let { vista.mostrarDetalle(it) }
    }

    override fun alCambiarCantidad(textoCantidad: String) {
        val cantidad = textoCantidad.toIntOrNull()
        val actual = cafe ?: return

        if (cantidad == null || cantidad <= 0) {
            vista.mostrarError("Cantidad no válida.")
            vista.mostrarTotal(formato.format(0.0))
            return
        }

        if (cantidad > actual.stock) {
            vista.mostrarError("Stock insuficiente. Máximo: ${actual.stock}")
            vista.mostrarTotal(formato.format(0.0))
        } else {
            vista.ocultarError()
            val total = cantidad * actual.precio
            vista.mostrarTotal(formato.format(total))
        }
    }
}

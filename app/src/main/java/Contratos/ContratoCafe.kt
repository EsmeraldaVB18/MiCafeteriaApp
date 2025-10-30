package com.example.cafe.Contratos

import com.example.cafe.Modelo.Cafe

interface ContratoCafe {

    interface VistaPrincipal {
        fun mostrarVariedades(nombres: List<String>)
        fun irADetalle(idCafe: Int)
    }

    interface VistaDetalle {
        fun mostrarDetalle(cafe: Cafe)
        fun mostrarTotal(texto: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }

    interface PresentadorPrincipal {
        fun cargarVariedades()
        fun alSeleccionarCafe(indice: Int)
        fun alPresionarVerDetalles()
    }

    interface PresentadorDetalle {
        fun cargarCafe(id: Int)
        fun alCambiarCantidad(textoCantidad: String)
    }

    interface Modelo {
        fun obtenerVariedades(): List<Cafe>
        fun obtenerCafePorId(id: Int): Cafe?
    }
}


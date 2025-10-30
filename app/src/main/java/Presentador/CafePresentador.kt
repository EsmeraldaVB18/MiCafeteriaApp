package com.example.cafe.Presentador

import com.example.cafe.Contratos.ContratoCafe
import com.example.cafe.Modelo.Cafe
import com.example.cafe.Modelo.RepositorioCafe

class CafePresentador(
    private val vista: ContratoCafe.VistaPrincipal,
    private val repositorio: RepositorioCafe = RepositorioCafe()
) : ContratoCafe.PresentadorPrincipal {

    private var listaCafes: List<Cafe> = emptyList()
    private var idSeleccionado: Int? = null

    override fun cargarVariedades() {
        listaCafes = repositorio.obtenerVariedades()
        val nombres = listaCafes.map { it.nombre }
        vista.mostrarVariedades(nombres)
        if (listaCafes.isNotEmpty()) idSeleccionado = listaCafes.first().id
    }

    override fun alSeleccionarCafe(indice: Int) {
        if (indice in listaCafes.indices) idSeleccionado = listaCafes[indice].id
    }

    override fun alPresionarVerDetalles() {
        idSeleccionado?.let { vista.irADetalle(it) }
    }
}

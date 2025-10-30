package com.example.cafe.View

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.cafe.Contratos.ContratoCafe
import com.example.cafe.Presentador.CafePresentador
import com.example.cafe.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), ContratoCafe.VistaPrincipal {

    private lateinit var binding: ActivityMainBinding
    private lateinit var presentador: CafePresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        presentador = CafePresentador(this)

        // Listener del Spinner
        binding.spCafes.onItemSelectedListener =
            object : android.widget.AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: android.widget.AdapterView<*>,
                    view: android.view.View?,
                    position: Int,
                    id: Long
                ) {
                    presentador.alSeleccionarCafe(position)
                }

                override fun onNothingSelected(parent: android.widget.AdapterView<*>) {}
            }

        // Botón Ver Detalles
        binding.btnVerDetalles.setOnClickListener {
            presentador.alPresionarVerDetalles()
        }

        // Cargar los cafés
        presentador.cargarVariedades()
    }

    override fun mostrarVariedades(nombres: List<String>) {
        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombres)
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spCafes.adapter = adaptador
    }

    override fun irADetalle(idCafe: Int) {
        val intent = Intent(this, DetalleActivity::class.java)
        intent.putExtra("ID_CAFE", idCafe)
        startActivity(intent)
    }
}

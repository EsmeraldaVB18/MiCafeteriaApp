package com.example.cafe.View

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import com.example.cafe.Contratos.ContratoCafe
import com.example.cafe.Modelo.Cafe
import com.example.cafe.Presentador.DetallePresentador
import com.example.cafe.databinding.ActivityDetalleBinding

class DetalleActivity : AppCompatActivity(), ContratoCafe.VistaDetalle {

    private lateinit var binding: ActivityDetalleBinding
    private lateinit var presentador: DetallePresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnRegresar.setOnClickListener {
            finish()
        }
        presentador = DetallePresentador(this)

        val id = intent.getIntExtra("ID_CAFE", -1)
        presentador.cargarCafe(id)

        binding.etCantidad.addTextChangedListener {
            presentador.alCambiarCantidad(it?.toString().orEmpty())
        }
    }

    override fun mostrarDetalle(cafe: Cafe) {
        binding.tvNombre.text = cafe.nombre
        binding.tvDescripcion.text = cafe.descripcion
        binding.tvPrecio.text = "Precio: $${cafe.precio}"
        binding.tvStock.text = "Stock disponible: ${cafe.stock}"
    }

    override fun mostrarTotal(texto: String) {
        binding.tvTotal.text = "Total: $texto"
    }

    override fun mostrarError(mensaje: String) {
        binding.tvError.text = mensaje
        binding.tvError.visibility = android.view.View.VISIBLE
    }

    override fun ocultarError() {
        binding.tvError.visibility = android.view.View.GONE
    }
}

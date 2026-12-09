package com.uteq.software.apprevistascientifica

import android.os.Bundle
import android.widget.ImageView
import com.bumptech.glide.Glide
import com.uteq.software.apprevistascientifica.models.CatalogoInstitucional
import com.uteq.software.apprevistascientifica.models.Revista
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.uteq.software.apprevistascientifica.adapters.RevistaAdapter
import com.uteq.software.apprevistascientifica.api.Api

class MainActivity : AppCompatActivity() {
    private val datos = CatalogoInstitucional.revistas().toMutableList()
    private val adaptador = RevistaAdapter(datos)

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContentView(R.layout.activity_main)
        Glide.with(this).load(CatalogoInstitucional.CAMPUS)
            .placeholder(R.drawable.bg_campus_placeholder)
            .error(R.drawable.bg_campus_placeholder)
            .centerCrop().into(findViewById<ImageView>(R.id.campus_image))

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
            val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(i.left, i.top, i.right, i.bottom)
            w
        }

        val recyclerView = findViewById<RecyclerView>(R.id.lista)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adaptador

        findViewById<TextView>(R.id.estado).setOnClickListener { cargar() }
        cargar()
    }

    private fun cargar() {
        val estado = findViewById<TextView>(R.id.estado)
        estado.text = "Actualizando catálogo…"

        Api.cancelar(this, this)

        Api.get(this, this, "journals.php",
            { arr ->
                val recibidas = (0 until arr.length()).mapNotNull { i ->
                    arr.optJSONObject(i)?.let { Revista.desde(it) }
                }.filter { it.id.isNotBlank() && it.nombre.isNotBlank() }
                if (recibidas.isNotEmpty()) {
                    datos.clear()
                    datos.addAll(recibidas)
                    adaptador.notifyDataSetChanged()
                    estado.text = "${datos.size} revistas disponibles · Toca para actualizar"
                } else {
                    estado.text = "Catálogo local · Toca para actualizar"
                }
            },
            { estado.text = "Catálogo local · $it · Toca para reintentar" })
    }

    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}

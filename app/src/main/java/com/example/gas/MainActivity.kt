package com.example.gas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvRegular: TextView
    private lateinit var tvSuper: TextView
    private lateinit var tvDiesel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvRegular = findViewById(R.id.tvRegular)
        tvSuper   = findViewById(R.id.tvSuper)
        tvDiesel  = findViewById(R.id.tvDiesel)

        findViewById<Button>(R.id.btnAgregar).setOnClickListener {
            startActivity(Intent(this, AgregarPrecioActivity::class.java))
        }

        findViewById<Button>(R.id.btnHistorial).setOnClickListener {
            startActivity(Intent(this, HistorialActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        actualizarPrecios()
    }

    private fun actualizarPrecios() {
        val regular = ArchivoHelper.ultimoPrecio(this, "Regular")
        val super_  = ArchivoHelper.ultimoPrecio(this, "Super")
        val diesel  = ArchivoHelper.ultimoPrecio(this, "Diesel")

        tvRegular.text = if (regular != null) "Q%.2f".format(regular.precio) else "Sin datos"
        tvSuper.text   = if (super_  != null) "Q%.2f".format(super_.precio)  else "Sin datos"
        tvDiesel.text  = if (diesel  != null) "Q%.2f".format(diesel.precio)  else "Sin datos"
    }
}
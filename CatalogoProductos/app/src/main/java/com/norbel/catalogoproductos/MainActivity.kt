package com.norbel.catalogoproductos

import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ProductoAdapter
    private lateinit var prefs: SharedPreferences
    private val listaProductos = mutableListOf<Producto>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerProductos)
        recyclerView.layoutManager = LinearLayoutManager(this)

        prefs = getSharedPreferences("productos_prefs", MODE_PRIVATE)

        guardarProductosSiNoExisten()
        cargarProductosDesdeSharedPreferences()

        adapter = ProductoAdapter(listaProductos)
        recyclerView.adapter = adapter
    }

    private fun guardarProductosSiNoExisten() {
        val yaGuardado = prefs.getBoolean("datos_guardados", false)

        if (!yaGuardado) {
            val editor = prefs.edit()

            editor.putInt("total_productos", 4)

            editor.putString("producto_0_nombre", "Arroz")
            editor.putInt("producto_0_cantidad", 10)
            editor.putFloat("producto_0_precio", 4.50f)

            editor.putString("producto_1_nombre", "Azúcar")
            editor.putInt("producto_1_cantidad", 8)
            editor.putFloat("producto_1_precio", 3.20f)

            editor.putString("producto_2_nombre", "Leche")
            editor.putInt("producto_2_cantidad", 15)
            editor.putFloat("producto_2_precio", 5.80f)

            editor.putString("producto_3_nombre", "Aceite")
            editor.putInt("producto_3_cantidad", 6)
            editor.putFloat("producto_3_precio", 9.90f)

            editor.putBoolean("datos_guardados", true)
            editor.apply()
        }
    }

    private fun cargarProductosDesdeSharedPreferences() {
        listaProductos.clear()

        val total = prefs.getInt("total_productos", 0)

        for (i in 0 until total) {
            val nombre = prefs.getString("producto_${i}_nombre", "") ?: ""
            val cantidad = prefs.getInt("producto_${i}_cantidad", 0)
            val precio = prefs.getFloat("producto_${i}_precio", 0f).toDouble()

            listaProductos.add(
                Producto(nombre, cantidad, precio)
            )
        }
    }
}
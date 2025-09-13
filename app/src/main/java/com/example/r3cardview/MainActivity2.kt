package com.example.r3cardview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewAuto)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val listaAuto = listOf(
            Car("Crown Victoria", "Sedán clásico de Ford", R.drawable.auto),
            Car("Mustang GT", "Deportivo 90's", R.drawable.mustang),
            Car("Dodge Cirrus", "Comodo y Veloz", R.drawable.oip_6)
        )

        recyclerView.adapter = AutoAdaptador(listaAuto)
    }
}
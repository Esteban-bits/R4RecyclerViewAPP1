package com.example.r3cardview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AutoAdaptador(private val listaAuto: List<Car>) :
    RecyclerView.Adapter<AutoAdaptador.AutoViewHolder>() {

    class AutoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val autoImagen: ImageView = itemView.findViewById(R.id.carImage)
        val autoTitulo: TextView = itemView.findViewById(R.id.carTitle)
        val autoDescripcion: TextView = itemView.findViewById(R.id.carDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AutoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_car, parent, false)
        return AutoViewHolder(view)
    }

    override fun onBindViewHolder(holder: AutoViewHolder, position: Int) {
        val car = listaAuto[position]
        holder.autoTitulo.text = car.titulo
        holder.autoDescripcion.text = car.descripcion
        holder.autoImagen.setImageResource(car.imagen)
    }

    override fun getItemCount() = listaAuto.size
}
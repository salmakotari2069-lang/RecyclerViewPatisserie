package com.example.recyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PatisserieAdapter(
    private val patisseries: List<Patisserie>,
    private val onClic: (Patisserie) -> Unit
) : RecyclerView.Adapter<PatisserieAdapter.PatisserieViewHolder>() {

    class PatisserieViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {
        val imgPatisserie: ImageView = itemView.findViewById(R.id.imgPatisserie)
        val txtNom: TextView = itemView.findViewById(R.id.txtNom)
        val txtDescription: TextView = itemView.findViewById(R.id.txtDescription)
        val txtPrix: TextView = itemView.findViewById(R.id.txtPrix)
    }

    override fun getItemCount(): Int = patisseries.size

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): PatisserieViewHolder {
        val vue = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_patisserie, parent, false)
        return PatisserieViewHolder(vue)
    }

    override fun onBindViewHolder(
        holder: PatisserieViewHolder, position: Int
    ) {
        val patisserie = patisseries[position]
        holder.txtNom.text = patisserie.nom
        holder.txtDescription.text = patisserie.description
        holder.txtPrix.text = "${patisserie.prix} DH"
        holder.imgPatisserie.setImageResource(patisserie.image)
        holder.itemView.setOnClickListener { onClic(patisserie) }
    }
}
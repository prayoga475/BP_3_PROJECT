package com.pab.edufauna.Adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.pab.edufauna.Model.Habitat
import com.pab.edufauna.R
import com.pab.edufauna.UI.SatwaActivity

class HabitatAdapter(private val list: List<Habitat>) :
    RecyclerView.Adapter<HabitatAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgHabitat: ImageView = view.findViewById(R.id.imgHabitat)
        val tvHabitat: TextView = view.findViewById(R.id.tvHabitat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_habitat, parent, false)
        return ViewHolder(view)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val habitat = list[position]
        holder.tvHabitat.text = habitat.namaHabitat
        holder.imgHabitat.setImageResource(habitat.gambar)

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, SatwaActivity::class.java)
            intent.putExtra("HABITAT", habitat.namaHabitat)
            context.startActivity(intent)
        }
    }


    override fun getItemCount(): Int = list.size

}
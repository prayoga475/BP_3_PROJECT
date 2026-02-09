package com.pab.edufauna.Adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.pab.edufauna.Model.Satwa
import com.pab.edufauna.R
import com.pab.edufauna.UI.DetailActivity

class SatwaAdapter(private val list: List<Satwa>) :
    RecyclerView.Adapter<SatwaAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgSatwa)
        val tv: TextView = view.findViewById(R.id.tvSatwa)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_satwa, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val satwa = list[position]
        holder.tv.text = satwa.nama
        holder.img.setImageResource(satwa.gambar)

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra("NAMA_SATWA", satwa.nama)
            intent.putExtra("DESKRIPSI_SATWA", satwa.deskripsi) // Ambil dari model Satwa
            intent.putExtra("GAMBAR_SATWA", satwa.gambar)
            context.startActivity(intent)
        }
    }


    override fun getItemCount(): Int = list.size
}
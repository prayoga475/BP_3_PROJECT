package com.pab.edufauna.UI

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.pab.edufauna.R

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val nama = intent.getStringExtra("NAMA_SATWA")
        val deskripsi = intent.getStringExtra("DESKRIPSI_SATWA")
        val gambar = intent.getIntExtra("GAMBAR_SATWA", 0)

        val imgDetail: ImageView = findViewById(R.id.imgDetailSatwa)
        val tvNama: TextView = findViewById(R.id.tvDetailNama)
        val tvDeskripsi: TextView = findViewById(R.id.tvDetailDeskripsi)

        tvNama.text = nama
        tvDeskripsi.text = deskripsi
        imgDetail.setImageResource(gambar)
    }
}

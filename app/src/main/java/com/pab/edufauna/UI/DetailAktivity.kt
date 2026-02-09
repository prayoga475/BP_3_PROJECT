package com.pab.edufauna.UI

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.pab.edufauna.R

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Ambil data dari Intent
        val nama = intent.getStringExtra("NAMA_SATWA")
        val deskripsi = intent.getStringExtra("DESKRIPSI_SATWA")
        val gambarResId = intent.getIntExtra("GAMBAR_SATWA", R.drawable.logo)

        // Tampilkan ke View
        findViewById<TextView>(R.id.tvNamaDetail).text = nama
        findViewById<TextView>(R.id.tvDeskripsiDetail).text = deskripsi
        findViewById<ImageView>(R.id.ivGambarDetail).setImageResource(gambarResId)
    }
}
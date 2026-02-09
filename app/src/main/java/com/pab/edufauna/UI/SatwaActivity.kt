package com.pab.edufauna.UI

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.pab.edufauna.Adapter.SatwaAdapter
import com.pab.edufauna.Database.DatabaseHelper
import com.pab.edufauna.Model.Satwa
import com.pab.edufauna.R

class SatwaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_satwa)

        val habitatName = intent.getStringExtra("HABITAT") ?: return

        val rv = findViewById<RecyclerView>(R.id.rvSatwa)
        rv.layoutManager = LinearLayoutManager(this)

        val db = DatabaseHelper(this)
        val data = db.getSatwaByHabitat(habitatName)

        val list = ArrayList<Satwa>()
        for (nama in data) {
            val resourceName = nama.lowercase().replace(" ", "_")
            val resId = resources.getIdentifier(resourceName, "drawable", packageName)

            val finalResId = if (resId != 0) resId else R.drawable.logo

            list.add(Satwa(nama, habitatName, finalResId))
        }

        rv.adapter = SatwaAdapter(list)
    }
}
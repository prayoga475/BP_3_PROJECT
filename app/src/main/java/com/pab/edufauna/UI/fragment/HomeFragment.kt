package com.pab.edufauna.UI.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.pab.edufauna.Adapter.HabitatAdapter
import com.pab.edufauna.Database.DatabaseHelper
import com.pab.edufauna.Model.Habitat
import com.pab.edufauna.R

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val rv = view.findViewById<RecyclerView>(R.id.rvHabitat)
        val db = DatabaseHelper(requireContext())

        val listHabitat = listOf(
            Habitat("Darat", R.drawable.darat),
            Habitat("Laut", R.drawable.laut),
            Habitat("Udara", R.drawable.udara)
        )


        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = HabitatAdapter(listHabitat)
    }
}

package com.pab.edufauna.UI

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.pab.edufauna.R
import com.pab.edufauna.UI.fragment.*
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, HomeFragment())
            .commit()

        findViewById<BottomNavigationView>(R.id.bottomNav)
            .setOnItemSelectedListener {
                val fragment = when (it.itemId) {
                    R.id.nav_home -> HomeFragment()
                    R.id.nav_habitat -> HabitatFragment()
                    else -> ProfileFragment()
                }
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragmentContainer, fragment)
                    .commit()
                true
            }
    }
}

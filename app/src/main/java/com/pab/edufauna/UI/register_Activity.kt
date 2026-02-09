package com.pab.edufauna.UI

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.pab.edufauna.Database.DatabaseHelper
import com.pab.edufauna.R

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnDaftar = findViewById<Button>(R.id.btnDaftar)
        val tvBackToLogin = findViewById<TextView>(R.id.tvBackToLogin)

        btnDaftar.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Semua field wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val db = DatabaseHelper(this)
            val success = db.registerUser(username, email, password)

            if (success) {
                Toast.makeText(this, "Register berhasil, silakan login", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Username sudah digunakan", Toast.LENGTH_SHORT).show()
            }
        }

        tvBackToLogin.setOnClickListener {
            startActivity(Intent(this, login_Activity::class.java))
            finish()
        }
    }
}

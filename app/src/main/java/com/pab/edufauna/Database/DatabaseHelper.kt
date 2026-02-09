package com.pab.edufauna.Database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "edufauna.db"
        // Naikkan versi ke 2 agar sistem mendeteksi perubahan struktur
        const val DATABASE_VERSION = 2

        // Tabel User
        const val TABLE_USER = "user"
        const val COL_USER_ID = "id"
        const val COL_USERNAME = "username"
        const val COL_EMAIL = "email"
        const val COL_PASSWORD = "password"

        // Tabel Satwa
        const val TABLE_SATWA = "satwa"
        const val COL_SATWA_ID = "id"
        const val COL_SATWA_NAMA = "nama"
        const val COL_SATWA_HABITAT = "habitat"
    }

    override fun onCreate(db: SQLiteDatabase) {
        // Pembuatan Tabel User
        db.execSQL(
            """
            CREATE TABLE $TABLE_USER (
                $COL_USER_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_USERNAME TEXT UNIQUE,
                $COL_EMAIL TEXT,
                $COL_PASSWORD TEXT
            )
            """.trimIndent()
        )

        // User Default
        db.execSQL(
            "INSERT INTO $TABLE_USER ($COL_USERNAME, $COL_EMAIL, $COL_PASSWORD) VALUES ('admin', 'admin@edufauna.com', 'admin')"
        )

        // Pembuatan Tabel Satwa (Sudah Diperbaiki)
        db.execSQL(
            """
            CREATE TABLE $TABLE_SATWA (
                $COL_SATWA_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_SATWA_NAMA TEXT,
                $COL_SATWA_HABITAT TEXT
            )
            """.trimIndent()
        )

        // Insert Data Satwa
        insertDefaultSatwa(db)
    }

    private fun insertDefaultSatwa(db: SQLiteDatabase) {
        val query = "INSERT INTO $TABLE_SATWA ($COL_SATWA_NAMA, $COL_SATWA_HABITAT) VALUES (?, ?)"

        val data = arrayOf(
            // DARAT
            arrayOf("Harimau", "Darat"), arrayOf("Gajah", "Darat"), arrayOf("Singa", "Darat"),
            arrayOf("Kuda", "Darat"), arrayOf("Zebra", "Darat"),
            // LAUT
            arrayOf("Hiu", "Laut"), arrayOf("Penyu", "Laut"), arrayOf("Lumba-lumba", "Laut"),
            arrayOf("Gurita", "Laut"), arrayOf("Paus", "Laut"),
            // UDARA
            arrayOf("Elang", "Udara"), arrayOf("Merpati", "Udara"), arrayOf("Rajawali", "Udara"),
            arrayOf("Kakatua", "Udara"), arrayOf("Burung Hantu", "Udara")
        )

        data.forEach {
            db.execSQL(query, it)
        }
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USER")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_SATWA")
        onCreate(db)
    }

    // ======================
    // LOGIKA USER
    // ======================

    fun checkLogin(username: String, password: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_USER WHERE $COL_USERNAME=? AND $COL_PASSWORD=?",
            arrayOf(username, password)
        )
        val isValid = cursor.count > 0
        cursor.close()
        return isValid
    }

    fun registerUser(username: String, email: String, password: String): Boolean {
        if (isUsernameExists(username)) return false

        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_USERNAME, username)
            put(COL_EMAIL, email)
            put(COL_PASSWORD, password)
        }
        val result = db.insert(TABLE_USER, null, values)
        return result != -1L
    }

    fun isUsernameExists(username: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_USER WHERE $COL_USERNAME=?", arrayOf(username))
        val exists = cursor.count > 0
        cursor.close()
        return exists
    }

    // ======================
    // LOGIKA SATWA
    // ======================

    fun getAllHabitat(): ArrayList<String> {
        val list = ArrayList<String>()
        val db = readableDatabase
        // Diganti dari 'fauna' menjadi '$TABLE_SATWA'
        val cursor = db.rawQuery("SELECT DISTINCT $COL_SATWA_HABITAT FROM $TABLE_SATWA", null)

        if (cursor.moveToFirst()) {
            do {
                list.add(cursor.getString(0))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun getSatwaByHabitat(habitat: String): ArrayList<String> {
        val list = ArrayList<String>()
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT $COL_SATWA_NAMA FROM $TABLE_SATWA WHERE $COL_SATWA_HABITAT = ?",
            arrayOf(habitat)
        )

        if (cursor.moveToFirst()) {
            do {
                list.add(cursor.getString(0))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }
}
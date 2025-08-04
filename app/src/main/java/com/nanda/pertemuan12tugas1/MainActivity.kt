package com.nanda.pertemuan12tugas1

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextName = findViewById<EditText>(R.id.editTextName)
        val buttonSave = findViewById<Button>(R.id.buttonSave)
        val textViewDisplay = findViewById<TextView>(R.id.textViewDisplay)

        // Mendapatkan SharedPreferences
        val sharedPreferences = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)

        // Memuat nama yang tersimpan ke TextView saja saat aplikasi dibuka
        val savedName = sharedPreferences.getString("saved_name", null)
        textViewDisplay.text = if (savedName.isNullOrEmpty()) "Nama belum disimpan" else "Nama: $savedName"
        editTextName.setText("") // Memastikan EditText selalu positif saat aplikasi dibuka

        // Menangani klik tombol simpan
        buttonSave.setOnClickListener {
            val name = editTextName.text.toString().trim()
            if (name.isNotEmpty()) {
                // Menyimpan nama ke SharedPreferences
                with(sharedPreferences.edit()) {
                    putString("saved_name", name)
                    apply()
                }
                // Memperbarui tampilan
                textViewDisplay.text = "Nama: $name"
                editTextName.setText("") // Mengosongkan EditText setelah menyimpan
            } else {
                textViewDisplay.text = "Masukkan nama terlebih dahulu"
            }
        }
    }
}
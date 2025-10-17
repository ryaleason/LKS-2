package com.example.listkontak

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EmailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.email)

        val editTextEmail: EditText = findViewById(R.id.editTextEmail)
        val buttonLogin: Button = findViewById(R.id.buttonLogin)
        val backButton: ImageView = findViewById(R.id.backButton) // Tambahkan ID untuk tombol kembali

        // Tombol Login
        buttonLogin.setOnClickListener {
            val email = editTextEmail.text.toString().trim()
            if (email.isNotEmpty()) {
                // Login berhasil, pindah ke MainActivity
                Toast.makeText(this, "Login berhasil!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish() // Tutup EmailActivity
            } else {
                // Login gagal
                Toast.makeText(this, "Email tidak boleh kosong!", Toast.LENGTH_SHORT).show()
            }
        }

        // Tombol Kembali
        backButton.setOnClickListener {
            onBackPressed() // Menggunakan fungsi bawaan untuk kembali ke aktivitas sebelumnya
        }
    }
}

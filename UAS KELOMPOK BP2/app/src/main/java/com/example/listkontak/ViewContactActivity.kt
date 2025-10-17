package com.example.listkontak

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.LinearLayout // Tambahkan impor ini
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ViewContactActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private var contactId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.halaman_lihat)

        dbHelper = DatabaseHelper(this)

        // Tombol Kembali
        val backButton: ImageView = findViewById(R.id.backButton)
        backButton.setOnClickListener {
            finish() // Kembali ke halaman sebelumnya
        }

        // Ambil ID kontak dari Intent
        contactId = intent.getIntExtra("CONTACT_ID", 0)

        // Muat data awal
        loadContactData()

        // Tombol Edit
        val editButton: ImageView = findViewById(R.id.editButton)
        editButton.setOnClickListener {
            val intent = Intent(this, EditContactActivity::class.java)
            intent.putExtra("CONTACT_ID", contactId) // Kirim ID kontak ke halaman edit
            startActivity(intent)
        }
        // Tombol Hapus
        val deleteButton: LinearLayout = findViewById(R.id.deleteButton)
        deleteButton.setOnClickListener {
            showDeleteConfirmationDialog()
        }
    }



    override fun onResume() {
        super.onResume()
        // Muat ulang data kontak setiap kali aktivitas mendapatkan fokus kembali
        loadContactData()
    }

    private fun loadContactData() {
        val contact = dbHelper.getContactById(contactId)
        if (contact != null) {
            findViewById<TextView>(R.id.contactName).text = contact.name
            findViewById<TextView>(R.id.contactPhone).text = contact.phone
            findViewById<TextView>(R.id.contactEmail).text = contact.email
            Log.d("ViewContactActivity", "Data diperbarui: $contact")
        } else {
            Toast.makeText(this, "Kontak tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun showDeleteConfirmationDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Hapus Kontak")
        builder.setMessage("Apakah Anda yakin ingin menghapus kontak ini?")
        builder.setPositiveButton("Hapus") { dialog, _ ->
            deleteContact()
            dialog.dismiss()
        }
        builder.setNegativeButton("Batal") { dialog, _ ->
            dialog.dismiss()
        }
        builder.show()
    }

    private fun deleteContact() {
        val result = dbHelper.deleteContact(contactId)
        if (result > 0) {
            Toast.makeText(this, "Kontak berhasil dihapus", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            Toast.makeText(this, "Gagal menghapus kontak", Toast.LENGTH_SHORT).show()
        }
    }
}

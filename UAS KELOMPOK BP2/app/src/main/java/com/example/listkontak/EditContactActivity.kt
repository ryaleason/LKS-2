package com.example.listkontak

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditContactActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var editName: EditText
    private lateinit var editPhone: EditText
    private lateinit var editEmail: EditText
    private lateinit var saveButton: Button
    private var contactId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.halaman_edit)

        dbHelper = DatabaseHelper(this)

        editName = findViewById(R.id.editName)
        editPhone = findViewById(R.id.editPhone)
        editEmail = findViewById(R.id.editEmail)
        saveButton = findViewById(R.id.saveButton)

        // Ambil ID kontak dari Intent
        contactId = intent.getIntExtra("CONTACT_ID", -1)

        // Muat data kontak dari database
        val contact = dbHelper.getContactById(contactId)
        if (contact != null) {
            editName.setText(contact.name)
            editPhone.setText(contact.phone)
            editEmail.setText(contact.email)
        } else {
            Toast.makeText(this, "Kontak tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
        }

        // Simpan perubahan
        saveButton.setOnClickListener {
            val newName = editName.text.toString()
            val newPhone = editPhone.text.toString()
            val newEmail = editEmail.text.toString()

            if (newName.isNotEmpty() && newPhone.isNotEmpty() && newEmail.isNotEmpty()) {
                if (!android.util.Patterns.EMAIL_ADDRESS.matcher(newEmail).matches()) {
                    editEmail.error = "Email tidak valid"
                    return@setOnClickListener
                }

                val updatedContact = Contact(contactId, newName, newPhone, newEmail)
                dbHelper.updateContact(updatedContact)

                Toast.makeText(this, "Kontak berhasil diperbarui", Toast.LENGTH_SHORT).show()
                finish() // Kembali ke halaman sebelumnya (ViewContactActivity)
            } else {
                if (newName.isEmpty()) editName.error = "Nama harus diisi"
                if (newPhone.isEmpty()) editPhone.error = "Nomor telepon harus diisi"
                if (newEmail.isEmpty()) editEmail.error = "Email harus diisi"
            }
        }
        val backbutton : ImageView = findViewById(R.id.backButton)

        backbutton.setOnClickListener{
            finish()
        }
    }
}

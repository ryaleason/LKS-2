package com.example.listkontak

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class AddContactActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var editName: EditText
    private lateinit var editPhone: EditText
    private lateinit var editEmail: EditText
    private lateinit var saveButton: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.halaman_tambah)  // Layout untuk halaman tambah

        dbHelper = DatabaseHelper(this)

        editName = findViewById(R.id.editName)
        editPhone = findViewById(R.id.editPhone)
        editEmail = findViewById(R.id.editEmail)
        saveButton = findViewById(R.id.saveButton)

        saveButton.setOnClickListener {
            val name = editName.text.toString()
            val phone = editPhone.text.toString()
            val email = editEmail.text.toString()

            if (name.isNotEmpty() && phone.isNotEmpty() && email.isNotEmpty()) {
                if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    editEmail.error = "Invalid email address"
                    return@setOnClickListener
                }

                // Simpan kontak ke database
                val contact = Contact(id = 0, name = name, phone = phone, email = email)
                dbHelper.addContact(contact)

                // Kembali ke MainActivity setelah menambah kontak
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()  // Menutup AddContactActivity
            } else {
                if (name.isEmpty()) editName.error = "Name is required"
                if (phone.isEmpty()) editPhone.error = "Phone number is required"
                if (email.isEmpty()) editEmail.error = "Email is required"
            }
        }
        val backbutton : ImageView = findViewById(R.id.backButton)
        backbutton.setOnClickListener{
            finish()
        }
    }
}

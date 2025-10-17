package com.example.listkontak

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var contactsList: RecyclerView
    private lateinit var contactsAdapter: ContactsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.halaman_kontak)

        dbHelper = DatabaseHelper(this)

        // Setup RecyclerView
        contactsList = findViewById(R.id.recyclerViewContacts)
        contactsList.layoutManager = LinearLayoutManager(this)

        val contacts = dbHelper.getAllContacts()

        // Setup adapter untuk RecyclerView
        contactsAdapter = ContactsAdapter(contacts) { contactId ->
            val intent = Intent(this, ViewContactActivity::class.java)
            intent.putExtra("CONTACT_ID", contactId) // Kirim ID kontak ke halaman detail
            startActivity(intent)
        }
        contactsList.adapter = contactsAdapter

        // Tombol untuk ke halaman tambah kontak
        val addButton: Button = findViewById(R.id.addContactButton)
        addButton.setOnClickListener {
            val intent = Intent(this, AddContactActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        val updatedContacts = dbHelper.getAllContacts() // Ambil data terbaru dari database
        contactsAdapter.updateContacts(updatedContacts) // Perbarui adapter
        Log.d("MainActivity", "Contacts updated: ${updatedContacts.size} items")
    }
}

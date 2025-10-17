package com.example.listkontak

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "contacts_db" // Nama database
        const val DATABASE_VERSION = 1 // Versi database
        const val TABLE_NAME = "contacts" // Nama tabel
        const val COL_ID = "id" // Kolom ID
        const val COL_NAME = "name" // Kolom Nama
        const val COL_PHONE = "phone" // Kolom Telepon
        const val COL_EMAIL = "email" // Kolom Email
    }

    override fun onCreate(db: SQLiteDatabase?) {
        // Membuat tabel kontak
        val createTableQuery = """
            CREATE TABLE $TABLE_NAME (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT, 
                $COL_NAME TEXT, 
                $COL_PHONE TEXT, 
                $COL_EMAIL TEXT
            )
        """
        db?.execSQL(createTableQuery)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        // Menghapus tabel lama jika versi meningkat
        if (oldVersion < newVersion) {
            db?.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
            onCreate(db)
        }
    }

    // **Menambahkan kontak baru**
    fun addContact(contact: Contact) {
        val db = this.writableDatabase
        val contentValues = ContentValues().apply {
            put(COL_NAME, contact.name)
            put(COL_PHONE, contact.phone)
            put(COL_EMAIL, contact.email)
        }
        db.insert(TABLE_NAME, null, contentValues)
        db.close()
    }

    // **Mengambil semua kontak**
    fun getAllContacts(): List<Contact> {
        val contacts = mutableListOf<Contact>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME", null)
        if (cursor.moveToFirst()) {
            do {
                val contact = Contact(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_PHONE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_EMAIL))
                )
                contacts.add(contact)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return contacts
    }

    // **Mengambil kontak berdasarkan ID**
    fun getContactById(id: Int): Contact? {
        val db = this.readableDatabase
        val cursor = db.query(
            TABLE_NAME,
            null,
            "$COL_ID = ?",
            arrayOf(id.toString()),
            null,
            null,
            null
        )
        return if (cursor.moveToFirst()) {
            val contact = Contact(
                cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_PHONE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_EMAIL))
            )
            cursor.close()
            db.close()
            contact
        } else {
            cursor.close()
            db.close()
            null
        }
    }

    fun updateContact(contact: Contact): Int {
        val db = this.writableDatabase
        val contentValues = ContentValues().apply {
            put(COL_NAME, contact.name)
            put(COL_PHONE, contact.phone)
            put(COL_EMAIL, contact.email)
        }
        val result = db.update(TABLE_NAME, contentValues, "$COL_ID = ?", arrayOf(contact.id.toString()))
        db.close()
        return result
    }

    fun deleteContact(id: Int): Int {
        val db = this.writableDatabase
        val result = db.delete(TABLE_NAME, "$COL_ID = ?", arrayOf(id.toString()))
        db.close()
        return result
    }
}

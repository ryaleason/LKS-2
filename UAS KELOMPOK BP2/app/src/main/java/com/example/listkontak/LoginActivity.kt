package com.example.listkontak

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)

        val emailLoginButton: LinearLayout = findViewById(R.id.linearLayoutEmailLogin)
        emailLoginButton.setOnClickListener {
            // Pindah ke EmailActivity tanpa menutup LoginActivity
            val intent = Intent(this, EmailActivity::class.java)
            startActivity(intent)
            // Jangan panggil finish() di sini
        }
    }
}



package com.example.tugasuts

import android.os.Bundle
<<<<<<< HEAD
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
=======
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
>>>>>>> c9d72304a10cda4cf670020489f23b4890881a2f

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
<<<<<<< HEAD
        setContentView(R.layout.activity_main)

        // Ambil semua komponen dari layout
        val editEmail = findViewById<EditText>(R.id.editEmail)
        val editFirstName = findViewById<EditText>(R.id.editFirstName)
        val editLastName = findViewById<EditText>(R.id.editLastName)
        val editPassword = findViewById<EditText>(R.id.editPassword)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val btnCancel = findViewById<Button>(R.id.btnCancel)

        // Tombol KIRIM
        btnCancel.setOnClickListener {
            val email = editEmail.text.toString().trim()
            val firstName = editFirstName.text.toString().trim()
            val lastName = editLastName.text.toString().trim()
            val password = editPassword.text.toString().trim()

            // Validasi input
            if (email.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Semua kolom harus diisi!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    this,
                    "Pendaftaran berhasil!\nSelamat datang, $firstName $lastName!",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        // Tombol BATAL (menghapus semua input)
        btnSubmit.setOnClickListener {
            editEmail.text.clear()
            editFirstName.text.clear()
            editLastName.text.clear()
            editPassword.text.clear()

            Toast.makeText(this, "Formulir dibersihkan", Toast.LENGTH_SHORT).show()
        }
    }
}
=======
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
>>>>>>> c9d72304a10cda4cf670020489f23b4890881a2f

package com.example.tugasuts

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.isDigitsOnly
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PendaftaranActivity : AppCompatActivity() {

    private lateinit var editUsername: EditText
    private lateinit var editEmail: EditText
    private lateinit var editFirstName: EditText
    private lateinit var editLastName: EditText
    private lateinit var editAlamat: EditText
    private lateinit var editPassword: EditText
    private lateinit var editConfirmPassword: EditText
    private lateinit var btnSubmit: Button
    private lateinit var btnCancel: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pendaftaran)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inisialisasi View
        editUsername = findViewById(R.id.editUsername)
        editEmail = findViewById(R.id.editEmail)
        editFirstName = findViewById(R.id.editFirstName)
        editLastName = findViewById(R.id.editLastName)
        editAlamat = findViewById(R.id.editAlamat)
        editPassword = findViewById(R.id.editPassword)
        editConfirmPassword = findViewById(R.id.editConfirmPassword)
        btnSubmit = findViewById(R.id.btnSubmit)
        btnCancel = findViewById(R.id.btnCancel)

        btnSubmit.setOnClickListener {
            validateForm()
        }

        btnCancel.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }

    private fun validateForm() {
        val username = editUsername.text.toString().trim()
        val email = editEmail.text.toString().trim()
        val firstName = editFirstName.text.toString().trim()
        val lastName = editLastName.text.toString().trim()
        val alamat = editAlamat.text.toString().trim()
        val password = editPassword.text.toString()
        val confirmPassword = editConfirmPassword.text.toString()

        // Username harus angka
        if (!username.isDigitsOnly()) {
            Toast.makeText(this, "Username harus berupa angka!", Toast.LENGTH_LONG).show()
            return
        }

        // Semua field wajib diisi
        if (
            username.isEmpty() ||
            email.isEmpty() ||
            firstName.isEmpty() ||
            lastName.isEmpty() ||
            alamat.isEmpty() ||
            password.isEmpty() ||
            confirmPassword.isEmpty()
        ) {
            Toast.makeText(this, "Semua field wajib diisi!", Toast.LENGTH_LONG).show()
            return
        }

        // Password harus sama
        if (password != confirmPassword) {
            Toast.makeText(this, "Password tidak cocok!", Toast.LENGTH_LONG).show()
            editConfirmPassword.setText("")
            return
        }

        val user = UserEntity(
            namaDepan = firstName,
            namaBelakang = lastName,
            username = username,
            email = email,
            alamat = alamat,
            password = password
        )

        val db = AbsenDatabase.getDatabase(this)

        lifecycleScope.launch(Dispatchers.IO) {
            db.userDao().insertUser(user)
        }

        Toast.makeText(
            this,
            "User $firstName $lastName berhasil didaftarkan",
            Toast.LENGTH_LONG
        ).show()

        // Reset form
        editUsername.setText("")
        editEmail.setText("")
        editFirstName.setText("")
        editLastName.setText("")
        editAlamat.setText("")
        editPassword.setText("")
        editConfirmPassword.setText("")
    }
}

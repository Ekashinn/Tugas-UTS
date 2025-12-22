package com.example.tugasuts

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DashboardActivity : AppCompatActivity() {

    private lateinit var userDao: UserDao
    public var id: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dashboard)

        val db = AbsenDatabase.getDatabase(this)
        userDao = db.userDao()

        id = intent.getIntExtra("ID", 0)

//        val nama_depan = intent.getStringExtra("NAMA_DEPAN")
//        val nama_belakang = intent.getStringExtra("NAMA_BELAKANG")
//        val username = intent.getIntExtra("USERNAME", 0)
//        val email = intent.getStringExtra("EMAIL")

        val tvNamaDepan = findViewById<TextView>(R.id.tvNamaDepan)
        val tvNamaBelakang = findViewById<TextView>(R.id.tvNamaBelakang)
        val tvUsername = findViewById<TextView>(R.id.tvUsername)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val tvAlamat = findViewById<TextView>(R.id.tvAlamat)

        lifecycleScope.launch(Dispatchers.IO) {
            val user = userDao.getUserById(id)
            withContext(Dispatchers.Main) {
                tvUsername.text = user?.username
                tvEmail.text = user?.email
                tvNamaDepan.text = user?.namaDepan
                tvNamaBelakang.text = user?.namaBelakang
                tvAlamat.text = user?.alamat
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

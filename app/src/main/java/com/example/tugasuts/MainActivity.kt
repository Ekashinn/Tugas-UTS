package com.example.tugasuts

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var userDao: UserDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val db = AbsenDatabase.getDatabase(this)
        userDao = db.userDao()

        val inputUsername = findViewById<EditText>(R.id.inputUsername)
        val inputPassword = findViewById<EditText>(R.id.inputPassword)

        val btnDaftar = findViewById<Button>(R.id.btnDaftar)
        btnDaftar.setOnClickListener {
            val intenPindahPendaftaran = Intent(this, PendaftaranActivity::class.java)
            startActivity(intenPindahPendaftaran)

            finish()
        }

        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        btnSubmit.setOnClickListener {

            val username = inputUsername.text.toString()
            val password  = inputPassword.text.toString()


            if(username.isEmpty() || password.isEmpty()){

            }else{
                // Toast Proses Login
                lifecycleScope.launch(Dispatchers.IO) {
                    val user = userDao.getUserByUsernameAndPassword(username, password)
                    withContext(Dispatchers.Main) {
                        if (user != null) {
                            // Toast.makeText(this@MainActivity, "User ditemukan", Toast.LENGTH_LONG).show()
                            val intentPindahDashboard = Intent(this@MainActivity, DashboardActivity::class.java)

                            intentPindahDashboard.putExtra("ID", user.id)

                            startActivity(intentPindahDashboard)
                        } else {
                            Toast.makeText(this@MainActivity, "Username / Password salah",
                                Toast.LENGTH_LONG).show()
                        }
                    }
                }
            }


        }



        // Setup insets untuk tampilan Edge-to-Edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
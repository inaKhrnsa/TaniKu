package com.taniku

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Tombol Login mengarah ke Home
        findViewById<Button>(R.id.loginButton).setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish() // Agar tidak bisa kembali ke login dengan tombol back
        }

        // Navigasi ke Register
        findViewById<TextView>(R.id.registerRedirect).setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
        
        // Navigasi ke Lupa Password
        findViewById<TextView>(R.id.forgotPassword).setOnClickListener {
            startActivity(Intent(this, ForgotPassword1Activity::class.java))
        }
    }
}

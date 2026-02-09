package com.taniku

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileActivity : AppCompatActivity() {

    private lateinit var txtProfileName: TextView
    private lateinit var txtProfileEmail: TextView
    private lateinit var imgProfile: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        txtProfileName = findViewById(R.id.txtProfileName)
        txtProfileEmail = findViewById(R.id.txtProfileEmail)
        imgProfile = findViewById(R.id.imgProfile)

        findViewById<View>(R.id.backButton).setOnClickListener {
            finish()
        }

        findViewById<View>(R.id.cartButton).setOnClickListener {
            CartManager.load(this)
            startActivity(Intent(this, CartActivity::class.java))
        }

        loadProfileData()

        findViewById<View>(R.id.btnEditProfile).setOnClickListener {
            startActivity(Intent(this, EditProfileActivity::class.java))
        }

        findViewById<View>(R.id.btnLogout).setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNavigationView.selectedItemId = R.id.navigation_profile
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_product -> {
                    val intent = Intent(this, ProductActivity::class.java)
                    intent.putExtra("CATEGORY", "Semua")
                    startActivity(intent)
                    finish()
                    true
                }
                R.id.navigation_cart -> {
                    startActivity(Intent(this, CartActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }

    private fun loadProfileData() {
        // Tampilkan data dari sesi sementara (ProfileSession)
        txtProfileName.text = ProfileSession.name
        txtProfileEmail.text = ProfileSession.email
        
        if (ProfileSession.imageUri != null) {
            imgProfile.setImageURI(ProfileSession.imageUri)
        } else {
            // Tampilkan foto bawaan jika belum ada perubahan
            imgProfile.setImageResource(R.drawable.ina)
        }
    }

    override fun onResume() {
        super.onResume()
        loadProfileData()
    }
}

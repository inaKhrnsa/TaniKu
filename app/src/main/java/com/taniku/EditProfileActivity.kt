package com.taniku

import android.net.Uri
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class EditProfileActivity : AppCompatActivity() {

    private lateinit var imgEditProfile: ImageView
    private var tempImageUri: Uri? = null

    private val getContent = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            tempImageUri = it
            imgEditProfile.setImageURI(it)
            imgEditProfile.colorFilter = null
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnSave = findViewById<MaterialButton>(R.id.btnSaveProfile)
        imgEditProfile = findViewById(R.id.imgEditProfile)

        // Load data saat ini dari sesi sementara
        etName.setText(ProfileSession.name)
        etEmail.setText(ProfileSession.email)
        
        if (ProfileSession.imageUri != null) {
            imgEditProfile.setImageURI(ProfileSession.imageUri)
            imgEditProfile.colorFilter = null
        } else {
            imgEditProfile.setImageResource(R.drawable.ina)
        }

        findViewById<ImageView>(R.id.backButton).setOnClickListener { finish() }

        imgEditProfile.setOnClickListener {
            getContent.launch("image/*")
        }

        btnSave.setOnClickListener {
            val newName = etName.text.toString().trim()
            val newEmail = etEmail.text.toString().trim()

            if (newName.isEmpty() || newEmail.isEmpty()) {
                Toast.makeText(this, "Nama dan email tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Simpan perubahan ke sesi sementara (ProfileSession)
            ProfileSession.name = newName
            ProfileSession.email = newEmail
            if (tempImageUri != null) {
                ProfileSession.imageUri = tempImageUri
            }

            Toast.makeText(this, "Profil berhasil diperbarui", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}

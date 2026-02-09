package com.taniku

import android.net.Uri

/**
 * Objek ini menyimpan data profil secara sementara di memori aplikasi.
 * Data akan hilang jika aplikasi ditutup sepenuhnya (force close/restart).
 */
object ProfileSession {
    var name: String = "ina"
    var email: String = "ina@gmail.com"
    var imageUri: Uri? = null
}

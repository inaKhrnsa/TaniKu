package com.taniku

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    companion object {
        const val REQUEST_PRODUCT_LIST = 200
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Navigasi ke Notifikasi
        findViewById<FrameLayout>(R.id.notificationContainer)?.setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        // Navigasi ke Keranjang (ikon)
        findViewById<ImageView>(R.id.cartBadge)?.setOnClickListener {
            CartManager.load(this)
            startActivity(Intent(this, CartActivity::class.java))
        }

        // Navigasi ke Produk (Semua) dari Search Bar
        findViewById<EditText>(R.id.searchHome)?.setOnClickListener {
            navigateToProduct("Semua")
        }

        // Navigasi Berdasarkan Kategori
        findViewById<LinearLayout>(R.id.catSayuran)?.setOnClickListener { navigateToProduct("Sayuran") }
        findViewById<LinearLayout>(R.id.catBuah)?.setOnClickListener { navigateToProduct("Buah") }
        findViewById<LinearLayout>(R.id.catPangan)?.setOnClickListener { navigateToProduct("Pangan") }
        findViewById<LinearLayout>(R.id.catRempah)?.setOnClickListener { navigateToProduct("Rempah") }

        // --- FUNGSI KLIK PRODUK UNGGULAN ---
        setupFeaturedProductClicks()

        // Bottom Navigation
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNavigationView?.selectedItemId = R.id.navigation_home
        bottomNavigationView?.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_product -> {
                    navigateToProduct("Semua")
                    true
                }
                R.id.navigation_cart -> {
                    startActivity(Intent(this, CartActivity::class.java))
                    true
                }
                R.id.navigation_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }

        updateCartBadge()
    }

    override fun onResume() {
        super.onResume()
        CartManager.load(this)
        updateCartBadge()
    }

    private fun navigateToProduct(category: String) {
        val intent = Intent(this, ProductActivity::class.java)
        intent.putExtra("CATEGORY", category)
        startActivityForResult(intent, REQUEST_PRODUCT_LIST)
    }

    private fun updateCartBadge() {
        val cartItemCount = CartManager.getCartItemCount()
        // Mengambil view cartBadgeText sebagai titik indikator merah
        val cartBadgeDot = findViewById<View>(R.id.cartBadgeText)
        
        // Logika: Jika keranjang tidak kosong, tampilkan titik merah. Jika kosong, sembunyikan.
        if (cartItemCount > 0) {
            cartBadgeDot?.visibility = View.VISIBLE
        } else {
            cartBadgeDot?.visibility = View.GONE
        }
    }

    private fun setupFeaturedProductClicks() {
        val products = listOf(
            ProductData("Tomat Merah", "Rp 15.000 / kg", R.id.cardBest1, R.drawable.tomat, "4.8", "234", "156", "Pak Budi Farm", R.drawable.pak_budi, "Bandung", "50"),
            ProductData("Jagung Manis", "Rp 12.000 / kg", R.id.cardBest2, R.drawable.jagung_manis, "4.6", "189", "74", "Ibu Siti Sayur", R.drawable.bu_siti, "Surabaya", "400"),
            ProductData("Beras Cianjur", "Rp 85.000 / 5kg", R.id.cardBest3, R.drawable.beras_premium, "4.8", "21", "12", "Pak Budi Farm", R.drawable.pak_budi, "Cianjur", "500"),
            ProductData("Mangga Harumanis", "Rp 25.000 / kg", R.id.cardBest4, R.drawable.mangga_harumanis, "4.8", "34", "34", "Organic Hills", R.drawable.organic_hills, "Probolinggo", "150"),
            ProductData("Wortel Lokal", "Rp 12.000 / kg", R.id.cardBest5, R.drawable.wortel, "4.7", "312", "42", "Tani Jaya", R.drawable.tani_jaya, "Malang", "85"),
            ProductData("Bayam Hijau", "Rp 5.000 / ikat", R.id.cardBest6, R.drawable.bayam, "4.5", "450", "89", "Ibu Siti Sayur", R.drawable.bu_siti, "Bogor", "120"),
            ProductData("Jeruk Sunkist", "Rp 35.000 / kg", R.id.cardBest7, R.drawable.jeruk, "4.7", "89", "22", "Kebun Sejahtera", R.drawable.kebun_sejahtera, "Medan", "80"),
            ProductData("Pisang Raja", "Rp 20.000 / sisir", R.id.cardBest8, R.drawable.pisang_raja, "4.8", "145", "67", "Mitra Tani 2", R.drawable.mitra_tani2, "Lampung", "45"),
            ProductData("Lada Hitam", "Rp 10.000 / 100g", R.id.cardBest9, R.drawable.lada, "4.7", "120", "42", "Pak Budi Farm", R.drawable.pak_budi, "Lampung", "100"),
            ProductData("Singkong", "Rp 8.000 / kg", R.id.cardBest10, R.drawable.singkong, "4.4", "210", "33", "Tani Jaya", R.drawable.tani_jaya, "Wonosobo", "600")
        )

        for (p in products) {
            findViewById<CardView>(p.cardId)?.setOnClickListener {
                val intent = Intent(this, ProductDetailActivity::class.java)
                intent.putExtra("PRODUCT_NAME", p.name)
                intent.putExtra("PRODUCT_PRICE", p.price)
                intent.putExtra("PRODUCT_IMAGE", p.imageRes)
                intent.putExtra("PRODUCT_RATING", p.rating)
                intent.putExtra("PRODUCT_SOLD", p.sold)
                intent.putExtra("PRODUCT_REVIEWS", p.reviews)
                intent.putExtra("PRODUCT_SELLER", p.sellerName)
                intent.putExtra("SELLER_IMAGE", p.sellerImgRes)
                intent.putExtra("PRODUCT_CITY", p.location)
                intent.putExtra("PRODUCT_STOCK", p.stock)
                startActivity(intent)
            }
        }
    }

    data class ProductData(
        val name: String, val price: String, val cardId: Int, val imageRes: Int, 
        val rating: String, val sold: String, val reviews: String, 
        val sellerName: String, val sellerImgRes: Int, val location: String, val stock: String
    )
}

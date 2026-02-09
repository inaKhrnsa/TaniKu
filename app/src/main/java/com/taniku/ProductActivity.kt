package com.taniku

import android.app.Activity
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProductActivity : AppCompatActivity() {

    private lateinit var tabAll: TextView
    private lateinit var tabSayuran: TextView
    private lateinit var tabBuah: TextView
    private lateinit var tabPangan: TextView
    private lateinit var tabRempah: TextView
    private lateinit var productGrid: GridLayout
    private lateinit var txtResultCount: TextView
    private var cartUpdated = false

    companion object {
        const val REQUEST_PRODUCT_DETAIL = 100
    }

    data class Product(
        val name: String,
        val price: String,
        val category: String,
        val imageRes: Int,
        val city: String,
        val rating: String,
        val sold: String,
        val reviews: String,
        val sellerName: String,
        val sellerImage: Int,
        val stock: String
    )

    private val allProducts = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        tabAll = findViewById(R.id.tabAll)
        tabSayuran = findViewById(R.id.tabSayuran)
        tabBuah = findViewById(R.id.tabBuah)
        tabPangan = findViewById(R.id.tabPangan)
        tabRempah = findViewById(R.id.tabRempah)
        productGrid = findViewById(R.id.productGrid)
        txtResultCount = findViewById(R.id.txtResultCount)

        setupData()

        val selectedCategory = intent.getStringExtra("CATEGORY") ?: "Semua"
        filterProducts(selectedCategory)

        findViewById<ImageView>(R.id.backButton).setOnClickListener { finish() }
        findViewById<ImageView>(R.id.cartButton).setOnClickListener {
            CartManager.load(this)
            startActivity(Intent(this, CartActivity::class.java))
        }

        tabAll.setOnClickListener { filterProducts("Semua") }
        tabSayuran.setOnClickListener { filterProducts("Sayuran") }
        tabBuah.setOnClickListener { filterProducts("Buah") }
        tabPangan.setOnClickListener { filterProducts("Pangan") }
        tabRempah.setOnClickListener { filterProducts("Rempah") }

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNavigationView.selectedItemId = R.id.navigation_product
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> { 
                    startActivity(Intent(this, HomeActivity::class.java))
                    finish()
                    true 
                }
                R.id.navigation_cart -> { 
                    startActivity(Intent(this, CartActivity::class.java))
                    true 
                }
                R.id.navigation_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }

    private fun setupData() {
        // --- DAFTAR 10 PENJUAL TETAP ---
        allProducts.add(Product("Tomat Merah", "Rp 15.000 / kg", "Sayuran", R.drawable.tomat, "Bandung", "4.8", "234", "156", "Pak Budi Farm", R.drawable.pak_budi, "50"))
        allProducts.add(Product("Durian Medan", "Rp 80.000 / buah", "Buah", R.drawable.durian, "Bandung", "4.9", "45", "31", "Pak Budi Farm", R.drawable.pak_budi, "20"))
        allProducts.add(Product("Beras Cianjur", "Rp 85.000 / 5kg", "Pangan", R.drawable.beras_premium, "Bandung", "4.8", "21", "12", "Pak Budi Farm", R.drawable.pak_budi, "500"))
        allProducts.add(Product("Lada Hitam", "Rp 10.000 / 100g", "Rempah", R.drawable.lada, "Bandung", "4.7", "120", "42", "Pak Budi Farm", R.drawable.pak_budi, "100"))
        allProducts.add(Product("Bayam Hijau", "Rp 5.000 / ikat", "Sayuran", R.drawable.bayam, "Bogor", "4.5", "450", "89", "Ibu Siti Sayur", R.drawable.bu_siti, "120"))
        allProducts.add(Product("Manggis Super", "Rp 30.000 / kg", "Buah", R.drawable.manggis, "Bogor", "4.7", "110", "44", "Ibu Siti Sayur", R.drawable.bu_siti, "55"))
        allProducts.add(Product("Jagung Manis", "Rp 12.000 / kg", "Pangan", R.drawable.jagung_manis, "Bogor", "4.6", "189", "74", "Ibu Siti Sayur", R.drawable.bu_siti, "400"))
        allProducts.add(Product("Cengkeh Kering", "Rp 150.000 / kg", "Rempah", R.drawable.cengkeh, "Bogor", "4.8", "45", "15", "Ibu Siti Sayur", R.drawable.bu_siti, "30"))
        allProducts.add(Product("Wortel", "Rp 12.000 / kg", "Sayuran", R.drawable.wortel, "Sleman", "4.7", "312", "42", "Tani Jaya", R.drawable.tani_jaya, "85"))
        allProducts.add(Product("Pepaya California", "Rp 10.000 / kg", "Buah", R.drawable.pepaya, "Sleman", "4.5", "320", "82", "Tani Jaya", R.drawable.tani_jaya, "250"))
        allProducts.add(Product("Singkong", "Rp 8.000 / kg", "Pangan", R.drawable.singkong, "Sleman", "4.4", "210", "33", "Tani Jaya", R.drawable.tani_jaya, "600"))
        allProducts.add(Product("Kayu Manis", "Rp 60.000 / kg", "Rempah", R.drawable.kayu_manis, "Sleman", "4.9", "82", "26", "Tani Jaya", R.drawable.tani_jaya, "50"))
        allProducts.add(Product("Kangkung", "Rp 4.000 / ikat", "Sayuran", R.drawable.kangkung, "Depok", "4.6", "560", "210", "Green Garden", R.drawable.green_garden, "200"))
        allProducts.add(Product("Alpukat Mentega", "Rp 40.000 / kg", "Buah", R.drawable.alpukat, "Depok", "4.8", "92", "29", "Green Garden", R.drawable.green_garden, "40"))
        allProducts.add(Product("Ubi Cilembu", "Rp 10.000 / kg", "Pangan", R.drawable.ubi_cilembu, "Depok", "4.5", "340", "126", "Green Garden", R.drawable.green_garden, "350"))
        allProducts.add(Product("Ketumbar", "Rp 5.000 / 50g", "Rempah", R.drawable.ketumbar, "Depok", "4.5", "320", "94", "Green Garden", R.drawable.green_garden, "200"))
        allProducts.add(Product("Sawi Caisim", "Rp 6.000 / kg", "Sayuran", R.drawable.sawi_caisim, "Probolinggo", "4.5", "120", "34", "Pak Dadang", R.drawable.pak_dadang, "40"))
        allProducts.add(Product("Rambutan", "Rp 18.000 / kg", "Buah", R.drawable.rambutan, "Probolinggo", "4.6", "175", "53", "Pak Dadang", R.drawable.pak_dadang, "180"))
        allProducts.add(Product("Kacang Tanah", "Rp 28.000 / kg", "Pangan", R.drawable.kacang, "Probolinggo", "4.6", "156", "41", "Pak Dadang", R.drawable.pak_dadang, "220"))
        allProducts.add(Product("Pala", "Rp 90.000 / kg", "Rempah", R.drawable.pala, "Probolinggo", "4.8", "64", "12", "Pak Dadang", R.drawable.pak_dadang, "15"))
        allProducts.add(Product("Brokoli", "Rp 25.000 / kg", "Sayuran", R.drawable.brokoli, "Sukabumi", "4.8", "89", "56", "Organic Hills", R.drawable.organic_hills, "25"))
        allProducts.add(Product("Mangga Harumanis", "Rp 25.000 / kg", "Buah", R.drawable.mangga_harumanis, "Sukabumi", "4.8", "34", "34", "Organic Hills", R.drawable.organic_hills, "150"))
        allProducts.add(Product("Kacang Kedelai", "Rp 15.000 / kg", "Pangan", R.drawable.kedelai, "Sukabumi", "4.5", "88", "19", "Organic Hills", R.drawable.organic_hills, "180"))
        allProducts.add(Product("Jahe", "Rp 25.000 / kg", "Rempah", R.drawable.jahe, "Sukabumi", "4.7", "215", "68", "Organic Hills", R.drawable.organic_hills, "120"))
        allProducts.add(Product("Terong Ungu", "Rp 8.000 / kg", "Sayuran", R.drawable.terong_ungu, "Garut", "4.4", "210", "12", "Kebun Sejahtera", R.drawable.kebun_sejahtera, "60"))
        allProducts.add(Product("Jeruk Sunkist", "Rp 35.000 / kg", "Buah", R.drawable.jeruk, "Garut", "4.7", "89", "22", "Kebun Sejahtera", R.drawable.kebun_sejahtera, "80"))
        allProducts.add(Product("Sagu Ambon", "Rp 20.000 / kg", "Pangan", R.drawable.sagu, "Garut", "4.7", "42", "7", "Kebun Sejahtera", R.drawable.kebun_sejahtera, "1000"))
        allProducts.add(Product("Kunyit", "Rp 12.000 / kg", "Rempah", R.drawable.kunyit, "Garut", "4.6", "190", "55", "Kebun Sejahtera", R.drawable.kebun_sejahtera, "140"))
        allProducts.add(Product("Labu Siam", "Rp 7.000 / kg", "Sayuran", R.drawable.labu_siam, "Sumedang", "4.5", "150", "28", "Mitra Tani 2", R.drawable.mitra_tani2, "75"))
        allProducts.add(Product("Pisang Raja", "Rp 20.000 / sisir", "Buah", R.drawable.pisang_raja, "Sumedang", "4.8", "145", "67", "Mitra Tani 2", R.drawable.mitra_tani2, "45"))
        allProducts.add(Product("Gandum", "Rp 30.000 / kg", "Pangan", R.drawable.gandum, "Sumedang", "4.4", "35", "5", "Mitra Tani 2", R.drawable.mitra_tani2, "150"))
        allProducts.add(Product("Lengkuas", "Rp 8.000 / kg", "Rempah", R.drawable.lengkuas, "Sumedang", "4.5", "140", "37", "Mitra Tani 2", R.drawable.mitra_tani2, "160"))
        allProducts.add(Product("Timun", "Rp 5.000 / kg", "Sayuran", R.drawable.timun, "Malang", "4.3", "400", "95", "Agri Market", R.drawable.agri, "150"))
        allProducts.add(Product("Apel Malang", "Rp 35.000 / kg", "Buah", R.drawable.apel_malang, "Malang", "4.6", "67", "18", "Agri Market", R.drawable.agri, "100"))
        allProducts.add(Product("Talas", "Rp 15.000 / kg", "Pangan", R.drawable.talas, "Malang", "4.6", "124", "28", "Agri Market", R.drawable.agri, "240"))
        allProducts.add(Product("Kapulaga", "Rp 50.000 / 250g", "Rempah", R.drawable.kapulaga, "Malang", "4.9", "28", "9", "Agri Market", R.drawable.agri, "10"))
        allProducts.add(Product("Buncis", "Rp 10.000 / kg", "Sayuran", R.drawable.buncis, "Lampung", "4.6", "180", "47", "Ibu Ani", R.drawable.ibu_ani, "90"))
        allProducts.add(Product("Salak Pondoh", "Rp 15.000 / kg", "Buah", R.drawable.salak, "Lampung", "4.8", "230", "112", "Ibu Ani", R.drawable.ibu_ani, "300"))
        allProducts.add(Product("Ubi Ungu", "Rp 15.000 / kg", "Pangan", R.drawable.ubi_ungu, "Lampung", "4.5", "510", "180", "Ibu Ani", R.drawable.ibu_ani, "450"))
        allProducts.add(Product("Kemiri", "Rp 45.000 / kg", "Rempah", R.drawable.kemiri, "Lampung", "4.7", "112", "24", "Ibu Ani", R.drawable.ibu_ani, "80"))
    }

    private fun filterProducts(category: String) {
        resetTabStyles()
        productGrid.removeAllViews()

        val filtered = if (category == "Semua") allProducts else allProducts.filter { it.category == category }

        filtered.forEach { product ->
            val card = createProductCard(product)
            card.setOnClickListener {
                val intent = Intent(this, ProductDetailActivity::class.java)
                intent.putExtra("PRODUCT_NAME", product.name)
                intent.putExtra("PRODUCT_PRICE", product.price)
                intent.putExtra("PRODUCT_IMAGE", product.imageRes)
                intent.putExtra("PRODUCT_RATING", product.rating)
                intent.putExtra("PRODUCT_SOLD", product.sold)
                intent.putExtra("PRODUCT_REVIEWS", product.reviews)
                intent.putExtra("PRODUCT_SELLER", product.sellerName)
                intent.putExtra("SELLER_IMAGE", product.sellerImage)
                intent.putExtra("PRODUCT_CITY", product.city)
                intent.putExtra("PRODUCT_STOCK", product.stock)
                startActivityForResult(intent, REQUEST_PRODUCT_DETAIL)
            }
            productGrid.addView(card)
        }

        txtResultCount.text = "${filtered.size} produk ditemukan"

        when(category) {
            "Semua" -> setActiveTab(tabAll)
            "Sayuran" -> setActiveTab(tabSayuran)
            "Buah" -> setActiveTab(tabBuah)
            "Pangan" -> setActiveTab(tabPangan)
            "Rempah" -> setActiveTab(tabRempah)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_PRODUCT_DETAIL && resultCode == Activity.RESULT_OK) {
            cartUpdated = data?.getBooleanExtra("CART_UPDATED", false) ?: false
        }
    }

    override fun finish() {
        if (cartUpdated) {
            val intent = Intent()
            intent.putExtra("CART_UPDATED", true)
            setResult(Activity.RESULT_OK, intent)
        }
        super.finish()
    }

    private fun createProductCard(product: Product): View {
        val view = LayoutInflater.from(this).inflate(R.layout.item_product_card, productGrid, false)
        view.findViewById<ImageView>(R.id.imgProduct).setImageResource(product.imageRes)
        view.findViewById<TextView>(R.id.txtProductName).text = product.name
        view.findViewById<TextView>(R.id.txtProductPrice).text = product.price
        view.findViewById<TextView>(R.id.txtRating).text = product.rating
        view.findViewById<TextView>(R.id.txtCity).text = product.city
        view.findViewById<TextView>(R.id.txtSold).text = "Terjual ${product.sold}"

        val params = GridLayout.LayoutParams()
        params.width = 0
        params.height = GridLayout.LayoutParams.WRAP_CONTENT
        params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
        params.setMargins(12, 12, 12, 12)
        view.layoutParams = params

        return view
    }

    private fun resetTabStyles() {
        val tabs = listOf(tabAll, tabSayuran, tabBuah, tabPangan, tabRempah)
        for (tab in tabs) {
            tab.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#F3F4F6"))
            tab.setTextColor(Color.parseColor("#6B7280"))
        }
    }

    private fun setActiveTab(tab: TextView) {
        tab.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#2DB008"))
        tab.setTextColor(Color.WHITE)
    }
}

package com.taniku

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class ProductDetailActivity : AppCompatActivity() {
    private var currentQty = 1
    private var itemPrice: Long = 0
    private var cartUpdated = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        val imgProductLarge = findViewById<ImageView>(R.id.imgProductLarge)
        val txtDetailName = findViewById<TextView>(R.id.txtDetailName)
        val txtDetailPrice = findViewById<TextView>(R.id.txtDetailPrice)
        val txtDetailRating = findViewById<TextView>(R.id.txtDetailRating)
        val txtDetailSold = findViewById<TextView>(R.id.txtDetailSold)
        val txtDetailDesc = findViewById<TextView>(R.id.txtDetailDesc)
        val txtDetailStock = findViewById<TextView>(R.id.txtDetailStock)
        val txtSellerName = findViewById<TextView>(R.id.txtSellerName)
        val imgSeller = findViewById<ImageView>(R.id.imgSeller)
        val txtSellerLocation = findViewById<TextView>(R.id.txtSellerLocation)
        val txtTotalPrice = findViewById<TextView>(R.id.txtTotalPrice)
        val txtQty = findViewById<TextView>(R.id.txtQty)

        // Ambil data dari Intent
        val name = intent.getStringExtra("PRODUCT_NAME") ?: "Produk"
        val priceStr = intent.getStringExtra("PRODUCT_PRICE") ?: "Rp 0"
        val imageRes = intent.getIntExtra("PRODUCT_IMAGE", R.drawable.tomat)
        val rating = intent.getStringExtra("PRODUCT_RATING") ?: "0.0"
        val sold = intent.getStringExtra("PRODUCT_SOLD") ?: "0"
        val reviews = intent.getStringExtra("PRODUCT_REVIEWS") ?: "0"
        val seller = intent.getStringExtra("PRODUCT_SELLER") ?: "Petani Lokal"
        val sellerImgRes = intent.getIntExtra("SELLER_IMAGE", R.drawable.ic_person)
        val location = intent.getStringExtra("PRODUCT_CITY") ?: "Indonesia"
        val stock = intent.getStringExtra("PRODUCT_STOCK") ?: "0"

        // Parsing Harga (Hanya ambil angka sebelum "/")
        val pricePart = if (priceStr.contains("/")) priceStr.split("/")[0] else priceStr
        itemPrice = pricePart.filter { it.isDigit() }.toLong()

        // Set data ke Views
        imgProductLarge.setImageResource(imageRes)
        txtDetailName.text = name
        txtDetailPrice.text = priceStr
        txtDetailRating.text = "$rating ($reviews ulasan)"
        txtDetailSold.text = "Terjual $sold"
        txtSellerName.text = seller
        imgSeller.setImageResource(sellerImgRes)
        txtSellerLocation.text = location
        txtDetailStock.text = "$stock kg"
        updateTotalPrice(txtTotalPrice)

        // Fungsi Share
        findViewById<ImageView>(R.id.btnShare).setOnClickListener {
            val shareText = "Cek produk ini di TaniKu: $name dengan harga $priceStr!"
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
            startActivity(Intent.createChooser(shareIntent, "Bagikan produk melalui"))
        }

        // Fungsi Keranjang (Header)
        findViewById<ImageView>(R.id.btnCartHeader).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        // Logika Tombol Kuantitas
        findViewById<ImageView>(R.id.btnRemoveQty).setOnClickListener {
            if (currentQty > 1) {
                currentQty--
                txtQty.text = currentQty.toString()
                updateTotalPrice(txtTotalPrice)
            }
        }

        findViewById<ImageView>(R.id.btnAddQty).setOnClickListener {
            currentQty++
            txtQty.text = currentQty.toString()
            updateTotalPrice(txtTotalPrice)
        }

        // Logika Tambah ke Keranjang
        findViewById<MaterialButton>(R.id.btnAddToCart).setOnClickListener {
            CartManager.addProduct(this, name, priceStr, imageRes, currentQty)
            Toast.makeText(this, "$name ditambahkan ke keranjang", Toast.LENGTH_SHORT).show()
            cartUpdated = true
        }

        findViewById<ImageView>(R.id.backButton).setOnClickListener { finish() }
    }

    override fun finish() {
        if (cartUpdated) {
            val intent = Intent()
            intent.putExtra("CART_UPDATED", true)
            setResult(Activity.RESULT_OK, intent)
        }
        super.finish()
    }

    private fun updateTotalPrice(view: TextView) {
        val total = itemPrice * currentQty
        // Perbaikan format: menghilangkan spasi setelah koma
        view.text = "Rp " + String.format("%,d", total).replace(",", ".")
    }
}

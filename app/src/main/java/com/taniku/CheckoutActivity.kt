package com.taniku

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.*

class CheckoutActivity : AppCompatActivity() {

    private lateinit var productListContainer: LinearLayout
    private lateinit var tvProductsCount: TextView
    private lateinit var txtSubtotalProducts: TextView
    private lateinit var txtDeliveryFeeCheckout: TextView
    private lateinit var txtTotalPaymentCheckout: TextView
    private lateinit var txtBottomTotalCheckout: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        // Initialize Views
        productListContainer = findViewById(R.id.productListContainer)
        tvProductsCount = findViewById(R.id.tvProductsCount)
        txtSubtotalProducts = findViewById(R.id.txtSubtotalProducts)
        txtDeliveryFeeCheckout = findViewById(R.id.txtDeliveryFeeCheckout)
        txtTotalPaymentCheckout = findViewById(R.id.txtTotalPaymentCheckout)
        txtBottomTotalCheckout = findViewById(R.id.txtBottomTotalCheckout)

        findViewById<ImageView>(R.id.backButton).setOnClickListener { finish() }

        findViewById<TextView>(R.id.btnPayNow).setOnClickListener {
            val items = CartManager.getCartItems()
            if (items.isEmpty()) {
                Toast.makeText(this, "Keranjang kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Ambil total pembayaran untuk dikirim ke halaman sukses
            val totalToPay = txtBottomTotalCheckout.text.toString()

            // Pindah ke halaman sukses
            val intent = Intent(this, SuccessPaymentActivity::class.java)
            intent.putExtra("TOTAL_AMOUNT", totalToPay)
            startActivity(intent)

            // Kosongkan keranjang setelah berhasil bayar
            CartManager.clearCart(this)
            finish()
        }

        renderProducts()
        updateSummary()
    }

    private fun renderProducts() {
        productListContainer.removeAllViews()
        val items = CartManager.getCartItems()

        tvProductsCount.text = "Produk Dibeli (${items.size})"

        val nf = NumberFormat.getNumberInstance(Locale("in", "ID"))

        for (item in items) {
            val itemView = LayoutInflater.from(this).inflate(R.layout.item_checkout_product, productListContainer, false)
            
            val img = itemView.findViewById<ImageView>(R.id.imgProduct)
            val name = itemView.findViewById<TextView>(R.id.txtProductName)
            val price = itemView.findViewById<TextView>(R.id.txtProductPrice)
            val qty = itemView.findViewById<TextView>(R.id.txtProductQty)
            val subtotal = itemView.findViewById<TextView>(R.id.txtProductSubtotal)

            img.setImageResource(item.imageRes)
            name.text = item.name
            price.text = "${item.priceString}"
            qty.text = "x${item.quantity}"
            subtotal.text = "Rp " + nf.format(item.priceLong * item.quantity).replace(",", ".")

            productListContainer.addView(itemView)
        }
    }

    private fun updateSummary() {
        val subtotal = CartManager.getTotalPrice()
        val deliveryFee = if (subtotal > 0) 10000L else 0L
        val total = subtotal + deliveryFee

        val nf = NumberFormat.getNumberInstance(Locale("in", "ID"))

        txtSubtotalProducts.text = "Rp " + nf.format(subtotal).replace(",", ".")
        txtDeliveryFeeCheckout.text = "Rp " + nf.format(deliveryFee).replace(",", ".")
        txtTotalPaymentCheckout.text = "Rp " + nf.format(total).replace(",", ".")
        txtBottomTotalCheckout.text = "Rp " + nf.format(total).replace(",", ".")
    }
}

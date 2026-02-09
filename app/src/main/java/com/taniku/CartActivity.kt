package com.taniku

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    private lateinit var cartContainer: LinearLayout
    private lateinit var txtSubtotalAmount: TextView
    private lateinit var txtDeliveryFee: TextView
    private lateinit var txtTotalAmount: TextView
    private lateinit var txtTotalBottom: TextView
    private lateinit var txtItemCountHeader: TextView
    private val TAG = "CartActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        // Initialize Views
        cartContainer = findViewById(R.id.cartContainer)
        txtSubtotalAmount = findViewById(R.id.txtSubtotalAmount)
        txtDeliveryFee = findViewById(R.id.txtDeliveryFee)
        txtTotalAmount = findViewById(R.id.txtTotalAmount)
        txtTotalBottom = findViewById(R.id.txtTotalBottom)
        txtItemCountHeader = findViewById(R.id.txtItemCountHeader)

        findViewById<ImageView>(R.id.backButton).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnCheckout).setOnClickListener {
            if (CartManager.getCartItems().isNotEmpty()) {
                // Open CheckoutActivity and let it display the current cart
                startActivity(Intent(this, CheckoutActivity::class.java))
            } else {
                Toast.makeText(this, "Keranjang Anda kosong", Toast.LENGTH_SHORT).show()
            }
        }

        // Load persisted cart
        CartManager.load(this)
        refreshCart()
    }

    override fun onResume() {
        super.onResume()
        CartManager.load(this)
        refreshCart()
    }

    private fun refreshCart() {
        cartContainer.removeAllViews()
        val items = CartManager.getCartItems()

        Log.d(TAG, "refreshCart: items.size=${items.size}")

        if (items.isEmpty()) {
            txtItemCountHeader.text = "0 item"
        } else {
            // show total quantity (sum of qty) rather than distinct items count
            txtItemCountHeader.text = "${CartManager.getCartItemCount()} item"
            for (item in items) {
                val itemView = LayoutInflater.from(this).inflate(R.layout.item_cart_card, cartContainer, false)

                itemView.findViewById<ImageView>(R.id.imgCartProduct).setImageResource(item.imageRes)
                itemView.findViewById<TextView>(R.id.txtCartName).text = item.name
                itemView.findViewById<TextView>(R.id.txtCartPrice).text = item.priceString
                itemView.findViewById<TextView>(R.id.txtCartQty).text = item.quantity.toString()
                itemView.findViewById<TextView>(R.id.txtCartSubtotal).text = "Rp " + String.format("%,d", item.priceLong * item.quantity).replace(",", ".")

                itemView.findViewById<ImageView>(R.id.btnDeleteCartItem).setOnClickListener {
                    CartManager.removeProduct(this, item.name)
                    refreshCart()
                }

                cartContainer.addView(itemView)
            }
        }
        updateSummary()
    }

    private fun updateSummary() {
        val subtotalValue = CartManager.getTotalPrice()
        val deliveryFee = if (subtotalValue > 0) 15000 else 0
        val totalValue = subtotalValue + deliveryFee

        txtSubtotalAmount.text = "Rp " + String.format("%,d", subtotalValue).replace(",", ".")
        txtDeliveryFee.text = "Rp " + String.format("%,d", deliveryFee).replace(",", ".")
        txtTotalAmount.text = "Rp " + String.format("%,d", totalValue).replace(",", ".")
        txtTotalBottom.text = "Rp " + String.format("%,d", totalValue).replace(",", ".")
    }
}

package com.taniku

import android.content.Context
import android.util.Log

object CartManager {
    data class CartItem(
        val name: String,
        val priceString: String,
        val priceLong: Long,
        var quantity: Int,
        val imageRes: Int
    )

    private val cartList = mutableListOf<CartItem>()
    private const val TAG = "CartManager"

    /**
     * Diubah untuk tidak memuat dari SharedPreferences.
     * Keranjang akan selalu kosong saat aplikasi pertama kali dijalankan.
     */
    fun load(context: Context) {
        Log.d(TAG, "load: Persistence disabled. Cart starts empty per session.")
    }

    /**
     * Diubah untuk tidak menyimpan ke SharedPreferences.
     */
    private fun save(context: Context) {
        Log.d(TAG, "save: Persistence disabled.")
    }

    // Public APIs
    fun getCartItems(): List<CartItem> = cartList

    fun addProduct(context: Context, name: String, priceString: String, imageRes: Int, qty: Int) {
        try {
            // Perbaikan: Ambil hanya bagian sebelum "/" untuk menghindari angka satuan (seperti 5kg) ikut terhitung
            val pricePart = if (priceString.contains("/")) priceString.split("/")[0] else priceString
            val digits = pricePart.filter { it.isDigit() }
            val cleanPrice = if (digits.isNotEmpty()) digits.toLong() else 0L

            val existingItem = cartList.find { it.name == name }
            if (existingItem != null) {
                existingItem.quantity += qty
            } else {
                cartList.add(CartItem(name, priceString, cleanPrice, qty, imageRes))
            }
            save(context)
        } catch (e: Exception) {
            Log.e(TAG, "addProduct: error", e)
        }
    }

    fun removeProduct(context: Context, name: String) {
        cartList.removeAll { it.name == name }
        save(context)
    }

    fun clearCart(context: Context) {
        cartList.clear()
        save(context)
    }

    fun getTotalPrice(): Long {
        return cartList.sumOf { it.priceLong * it.quantity }
    }

    fun getCartItemCount(): Int {
        return cartList.sumOf { it.quantity }
    }
}

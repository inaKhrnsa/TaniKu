package com.taniku

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class NotificationActivity : AppCompatActivity() {

    private lateinit var tabAll: TextView
    private lateinit var tabOrder: TextView
    private lateinit var tabPromo: TextView
    private lateinit var tabInfo: TextView

    private lateinit var cardOrder1: CardView
    private lateinit var cardOrder2: CardView
    private lateinit var cardOrder3: CardView
    private lateinit var cardPromo1: CardView
    private lateinit var cardPromo2: CardView
    private lateinit var cardInfo1: CardView
    private lateinit var cardInfo2: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notification)

        // Initialize Tabs
        tabAll = findViewById(R.id.tabAll)
        tabOrder = findViewById(R.id.tabOrder)
        tabPromo = findViewById(R.id.tabPromo)
        tabInfo = findViewById(R.id.tabInfo)

        // Initialize Cards
        cardOrder1 = findViewById(R.id.cardOrder1)
        cardOrder2 = findViewById(R.id.cardOrder2)
        cardOrder3 = findViewById(R.id.cardOrder3)
        cardPromo1 = findViewById(R.id.cardPromo1)
        cardPromo2 = findViewById(R.id.cardPromo2)
        cardInfo1 = findViewById(R.id.cardInfo1)
        cardInfo2 = findViewById(R.id.cardInfo2)

        findViewById<ImageView>(R.id.backButton).setOnClickListener {
            finish()
        }

        // Set Tab Click Listeners
        tabAll.setOnClickListener { filterNotifications("Semua") }
        tabOrder.setOnClickListener { filterNotifications("Pesanan") }
        tabPromo.setOnClickListener { filterNotifications("Promo") }
        tabInfo.setOnClickListener { filterNotifications("Info") }
    }

    private fun filterNotifications(category: String) {
        resetTabStyles()

        // Hide all notifications
        val allCards = listOf(cardOrder1, cardOrder2, cardOrder3, cardPromo1, cardPromo2, cardInfo1, cardInfo2)
        allCards.forEach { it.visibility = View.GONE }

        when (category) {
            "Semua" -> {
                setActiveTab(tabAll)
                cardOrder1.visibility = View.VISIBLE
                cardPromo1.visibility = View.VISIBLE
                cardOrder2.visibility = View.VISIBLE
                cardInfo1.visibility = View.VISIBLE
            }
            "Pesanan" -> {
                setActiveTab(tabOrder)
                cardOrder1.visibility = View.VISIBLE
                cardOrder2.visibility = View.VISIBLE
                cardOrder3.visibility = View.VISIBLE
            }
            "Promo" -> {
                setActiveTab(tabPromo)
                cardPromo1.visibility = View.VISIBLE
                cardPromo2.visibility = View.VISIBLE
            }
            "Info" -> {
                setActiveTab(tabInfo)
                cardInfo1.visibility = View.VISIBLE
                cardInfo2.visibility = View.VISIBLE
            }
        }
    }

    private fun resetTabStyles() {
        val tabs = listOf(tabAll, tabOrder, tabPromo, tabInfo)
        for (tab in tabs) {
            tab.backgroundTintList = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#F3F4F6"))
            tab.setTextColor(android.graphics.Color.parseColor("#6B7280"))
        }
    }

    private fun setActiveTab(tab: TextView) {
        tab.backgroundTintList = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#2DB008"))
        tab.setTextColor(android.graphics.Color.WHITE)
    }
}

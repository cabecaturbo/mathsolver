package com.india.math.billing

import android.content.Context
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.PurchasesUpdatedListener

class BillingClientManager(private val context: Context) {
    private val purchasesUpdatedListener = PurchasesUpdatedListener { _, _ -> }
    val billingClient: BillingClient = BillingClient.newBuilder(context)
        .enablePendingPurchases()
        .setListener(purchasesUpdatedListener)
        .build()

    fun startConnection(listener: BillingClientStateListener) {
        billingClient.startConnection(listener)
    }
}



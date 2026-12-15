package com.lushlie.dukaflow.data

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.mutableStateListOf
import androidx.navigation.NavController
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.lushlie.dukaflow.models.Order
import com.lushlie.dukaflow.navigation.ROUTE_VIEW_ORDER

class OrderViewModel(var navController: NavController, var context: Context) {

    private val mAuth: FirebaseAuth? by lazy {
        try {
            if (FirebaseApp.getApps(context).isNotEmpty()) {
                FirebaseAuth.getInstance()
            } else {
                null
            }
        } catch (t: Throwable) {
            null
        }
    }

    fun uploadOrder(productName: String, quantity: Int, price: Double, address: String) {
        val auth = mAuth
        val uid = auth?.currentUser?.uid ?: "preview_user"

        try {
            if (FirebaseApp.getApps(context).isEmpty()) return

            val orderId = FirebaseDatabase.getInstance().reference.push().key ?: System.currentTimeMillis().toString()

            val order = Order(
                orderId = orderId,
                userId = uid,
                productName = productName,
                quantity = quantity,
                price = price,
                address = address,
                status = "Pending"
            )

            val orderRef = FirebaseDatabase.getInstance().getReference("Orders/$orderId")

            orderRef.setValue(order).addOnCompleteListener {
                if (it.isSuccessful) {
                    Toast.makeText(context, "Order Uploaded Successfully", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_VIEW_ORDER)
                } else {
                    Toast.makeText(context, "Failed: ${it.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
        } catch (e: Exception) {
            Toast.makeText(context, "Error uploading order", Toast.LENGTH_SHORT).show()
        }
    }

    // Fetch Order
    var ordersList = mutableStateListOf<Order>()

    fun fetchOrders() {
        try {
            if (FirebaseApp.getApps(context).isEmpty()) return

            val dbRef = FirebaseDatabase.getInstance().getReference("Orders")

            dbRef.get().addOnSuccessListener { snapshot ->
                ordersList.clear()

                for (orderSnap in snapshot.children) {
                    val order = orderSnap.getValue(Order::class.java)
                    if (order != null) {
                        ordersList.add(order)
                    }
                }
            }
        } catch (e: Exception) {
            // Safe for Compose Preview environment
        }
    }
}

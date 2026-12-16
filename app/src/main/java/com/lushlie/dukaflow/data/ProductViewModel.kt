package com.lushlie.dukaflow.data

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.lushlie.dukaflow.models.Product
import com.lushlie.dukaflow.navigation.ROUTE_VIEW_PRODUCTS
import com.lushlie.dukaflow.network.CloudinaryClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.io.FileOutputStream

class ProductViewModel : ViewModel() {

    private val cloudinaryUrl = "https://api.cloudinary.com/v1_1/ft9k7zba/image/upload"
    private val uploadPreset = "Dukaflow"

    val products = mutableStateListOf<Product>()

    fun fetchProducts(context: Context) {
        val dbRef = FirebaseDatabase.getInstance().getReference("Products")

        dbRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                products.clear()
                for (productSnap in snapshot.children) {
                    val product = productSnap.getValue(Product::class.java)
                    if (product != null) {
                        product.id = productSnap.key
                        products.add(product)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    fun uploadProduct(
        imageUri: Uri?,
        name: String,
        category: String,
        brand: String,
        price: String,
        description: String,
        context: Context,
        navController: NavController
    ) {
        if (name.isBlank() || price.isBlank()) {
            Toast.makeText(context, "Please enter product name and price", Toast.LENGTH_SHORT).show()
            return
        }

        viewModelScope.launch(Dispatchers.IO) {
            var imageUrl = ""

            if (imageUri != null) {
                imageUrl = uploadImageToCloudinary(context, imageUri) ?: ""
            }

            val productId = FirebaseDatabase.getInstance().reference.push().key ?: System.currentTimeMillis().toString()

            val product = Product(
                id = productId,
                name = name,
                category = category,
                brand = brand,
                price = price,
                description = description,
                imageUrl = imageUrl
            )

            val productRef = FirebaseDatabase.getInstance().getReference("Products/$productId")
            productRef.setValue(product).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "Product Saved Successfully", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_VIEW_PRODUCTS)
                } else {
                    Toast.makeText(context, "Failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    fun updateProduct(
        productId: String,
        imageUri: Uri?,
        name: String,
        category: String,
        brand: String,
        price: String,
        description: String,
        context: Context,
        navController: NavController
    ) {
        if (name.isBlank() || price.isBlank()) {
            Toast.makeText(context, "Please enter product name and price", Toast.LENGTH_SHORT).show()
            return
        }

        viewModelScope.launch(Dispatchers.IO) {
            val productRef = FirebaseDatabase.getInstance().getReference("Products/$productId")

            val updateMap = mutableMapOf<String, Any?>(
                "name" to name,
                "category" to category,
                "brand" to brand,
                "price" to price,
                "description" to description
            )

            if (imageUri != null) {
                val imageUrl = uploadImageToCloudinary(context, imageUri)
                if (imageUrl != null) {
                    updateMap["imageUrl"] = imageUrl
                }
            }

            productRef.updateChildren(updateMap).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "Product Updated Successfully", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_VIEW_PRODUCTS)
                } else {
                    Toast.makeText(context, "Failed to update: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    fun deleteProduct(productId: String, context: Context) {
        val productRef = FirebaseDatabase.getInstance().getReference("Products/$productId")
        productRef.removeValue().addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(context, "Product Deleted Successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Delete Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private suspend fun uploadImageToCloudinary(context: Context, uri: Uri): String? {
        return try {
            val file = getFileFromUri(context, uri) ?: return null
            val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
            val body = MultipartBody.Part.createFormData("file", file.name, requestFile)
            val preset = "dukaflow".toRequestBody("text/plain".toMediaTypeOrNull())

            val response = CloudinaryClient.api.uploadImage(body, preset)
            if (response.isSuccessful) {
                response.body()?.secure_url ?: response.body()?.url
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun getFileFromUri(context: Context, uri: Uri): File? {
        val inputStream = context.contentResolver.openInputStream(uri) ?: return null
        val file = File(context.cacheDir, "temp_image_${System.currentTimeMillis()}.jpg")
        val outputStream = FileOutputStream(file)
        inputStream.use { input ->
            outputStream.use { output ->
                input.copyTo(output)
            }
        }
        return file
    }
}

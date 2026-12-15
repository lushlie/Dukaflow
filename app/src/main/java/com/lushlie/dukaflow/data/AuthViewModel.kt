package com.lushlie.dukaflow.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavController
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.lushlie.dukaflow.models.User
import com.lushlie.dukaflow.navigation.ROUTE_ADD_PRODUCT
import com.lushlie.dukaflow.navigation.ROUTE_HOME1
import com.lushlie.dukaflow.navigation.ROUTE_LOGIN
import com.lushlie.dukaflow.navigation.ROUTE_REGISTRATION

class AuthViewModel(var navController: NavController, var context: Context) {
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

    // Register user
    fun signup(username: String, email: String, password: String, confirmpassword: String) {
        val auth = mAuth ?: return
        if (email.isBlank() || password.isBlank() || confirmpassword.isBlank()) {
            Toast.makeText(context, "Email and password cannot be blank", Toast.LENGTH_LONG).show()
        } else if (password != confirmpassword) {
            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_LONG).show()
        } else {
            auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val uid = auth.currentUser!!.uid
                    val role = "user"

                    val userdata = User(
                        username = username,
                        email = email,
                        password = password,
                        uid = uid,
                        role = role
                    )

                    val regRef = FirebaseDatabase.getInstance().getReference("Users/$uid")
                    regRef.setValue(userdata).addOnCompleteListener { result ->
                        if (result.isSuccessful) {
                            Toast.makeText(context, "Registered Successfully", Toast.LENGTH_LONG).show()
                            navController.navigate(ROUTE_LOGIN) {
                                popUpTo(ROUTE_REGISTRATION) { inclusive = true }
                            }
                        } else {
                            Toast.makeText(context, "Failed: ${result.exception?.message}", Toast.LENGTH_LONG).show()
                        }
                    }
                } else {
                    Toast.makeText(context, "Registration Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    // Login user
    fun login(email: String, password: String) {
        val auth = mAuth ?: return
        if (email.isBlank() || password.isBlank()) {
            Toast.makeText(context, "Email and password cannot be blank", Toast.LENGTH_LONG).show()
        } else {
            auth.signInWithEmailAndPassword(email, password).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val uid = auth.currentUser!!.uid
                    val userRef = FirebaseDatabase.getInstance().getReference("Users/$uid")

                    userRef.get().addOnSuccessListener { snapshot ->
                        val role = snapshot.child("role").value?.toString() ?: "user"
                        Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()

                        val destination = if (role == "admin") ROUTE_ADD_PRODUCT else ROUTE_HOME1
                        navController.navigate(destination) {
                            popUpTo(ROUTE_LOGIN) { inclusive = true }
                        }
                    }.addOnFailureListener {
                        Toast.makeText(context, "Login successful, defaulting to Home", Toast.LENGTH_SHORT).show()
                        navController.navigate(ROUTE_HOME1) {
                            popUpTo(ROUTE_LOGIN) { inclusive = true }
                        }
                    }
                } else {
                    Toast.makeText(context, "Login Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    fun logout() {
        mAuth?.signOut()
        navController.navigate(ROUTE_LOGIN) {
            popUpTo(0) { inclusive = true }
        }
    }

    fun isLoggedIn(): Boolean = mAuth?.currentUser != null
}

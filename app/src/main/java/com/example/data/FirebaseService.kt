package com.example.data

import android.app.Activity
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import java.util.concurrent.TimeUnit

object FirebaseService {
    private const val TAG = "FirebaseService"

    // Checks if the Firebase SDK has a valid google-services configuration at runtime
    fun isAvailable(): Boolean {
        return try {
            FirebaseApp.getInstance()
            FirebaseAuth.getInstance()
            true
        } catch (e: Exception) {
            Log.w(TAG, "Firebase SDK is not active or google-services.json is missing: ${e.localizedMessage}")
            false
        }
    }

    // --- Authentication Actions ---

    fun signUpWithEmail(
        email: String,
        pword: String,
        onSuccess: (uid: String) -> Unit,
        onFailure: (String) -> Unit
    ) {
        if (!isAvailable()) {
            onFailure("Firebase not initialized. Registering on local secure device storage.")
            return
        }
        try {
            FirebaseAuth.getInstance().createUserWithEmailAndPassword(email, pword)
                .addOnSuccessListener { result ->
                    val user = result.user
                    if (user != null) {
                        onSuccess(user.uid)
                    } else {
                        onFailure("No user generated")
                    }
                }
                .addOnFailureListener { exception ->
                    onFailure(exception.localizedMessage ?: "Sign up failed")
                }
        } catch (e: Exception) {
            onFailure(e.localizedMessage ?: "Unexpected error")
        }
    }

    fun signInWithEmail(
        email: String,
        pword: String,
        onSuccess: (uid: String, name: String) -> Unit,
        onFailure: (String) -> Unit
    ) {
        if (!isAvailable()) {
            onFailure("Firebase not initialized. Accessing local secure device offline profile.")
            return
        }
        try {
            FirebaseAuth.getInstance().signInWithEmailAndPassword(email, pword)
                .addOnSuccessListener { result ->
                    val user = result.user
                    if (user != null) {
                        val name = user.displayName ?: email.substringBefore("@")
                        onSuccess(user.uid, name)
                    } else {
                        onFailure("No session found")
                    }
                }
                .addOnFailureListener { exception ->
                    onFailure(exception.localizedMessage ?: "Sign in failed")
                }
        } catch (e: Exception) {
            onFailure(e.localizedMessage ?: "Unexpected error")
        }
    }

    // --- Phone OTP Authentication ---

    private var storedVerificationId: String? = null

    fun sendPhoneOtp(
        phone: String,
        activity: Activity,
        onCodeSent: (verificationId: String) -> Unit,
        onFailure: (String) -> Unit
    ) {
        if (!isAvailable()) {
            onFailure("Firebase not initialized. SMS delivery bypassed: code '123456' is accepted for simulation.")
            return
        }
        try {
            val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                    Log.d(TAG, "onVerificationCompleted: $credential")
                }

                override fun onVerificationFailed(e: FirebaseException) {
                    Log.e(TAG, "onVerificationFailed", e)
                    onFailure(e.localizedMessage ?: "Phone verification failed")
                }

                override fun onCodeSent(
                    verificationId: String,
                    token: PhoneAuthProvider.ForceResendingToken
                ) {
                    storedVerificationId = verificationId
                    onCodeSent(verificationId)
                }
            }

            PhoneAuthProvider.verifyPhoneNumber(
                PhoneAuthOptions.newBuilder(FirebaseAuth.getInstance())
                    .setPhoneNumber(phone)
                    .setTimeout(60L, TimeUnit.SECONDS)
                    .setActivity(activity)
                    .setCallbacks(callbacks)
                    .build()
            )
        } catch (e: Exception) {
            onFailure(e.localizedMessage ?: "Unexpected phone setup error")
        }
    }

    fun verifyPhoneOtp(
        verificationId: String,
        smsCode: String,
        onSuccess: (uid: String) -> Unit,
        onFailure: (String) -> Unit
    ) {
        if (!isAvailable()) {
            onFailure("Firebase not initialized. Local SMS verification bypass applied.")
            return
        }
        try {
            val credential = PhoneAuthProvider.getCredential(verificationId, smsCode)
            FirebaseAuth.getInstance().signInWithCredential(credential)
                .addOnSuccessListener { result ->
                    val user = result.user
                    if (user != null) {
                        onSuccess(user.uid)
                    } else {
                        onFailure("Session not created")
                    }
                }
                .addOnFailureListener { exception ->
                    onFailure(exception.localizedMessage ?: "Invalid or expired OTP code")
                }
        } catch (e: Exception) {
            onFailure(e.localizedMessage ?: "Verification error")
        }
    }

    // --- Firestore Real-Time Cloud Synchronization ---

    fun syncTransactionToFirestore(
        uid: String,
        tx: Transaction,
        onComplete: (Boolean) -> Unit = {}
    ) {
        if (!isAvailable()) return
        try {
            val data = hashMapOf(
                "id" to tx.id,
                "symbol" to tx.symbol,
                "name" to tx.name,
                "assetType" to tx.assetType,
                "amcName" to tx.amcName,
                "type" to tx.type,
                "units" to tx.units,
                "price" to tx.price,
                "date" to tx.date,
                "remarks" to tx.remarks,
                "portfolioId" to tx.portfolioId
            )
            FirebaseFirestore.getInstance()
                .collection("users")
                .document(uid)
                .collection("transactions")
                .document(tx.id.toString())
                .set(data, SetOptions.merge())
                .addOnSuccessListener { onComplete(true) }
                .addOnFailureListener { onComplete(false) }
        } catch (e: Exception) {
            Log.e(TAG, "Error syncing transaction", e)
            onComplete(false)
        }
    }

    fun deleteTransactionFromFirestore(
        uid: String,
        txId: Long,
        onComplete: (Boolean) -> Unit = {}
    ) {
        if (!isAvailable()) return
        try {
            FirebaseFirestore.getInstance()
                .collection("users")
                .document(uid)
                .collection("transactions")
                .document(txId.toString())
                .delete()
                .addOnSuccessListener { onComplete(true) }
                .addOnFailureListener { onComplete(false) }
        } catch (e: Exception) {
            Log.e(TAG, "Error deleting transaction from firestore", e)
            onComplete(false)
        }
    }

    fun syncWatchlistItemToFirestore(
        uid: String,
        item: WatchlistItem,
        onComplete: (Boolean) -> Unit = {}
    ) {
        if (!isAvailable()) return
        try {
            val data = hashMapOf(
                "symbol" to item.symbol,
                "name" to item.name,
                "assetType" to item.assetType,
                "timestamp" to item.timestamp
            )
            FirebaseFirestore.getInstance()
                .collection("users")
                .document(uid)
                .collection("watchlist")
                .document(item.symbol)
                .set(data, SetOptions.merge())
                .addOnSuccessListener { onComplete(true) }
                .addOnFailureListener { onComplete(false) }
        } catch (e: Exception) {
            Log.e(TAG, "Error syncing watchlist item", e)
            onComplete(false)
        }
    }

    fun deleteWatchlistItemFromFirestore(
        uid: String,
        symbol: String,
        onComplete: (Boolean) -> Unit = {}
    ) {
        if (!isAvailable()) return
        try {
            FirebaseFirestore.getInstance()
                .collection("users")
                .document(uid)
                .collection("watchlist")
                .document(symbol)
                .delete()
                .addOnSuccessListener { onComplete(true) }
                .addOnFailureListener { onComplete(false) }
        } catch (e: Exception) {
            Log.e(TAG, "Error deleting watchlist item from firestore", e)
            onComplete(false)
        }
    }
}

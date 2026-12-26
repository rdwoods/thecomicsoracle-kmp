package com.rwoods.thecomicsoracle.android

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.appcheck.appCheck
import com.rwoods.thecomicsoracle.data.remote.AppCheckTokenProvider
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

class FirebaseAppCheckTokenProvider : AppCheckTokenProvider {
    override suspend fun getToken(): String? = suspendCancellableCoroutine { continuation ->
        Firebase.appCheck.getAppCheckToken(false)
            .addOnSuccessListener { result ->
                if (continuation.isActive) {
                    continuation.resume(result.token)
                }
            }
            .addOnFailureListener { e ->
                Log.w(TAG, "Failed to retrieve Firebase App Check token", e)
                if (continuation.isActive) {
                    continuation.resume(null)
                }
            }
    }

    private companion object {
        const val TAG = "FirebaseAppCheck"
    }
}

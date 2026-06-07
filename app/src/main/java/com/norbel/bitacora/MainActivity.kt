package com.norbel.bitacora

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.messaging.FirebaseMessaging

class MainActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "MainActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvToken = findViewById<TextView>(R.id.tvToken)

        FirebaseMessaging.getInstance().token
            .addOnCompleteListener { task ->
                if (!task.isSuccessful) {
                    Log.w(TAG, "No se pudo obtener token", task.exception)
                    return@addOnCompleteListener
                }
                val token = task.result
                Log.d(TAG, "Token FCM: $token")
                tvToken.text = "Token:\n$token"
            }
    }
}
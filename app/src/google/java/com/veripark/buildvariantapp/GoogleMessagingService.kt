package com.veripark.buildvariantapp

import android.util.Log
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class GoogleMessagingService : FirebaseMessagingService() {
    /** The Firebase installation ID is the address of this phone. A real app sends it to its server here. */
    override fun onRegistered(installationId: String) {
        if (BuildConfig.DEBUG) Log.d("Messages", "Installation ID: $installationId")
    }

    override fun onMessageReceived(message: RemoteMessage) {
        message.notification?.let { showNotification(it.title, it.body) }
    }
}

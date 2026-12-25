package com.veripark.buildvariantapp

import com.huawei.hms.push.HmsMessageService
import com.huawei.hms.push.RemoteMessage

class HuaweiMessagingService : HmsMessageService() {
    /** A real app sends the new token to its server here. */
    override fun onNewToken(token: String?) = Unit

    override fun onMessageReceived(message: RemoteMessage) {
        message.notification?.let { showNotification(it.title, it.body) }
    }
}

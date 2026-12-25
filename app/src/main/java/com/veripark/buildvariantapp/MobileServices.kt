package com.veripark.buildvariantapp

import android.content.Context
import androidx.fragment.app.Fragment

/**
 * What the app needs from Google or Huawei. Each flavor has an object named Services that implements it,
 * in src/google and in src/huawei, so the code in src/main never mentions either of them.
 */
interface MobileServices {
    val mapName: String

    /** The name of the missing key in local.properties, or null. */
    val missingKey: String?

    fun newMapFragment(context: Context): Fragment

    fun showPlace(map: Fragment, place: Place)

    /** Registers this phone, so a server can send messages to it. */
    fun registerForMessages(context: Context)
}

data class Place(val name: String, val latitude: Double, val longitude: Double)

package com.veripark.buildvariantapp

import android.content.Context
import android.util.Log
import androidx.fragment.app.Fragment
import com.huawei.hms.aaid.HmsInstanceId
import com.huawei.hms.common.ApiException
import com.huawei.hms.maps.CameraUpdateFactory
import com.huawei.hms.maps.MapsInitializer
import com.huawei.hms.maps.SupportMapFragment
import com.huawei.hms.maps.model.LatLng
import com.huawei.hms.maps.model.MarkerOptions
import kotlin.concurrent.thread

object Services : MobileServices {
    override val mapName = "Huawei Map Kit"
    override val missingKey = "HUAWEI_API_KEY".takeIf { BuildConfig.MAPS_KEY.isEmpty() }

    override fun newMapFragment(context: Context): Fragment {
        MapsInitializer.setApiKey(BuildConfig.MAPS_KEY)
        MapsInitializer.initialize(context)
        return SupportMapFragment.newInstance()
    }

    override fun showPlace(map: Fragment, place: Place) {
        (map as SupportMapFragment).getMapAsync {
            val position = LatLng(place.latitude, place.longitude)
            it.addMarker(MarkerOptions().position(position).title(place.name))
            it.moveCamera(CameraUpdateFactory.newLatLngZoom(position, 12f))
        }
    }

    override fun registerForMessages(context: Context) {
        if (BuildConfig.APP_ID.isEmpty()) return
        val appContext = context.applicationContext
        // getToken waits for the network. On some phones it returns nothing, and onNewToken gets the token.
        thread {
            try {
                val token = HmsInstanceId.getInstance(appContext).getToken(BuildConfig.APP_ID, "HCM")
                if (BuildConfig.DEBUG) Log.d("Messages", "Token: $token")
            } catch (e: ApiException) {
                Log.w("Messages", "No token", e)
            }
        }
    }
}

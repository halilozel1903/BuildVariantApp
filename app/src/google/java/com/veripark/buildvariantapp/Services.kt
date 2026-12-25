package com.veripark.buildvariantapp

import android.content.Context
import androidx.fragment.app.Fragment
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.firebase.FirebaseApp
import com.google.firebase.messaging.FirebaseMessaging

object Services : MobileServices {
    override val mapName = "Google Maps"
    override val missingKey = "GOOGLE_MAPS_KEY".takeIf { BuildConfig.MAPS_KEY.isEmpty() }

    override fun newMapFragment(context: Context): Fragment = SupportMapFragment.newInstance()

    override fun showPlace(map: Fragment, place: Place) {
        (map as SupportMapFragment).getMapAsync {
            val position = LatLng(place.latitude, place.longitude)
            it.addMarker(MarkerOptions().position(position).title(place.name))
            it.moveCamera(CameraUpdateFactory.newLatLngZoom(position, 12f))
        }
    }

    override fun registerForMessages(context: Context) {
        // There is no Firebase app when google-services.json is missing.
        if (FirebaseApp.getApps(context).isEmpty()) return
        // The answer arrives in GoogleMessagingService.onRegistered.
        FirebaseMessaging.getInstance().register()
    }
}

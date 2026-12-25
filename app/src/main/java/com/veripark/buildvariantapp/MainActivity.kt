package com.veripark.buildvariantapp

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.view.updatePadding
import com.veripark.buildvariantapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val requestNotifications = registerForActivityResult(ActivityResultContracts.RequestPermission()) {}

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.updatePadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        binding.provider.text = Services.mapName
        val missingKey = Services.missingKey
        binding.missingKey.isVisible = missingKey != null
        if (missingKey != null) {
            binding.missingKey.text = getString(R.string.missing_key, missingKey)
        } else {
            showMap()
        }

        Services.registerForMessages(this)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && savedInstanceState == null) {
            requestNotifications.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    private fun showMap() {
        // After a rotation, the fragment is already there.
        val map = supportFragmentManager.findFragmentById(R.id.map)
            ?: Services.newMapFragment(this).also {
                supportFragmentManager.beginTransaction().add(R.id.map, it).commitNow()
            }
        Services.showPlace(map, Place(getString(R.string.place), latitude = 41.0370, longitude = 28.9850))
    }
}

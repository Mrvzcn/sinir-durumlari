package com.ornek.sinir

import android.app.Service
import android.content.Context
import android.content.Intent
import android.location.LocationListener
import android.location.LocationManager
import android.os.IBinder

// Dosya adında "Navigasyon" geçtiği için motor bunu bilinçli olabilir sayar (şüpheli).
class NavigasyonServisi : Service() {
    private val listener = LocationListener { }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val lm = getSystemService(Context.LOCATION_SERVICE) as LocationManager
        lm.requestLocationUpdates(LocationManager.GPS_PROVIDER, 1000L, 1f, listener)
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null
}

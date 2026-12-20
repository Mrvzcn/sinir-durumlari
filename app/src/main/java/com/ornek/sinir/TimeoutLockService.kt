package com.ornek.sinir

import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.IBinder
import android.os.PowerManager

// acquire(zamanAsimi): kilit en geç 10 dk sonra kendiliğinden düşer ama release() hiç yok
class TimeoutLockService : Service() {
    private var lock: PowerManager.WakeLock? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val pm = getSystemService(Context.POWER_SERVICE) as PowerManager
        lock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "Sinir:zamanasimi")
        lock?.acquire(10 * 60 * 1000L)
        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null
}

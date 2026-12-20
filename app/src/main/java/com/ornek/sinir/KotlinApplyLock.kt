package com.ornek.sinir

import android.content.Context
import android.os.PowerManager

// Motorun bilinen sınırı: newWakeLock(...).apply { acquire() } kalıbı izlenmiyor.
// Bu kilit hiç bırakılmıyor ama motor şimdilik YAKALAMAZ (beklenen kaçırma).
class KotlinApplyLock(private val context: Context) {
    fun start() {
        val pm = context.getSystemService(Context.POWER_SERVICE) as PowerManager
        pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "Sinir:apply").apply {
            acquire()
        }
    }
}

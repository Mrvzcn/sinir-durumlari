package com.ornek.sinir;

import android.content.Context;
import android.os.PowerManager;

// Kilit dışarıya açık (public) alanda; kapatma başka sınıfta (LockReleaser) olabilir
public class SharedLockHolder {
    public PowerManager.WakeLock lock;

    public void begin(Context context) {
        PowerManager pm = (PowerManager) context.getSystemService(Context.POWER_SERVICE);
        lock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "Sinir:paylasilan");
        lock.acquire();
    }
}

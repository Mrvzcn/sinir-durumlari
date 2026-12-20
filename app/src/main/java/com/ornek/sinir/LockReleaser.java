package com.ornek.sinir;

public class LockReleaser {
    public void finish(SharedLockHolder holder) {
        if (holder.lock != null && holder.lock.isHeld()) {
            holder.lock.release();
        }
    }
}

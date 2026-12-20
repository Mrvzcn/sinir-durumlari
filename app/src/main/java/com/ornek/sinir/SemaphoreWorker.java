package com.ornek.sinir;

import java.util.concurrent.Semaphore;

// WakeLock ile ilgisi yok: acquire() burada Semaphore'a ait. Uyarı ÇIKMAMALI.
public class SemaphoreWorker {
    private final Semaphore slots = new Semaphore(3);

    public void runJob(Runnable job) throws InterruptedException {
        slots.acquire();
        job.run();
    }
}

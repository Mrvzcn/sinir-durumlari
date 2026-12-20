# sinir-durumlari
Motorun zor ve sınırda kalan durumları. Hepsi **bilinçli** hazırlandı, her birinin beklenen sonucu farklı.

| Dosya | Durum | Beklenen sonuç |
|---|---|---|
| `TimeoutLockService.kt` | `acquire(10 dk)`, `release()` yok | WakeLock, `WakeLockNotReleased`, **önem düşük (low)**, kesin |
| `SharedLockHolder.java` | Kilit `public` alanda, bırakma başka sınıfta | WakeLock, `WakeLockNotReleased`, **şüpheli (suspicious)**, önem orta |
| `LockReleaser.java` | Kilidi başka dosyadan alıp bırakıyor | **Bulgu yok** |
| `KotlinApplyLock.kt` | `newWakeLock(...).apply { acquire() }`, hiç bırakılmıyor | **Bulgu yok (kaçırma).** Motorun bilinen sınırı, raporda yazılı. |
| `SemaphoreWorker.java` | `Semaphore.acquire()` | **Bulgu yok** (WakeLock değil) |
| `NavigasyonServisi.kt` | Konum açık, dosya adı "Navigasyon" | Konum, **şüpheli**, önem orta |
| `AdimSayarActivity.java` | `TYPE_STEP_COUNTER`, kapatılmıyor | Sensör, **şüpheli**, önem orta |

**Toplam beklenen: 4 bulgu** (1 kesin-düşük, 3 şüpheli). `KotlinApplyLock.kt` gerçek bir sızıntı olduğu halde
bulunmaz; bu bir test hatası değil, bilinen yakalama sınırıdır.

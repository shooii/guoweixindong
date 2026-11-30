package defpackage;

import android.content.Context;
import android.os.PowerManager;
import android.os.PowerManager$WakeLock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ne5$a {
    public final Context a;
    public PowerManager$WakeLock b;

    public ne5$a(Context context) {
        this.a = context;
    }

    public static /* synthetic */ void a(ne5$a ne5_a, AtomicBoolean atomicBoolean) {
        ne5_a.e(atomicBoolean);
    }

    public static /* synthetic */ void b(ne5$a ne5_a, boolean z, boolean z2) {
        ne5_a.f(z, z2);
    }

    public static /* synthetic */ void c(ne5$a ne5_a, AtomicBoolean atomicBoolean) {
        ne5_a.d(atomicBoolean);
    }

    public final void d(AtomicBoolean atomicBoolean) {
        if (atomicBoolean.get()) {
            new Thread(new me5(this, atomicBoolean), "ExoPlayer:WakeLockManager").start();
        }
    }

    public final synchronized void e(AtomicBoolean atomicBoolean) {
        PowerManager$WakeLock powerManager$WakeLock;
        if (atomicBoolean.get() && (powerManager$WakeLock = this.b) != null) {
            powerManager$WakeLock.release();
        }
    }

    public final synchronized void f(boolean z, boolean z2) {
        if (z) {
            if (this.b == null) {
                if (this.a.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    nn2.h("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) this.a.getSystemService("power");
                if (powerManager == null) {
                    nn2.h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager$WakeLock powerManager$WakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.b = powerManager$WakeLockNewWakeLock;
                    powerManager$WakeLockNewWakeLock.setReferenceCounted(false);
                }
            }
        }
        if (this.b == null) {
            return;
        }
        boolean zD = ne5.d(z, z2);
        PowerManager$WakeLock powerManager$WakeLock = this.b;
        if (zD) {
            powerManager$WakeLock.acquire();
        } else {
            powerManager$WakeLock.release();
        }
    }
}

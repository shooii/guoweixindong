package defpackage;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiManager$WifiLock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zg5$a {
    public final Context a;
    public WifiManager$WifiLock b;

    public zg5$a(Context context) {
        this.a = context;
    }

    public static /* synthetic */ void a(zg5$a zg5_a, AtomicBoolean atomicBoolean) {
        zg5_a.d(atomicBoolean);
    }

    public static /* synthetic */ void b(zg5$a zg5_a, AtomicBoolean atomicBoolean) {
        zg5_a.c(atomicBoolean);
    }

    public final void c(AtomicBoolean atomicBoolean) {
        if (atomicBoolean.get()) {
            new Thread(new yg5(this, atomicBoolean), "ExoPlayer:WifiLockManager").start();
        }
    }

    public final synchronized void d(AtomicBoolean atomicBoolean) {
        WifiManager$WifiLock wifiManager$WifiLock;
        if (atomicBoolean.get() && (wifiManager$WifiLock = this.b) != null) {
            wifiManager$WifiLock.release();
        }
    }

    public void e(boolean z, boolean z2) {
        if (z && this.b == null) {
            if (this.a.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                nn2.h("WifiLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                return;
            }
            WifiManager wifiManager = (WifiManager) this.a.getApplicationContext().getSystemService("wifi");
            if (wifiManager == null) {
                nn2.h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager$WifiLock wifiManager$WifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.b = wifiManager$WifiLockCreateWifiLock;
                wifiManager$WifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        if (this.b == null) {
            return;
        }
        boolean zD = zg5.d(z, z2);
        WifiManager$WifiLock wifiManager$WifiLock = this.b;
        if (zD) {
            wifiManager$WifiLock.acquire();
        } else {
            wifiManager$WifiLock.release();
        }
    }
}

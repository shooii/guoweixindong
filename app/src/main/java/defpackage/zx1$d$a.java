package defpackage;

import android.os.StrictMode;
import android.os.StrictMode$ThreadPolicy$Builder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zx1$d$a implements Runnable {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ zx1$d b;

    public zx1$d$a(zx1$d zx1_d, Runnable runnable) {
        this.b = zx1_d;
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b.d) {
            StrictMode.setThreadPolicy(new StrictMode$ThreadPolicy$Builder().detectNetwork().penaltyDeath().build());
        }
        try {
            this.a.run();
        } catch (Throwable th) {
            this.b.c.a(th);
        }
    }
}

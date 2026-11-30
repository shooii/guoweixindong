package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build$VERSION;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dv3 {
    public static final dv3 c = new dv3("");
    public static final dv3 d = new dv3("preload");
    public final String a;
    public final dv3$a b;

    public dv3(String str) {
        this.a = str;
        this.b = Build$VERSION.SDK_INT >= 31 ? new dv3$a() : null;
    }

    public synchronized LogSessionId a() {
        return ((dv3$a) fw3.n(this.b)).a;
    }

    public synchronized void b(LogSessionId logSessionId) {
        ((dv3$a) fw3.n(this.b)).a(logSessionId);
    }
}

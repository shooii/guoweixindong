package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class x15 {
    public static boolean a() {
        return Trace.isEnabled();
    }

    public static void b(String str, int i) {
        Trace.setCounter(str, i);
    }
}

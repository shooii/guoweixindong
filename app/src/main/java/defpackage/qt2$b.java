package defpackage;

import android.media.metrics.LogSessionId;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qt2$b {
    public static void a(jt2$a jt2_a, dv3 dv3Var) {
        LogSessionId logSessionIdA = dv3Var.a();
        if (logSessionIdA.equals(cv3.a())) {
            return;
        }
        jt2_a.b.setString("log-session-id", logSessionIdA.getStringId());
    }
}

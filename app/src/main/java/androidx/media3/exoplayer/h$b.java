package androidx.media3.exoplayer;

import android.content.Context;
import defpackage.dc1;
import defpackage.dv3;
import defpackage.nn2;
import defpackage.uu2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h$b {
    public static /* synthetic */ void a(Context context, boolean z, h hVar, dv3 dv3Var) {
        uu2 uu2VarE0 = uu2.E0(context);
        if (uu2VarE0 == null) {
            nn2.h("ExoPlayerImpl", "MediaMetricsService unavailable.");
            return;
        }
        if (z) {
            hVar.s1(uu2VarE0);
        }
        dv3Var.b(uu2VarE0.L0());
    }

    public static void b(Context context, h hVar, boolean z, dv3 dv3Var) {
        hVar.D1().c(hVar.H1(), null).j(new dc1(context, z, hVar, dv3Var));
    }
}

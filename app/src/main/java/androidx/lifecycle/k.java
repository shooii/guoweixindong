package androidx.lifecycle;

import defpackage.uk2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class k {
    public static final void a(uk2 uk2Var, g$b g_b, g$b g_b2) {
        g_b.getClass();
        g_b2.getClass();
        if (g_b == g$b.INITIALIZED && g_b2 == g$b.DESTROYED) {
            throw new IllegalStateException(("State must be at least '" + g$b.CREATED + "' to be moved to '" + g_b2 + "' in component " + uk2Var).toString());
        }
        g$b g_b3 = g$b.DESTROYED;
        if (g_b != g_b3 || g_b == g_b2) {
            return;
        }
        throw new IllegalStateException(("State is '" + g_b3 + "' and cannot be moved to `" + g_b2 + "` in component " + uk2Var).toString());
    }
}

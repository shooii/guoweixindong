package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class g$a$a {
    public /* synthetic */ g$a$a(ts0 ts0Var) {
        this();
    }

    public final g$a a(g$b g_b) {
        g_b.getClass();
        int i = g$a$a$a.a[g_b.ordinal()];
        if (i == 1) {
            return g$a.ON_DESTROY;
        }
        if (i == 2) {
            return g$a.ON_STOP;
        }
        if (i != 3) {
            return null;
        }
        return g$a.ON_PAUSE;
    }

    public final g$a b(g$b g_b) {
        g_b.getClass();
        int i = g$a$a$a.a[g_b.ordinal()];
        if (i == 1) {
            return g$a.ON_STOP;
        }
        if (i == 2) {
            return g$a.ON_PAUSE;
        }
        if (i != 4) {
            return null;
        }
        return g$a.ON_DESTROY;
    }

    public final g$a c(g$b g_b) {
        g_b.getClass();
        int i = g$a$a$a.a[g_b.ordinal()];
        if (i == 1) {
            return g$a.ON_START;
        }
        if (i == 2) {
            return g$a.ON_RESUME;
        }
        if (i != 5) {
            return null;
        }
        return g$a.ON_CREATE;
    }

    public final g$a d(g$b g_b) {
        g_b.getClass();
        int i = g$a$a$a.a[g_b.ordinal()];
        if (i == 1) {
            return g$a.ON_CREATE;
        }
        if (i == 2) {
            return g$a.ON_START;
        }
        if (i != 3) {
            return null;
        }
        return g$a.ON_RESUME;
    }

    public g$a$a() {
    }
}

package androidx.lifecycle;

import defpackage.a53;
import defpackage.gk2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum g$a {
    ON_CREATE,
    ON_START,
    ON_RESUME,
    ON_PAUSE,
    ON_STOP,
    ON_DESTROY,
    ON_ANY;

    private static final /* synthetic */ t81 $ENTRIES = u81.a(values());
    public static final g$a$a Companion = new g$a$a(null);

    public static final g$a downFrom(g$b g_b) {
        return Companion.a(g_b);
    }

    public static final g$a downTo(g$b g_b) {
        return Companion.b(g_b);
    }

    public static t81 getEntries() {
        return $ENTRIES;
    }

    public static final g$a upFrom(g$b g_b) {
        return Companion.c(g_b);
    }

    public static final g$a upTo(g$b g_b) {
        return Companion.d(g_b);
    }

    public final g$b getTargetState() {
        switch (g$a$b.a[ordinal()]) {
            case 1:
            case 2:
                return g$b.CREATED;
            case 3:
            case 4:
                return g$b.STARTED;
            case 5:
                return g$b.RESUMED;
            case 6:
                return g$b.DESTROYED;
            case 7:
                gk2.a(this, " has no target state");
                return null;
            default:
                throw new a53();
        }
    }
}

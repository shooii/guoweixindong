package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i1$c {
    public static final i1$c c;
    public static final i1$c d;
    public final boolean a;
    public final Throwable b;

    static {
        if (i1.d) {
            d = null;
            c = null;
        } else {
            d = new i1$c(false, null);
            c = new i1$c(true, null);
        }
    }

    public i1$c(boolean z, Throwable th) {
        this.a = z;
        this.b = th;
    }
}

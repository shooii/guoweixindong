package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d84$c {
    public static final d84$c d = new d84$c(false, 0);
    public static final d84$c e = new d84$c(true);
    public static final d84$c f = new d84$c(true, 100);
    public static d84$c g = new d84$c(false, 0, true);
    public final long a;
    public final boolean b;
    public final boolean c;

    public d84$c(boolean z, long j, boolean z2) {
        this.b = z;
        this.a = j;
        if (z2) {
            hw3.b(!z, "shouldRetry must be false when completeWithoutFailure is set to true");
        }
        this.c = z2;
    }

    public static long a() {
        return 500L;
    }

    public long b() {
        return this.a;
    }

    public boolean c() {
        return this.c;
    }

    public boolean d() {
        return this.b;
    }

    public d84$c(boolean z, long j) {
        this(z, j, false);
    }

    public d84$c(boolean z) {
        this(z, a());
    }
}

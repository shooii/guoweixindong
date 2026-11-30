package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yd4 {
    public static final yd4 c;
    public static final yd4 d;
    public static final yd4 e;
    public static final yd4 f;
    public static final yd4 g;
    public final long a;
    public final long b;

    static {
        yd4 yd4Var = new yd4(0L, 0L);
        c = yd4Var;
        d = new yd4(Long.MAX_VALUE, Long.MAX_VALUE);
        e = new yd4(Long.MAX_VALUE, 0L);
        f = new yd4(0L, Long.MAX_VALUE);
        g = yd4Var;
    }

    public yd4(long j, long j2) {
        fw3.d(j >= 0);
        fw3.d(j2 >= 0);
        this.a = j;
        this.b = j2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[RETURN] */
    public long a(long j, long j2, long j3) {
        long j4 = this.a;
        if (j4 == 0 && this.b == 0) {
            return j;
        }
        long jK1 = f85.k1(j, j4, Long.MIN_VALUE);
        long jC = f85.c(j, this.b, Long.MAX_VALUE);
        boolean z = false;
        boolean z2 = jK1 <= j2 && j2 <= jC;
        if (jK1 <= j3 && j3 <= jC) {
            z = true;
        }
        if (z2 && z) {
            if (Math.abs(j2 - j) <= Math.abs(j3 - j)) {
                return j2;
            }
            return j3;
        }
        if (!z2) {
            if (z) {
                return j3;
            }
            return jK1;
        }
        return j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yd4.class == obj.getClass()) {
            yd4 yd4Var = (yd4) obj;
            if (this.a == yd4Var.a && this.b == yd4Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}

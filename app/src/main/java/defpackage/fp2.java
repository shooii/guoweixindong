package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class fp2 extends dp2 {
    public static final fp2$a e = new fp2$a(null);
    public static final fp2 f = new fp2(1, 0);

    public fp2(long j, long j2) {
        super(j, j2, 1L);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof fp2)) {
            return false;
        }
        if (isEmpty() && ((fp2) obj).isEmpty()) {
            return true;
        }
        fp2 fp2Var = (fp2) obj;
        return a() == fp2Var.a() && c() == fp2Var.c();
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((31 * (a() ^ (a() >>> 32))) + (c() ^ (c() >>> 32)));
    }

    public boolean isEmpty() {
        return a() > c();
    }

    public String toString() {
        return a() + ".." + c();
    }
}

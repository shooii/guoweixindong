package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class oa1$e {
    public final long a;
    public final long b;

    public oa1$e(long j, long j2) {
        if (j2 == 0) {
            this.a = 0L;
            this.b = 1L;
        } else {
            this.a = j;
            this.b = j2;
        }
    }

    public double a() {
        return this.a / this.b;
    }

    public String toString() {
        return this.a + "/" + this.b;
    }

    public oa1$e(double d) {
        this((long) (d * 10000.0d), 10000L);
    }
}

package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class dp2 implements Iterable, yh2 {
    public static final dp2$a d = new dp2$a(null);
    public final long a;
    public final long b;
    public final long c;

    public dp2(long j, long j2, long j3) {
        if (j3 == 0) {
            xm5.a("Step must be non-zero.");
            throw null;
        }
        if (j3 == Long.MIN_VALUE) {
            xm5.a("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = j;
        this.b = py3.d(j, j2, j3);
        this.c = j3;
    }

    public final long a() {
        return this.a;
    }

    public final long c() {
        return this.b;
    }

    public bp2 d() {
        return new ep2(this.a, this.b, this.c);
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return d();
    }
}

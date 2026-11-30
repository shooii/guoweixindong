package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qi4 extends iz4 {
    public static final Object r = new Object();
    public static final eu2 s = new eu2$c().b("SinglePeriodTimeline").c(Uri.EMPTY).a();
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final Object o;
    public final eu2 p;
    public final eu2$g q;

    public qi4(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, Object obj, eu2 eu2Var) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, false, obj, eu2Var, z3 ? eu2Var.d : null);
    }

    @Override // defpackage.iz4
    public int b(Object obj) {
        return r.equals(obj) ? 0 : -1;
    }

    @Override // defpackage.iz4
    public iz4$b g(int i, iz4$b iz4_b, boolean z) {
        fw3.l(i, 1);
        return iz4_b.t(null, z ? r : null, 0, this.h, -this.j);
    }

    @Override // defpackage.iz4
    public int i() {
        return 1;
    }

    @Override // defpackage.iz4
    public Object m(int i) {
        fw3.l(i, 1);
        return r;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r1
  0x002d: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v4 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.iz4
    public iz4$c o(int i, iz4$c iz4_c, long j) {
        long j2;
        fw3.l(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (!z || this.n || j == 0) {
            j2 = j3;
        } else {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
                if (j3 <= j4) {
                    j2 = j3;
                }
            }
            j2 = -9223372036854775807L;
        }
        return iz4_c.f(iz4$c.q, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
    }

    @Override // defpackage.iz4
    public int p() {
        return 1;
    }

    public qi4(long j, boolean z, boolean z2, boolean z3, Object obj, eu2 eu2Var) {
        this(j, j, 0L, 0L, z, z2, z3, obj, eu2Var);
    }

    public qi4(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, boolean z3, Object obj, eu2 eu2Var, eu2$g eu2_g) {
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
        this.i = j5;
        this.j = j6;
        this.k = j7;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = obj;
        this.p = (eu2) fw3.n(eu2Var);
        this.q = eu2_g;
    }
}

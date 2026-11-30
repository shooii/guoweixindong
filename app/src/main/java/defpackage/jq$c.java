package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jq$c {
    public final long a;
    public final long b;
    public final long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;

    public jq$c(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.a = j;
        this.b = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.c = j7;
        this.h = h(j2, j3, j4, j5, j6, j7);
    }

    public static /* synthetic */ long a(jq$c jq_c) {
        return jq_c.l();
    }

    public static /* synthetic */ long b(jq$c jq_c) {
        return jq_c.j();
    }

    public static /* synthetic */ long c(jq$c jq_c) {
        return jq_c.i();
    }

    public static /* synthetic */ long d(jq$c jq_c) {
        return jq_c.k();
    }

    public static /* synthetic */ long e(jq$c jq_c) {
        return jq_c.m();
    }

    public static /* synthetic */ void f(jq$c jq_c, long j, long j2) {
        jq_c.o(j, j2);
    }

    public static /* synthetic */ void g(jq$c jq_c, long j, long j2) {
        jq_c.p(j, j2);
    }

    public static long h(long j, long j2, long j3, long j4, long j5, long j6) {
        if (j4 + 1 >= j5 || j2 + 1 >= j3) {
            return j4;
        }
        long j7 = (long) ((j - j2) * ((j5 - j4) / (j3 - j2)));
        return f85.o(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
    }

    public final long i() {
        return this.g;
    }

    public final long j() {
        return this.f;
    }

    public final long k() {
        return this.h;
    }

    public final long l() {
        return this.a;
    }

    public final long m() {
        return this.b;
    }

    public final void n() {
        this.h = h(this.b, this.d, this.e, this.f, this.g, this.c);
    }

    public final void o(long j, long j2) {
        this.e = j;
        this.g = j2;
        n();
    }

    public final void p(long j, long j2) {
        this.d = j;
        this.f = j2;
        n();
    }
}

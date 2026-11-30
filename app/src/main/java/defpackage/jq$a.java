package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jq$a implements xd4 {
    public final jq$d a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;

    public jq$a(jq$d jq_d, long j, long j2, long j3, long j4, long j5, long j6) {
        this.a = jq_d;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
    }

    public static /* synthetic */ long i(jq$a jq_a) {
        return jq_a.c;
    }

    public static /* synthetic */ long j(jq$a jq_a) {
        return jq_a.d;
    }

    public static /* synthetic */ long k(jq$a jq_a) {
        return jq_a.e;
    }

    public static /* synthetic */ long l(jq$a jq_a) {
        return jq_a.f;
    }

    public static /* synthetic */ long m(jq$a jq_a) {
        return jq_a.g;
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        return new xd4$a(new zd4(j, jq$c.h(this.a.a(j), this.c, this.d, this.e, this.f, this.g)));
    }

    @Override // defpackage.xd4
    public boolean e() {
        return true;
    }

    @Override // defpackage.xd4
    public long h() {
        return this.b;
    }

    public long n(long j) {
        return this.a.a(j);
    }
}

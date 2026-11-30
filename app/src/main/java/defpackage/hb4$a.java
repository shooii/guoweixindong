package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hb4$a implements c9$a {
    public long a;
    public long b;
    public b9 c;
    public hb4$a d;

    public hb4$a(long j, int i) {
        d(j, i);
    }

    @Override // defpackage.c9$a
    public b9 a() {
        return (b9) fw3.n(this.c);
    }

    public hb4$a b() {
        this.c = null;
        hb4$a hb4_a = this.d;
        this.d = null;
        return hb4_a;
    }

    public void c(b9 b9Var, hb4$a hb4_a) {
        this.c = b9Var;
        this.d = hb4_a;
    }

    public void d(long j, int i) {
        fw3.s(this.c == null);
        this.a = j;
        this.b = j + ((long) i);
    }

    public int e(long j) {
        return ((int) (j - this.a)) + this.c.b;
    }

    @Override // defpackage.c9$a
    public c9$a next() {
        hb4$a hb4_a = this.d;
        if (hb4_a == null || hb4_a.c == null) {
            return null;
        }
        return hb4_a;
    }
}

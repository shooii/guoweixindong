package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class xm0$e implements iz0$a {
    public final xm0$c a;
    public String b;

    public xm0$e(xm0$c xm0_c) {
        this.a = xm0_c;
    }

    @Override // defpackage.iz0$a
    public /* bridge */ /* synthetic */ iz0$a a(String str) {
        return b(str);
    }

    public xm0$e b(String str) {
        this.b = (String) bw3.b(str);
        return this;
    }

    @Override // defpackage.iz0$a
    public iz0 build() {
        bw3.a(this.b, String.class);
        return new xm0$f(this.a, this.b, null);
    }

    public /* synthetic */ xm0$e(xm0$c xm0_c, xm0$a xm0_a) {
        this(xm0_c);
    }
}

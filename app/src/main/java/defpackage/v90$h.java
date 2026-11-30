package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v90$h extends v90$e {
    public final char a;

    public v90$h(char c) {
        this.a = c;
    }

    @Override // defpackage.v90
    public v90 b(v90 v90Var) {
        return v90Var.m(this.a) ? super.b(v90Var) : v90Var;
    }

    @Override // defpackage.v90
    public boolean m(char c) {
        return c != this.a;
    }

    @Override // defpackage.v90$e, defpackage.v90
    public v90 p() {
        return v90.i(this.a);
    }

    public String toString() {
        return "CharMatcher.isNot('" + v90.a(this.a) + "')";
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v90$m extends v90$j {
    public static final v90 b = new v90$m();

    public v90$m() {
        super("CharMatcher.none()");
    }

    @Override // defpackage.v90
    public v90 b(v90 v90Var) {
        fw3.n(v90Var);
        return this;
    }

    @Override // defpackage.v90
    public int g(CharSequence charSequence) {
        fw3.n(charSequence);
        return -1;
    }

    @Override // defpackage.v90
    public int h(CharSequence charSequence, int i) {
        fw3.p(i, charSequence.length());
        return -1;
    }

    @Override // defpackage.v90
    public boolean m(char c) {
        return false;
    }

    @Override // defpackage.v90
    public boolean n(CharSequence charSequence) {
        return charSequence.length() == 0;
    }

    @Override // defpackage.v90
    public boolean o(CharSequence charSequence) {
        fw3.n(charSequence);
        return true;
    }

    @Override // defpackage.v90$e, defpackage.v90
    public v90 p() {
        return v90.c();
    }
}

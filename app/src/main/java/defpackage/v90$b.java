package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v90$b extends v90$j {
    public static final v90 b = new v90$b();

    public v90$b() {
        super("CharMatcher.any()");
    }

    @Override // defpackage.v90
    public v90 b(v90 v90Var) {
        return (v90) fw3.n(v90Var);
    }

    @Override // defpackage.v90
    public int g(CharSequence charSequence) {
        return charSequence.length() == 0 ? -1 : 0;
    }

    @Override // defpackage.v90
    public int h(CharSequence charSequence, int i) {
        int length = charSequence.length();
        fw3.p(i, length);
        if (i == length) {
            return -1;
        }
        return i;
    }

    @Override // defpackage.v90
    public boolean m(char c) {
        return true;
    }

    @Override // defpackage.v90
    public boolean n(CharSequence charSequence) {
        fw3.n(charSequence);
        return true;
    }

    @Override // defpackage.v90
    public boolean o(CharSequence charSequence) {
        return charSequence.length() == 0;
    }

    @Override // defpackage.v90$e, defpackage.v90
    public v90 p() {
        return v90.q();
    }
}

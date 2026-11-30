package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v90$g extends v90$e {
    public final char a;
    public final char b;

    public v90$g(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // defpackage.v90
    public boolean m(char c) {
        return c == this.a || c == this.b;
    }

    public String toString() {
        return "CharMatcher.anyOf(\"" + v90.a(this.a) + v90.a(this.b) + "\")";
    }
}

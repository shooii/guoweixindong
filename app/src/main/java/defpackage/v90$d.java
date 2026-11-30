package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v90$d extends v90$j {
    public static final v90 b = new v90$d();

    public v90$d() {
        super("CharMatcher.ascii()");
    }

    @Override // defpackage.v90
    public boolean m(char c) {
        return c <= 127;
    }
}

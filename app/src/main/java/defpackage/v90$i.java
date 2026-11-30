package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v90$i extends v90$j {
    public static final v90 b = new v90$i();

    public v90$i() {
        super("CharMatcher.javaIsoControl()");
    }

    @Override // defpackage.v90
    public boolean m(char c) {
        if (c > 31) {
            return c >= 127 && c <= 159;
        }
        return true;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$t extends re2$g {
    public final String g;

    public re2$t(String str, long j, String str2) {
        super(str, j);
        this.g = str2;
    }

    @Override // defpackage.re2$g
    public boolean i(Object obj) {
        String string = obj.toString();
        return string != null && string.startsWith(this.g);
    }
}

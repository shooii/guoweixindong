package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$q extends re2$g {
    public final String[] g;
    public final boolean h;

    public re2$q(String str, long j, String[] strArr, boolean z) {
        super(str, j);
        this.g = strArr;
        this.h = z;
    }

    @Override // defpackage.re2$g
    public boolean i(Object obj) {
        boolean z;
        for (String str : this.g) {
            if (str == obj) {
                z = this.h;
            } else if (str != null && str.equals(obj)) {
                z = this.h;
            }
            return !z;
        }
        return this.h;
    }

    @Override // defpackage.re2$g
    public boolean j() {
        return this.h;
    }
}

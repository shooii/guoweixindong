package defpackage;

import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$r extends re2$g {
    public final re2$s g;
    public final String h;

    public re2$r(String str, long j, String[] strArr, long[] jArr, Function function, re2$s re2_s, String str2) {
        super(str, j, strArr, jArr, function);
        this.g = re2_s;
        this.h = str2;
    }

    @Override // defpackage.re2$g
    public boolean i(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        int iCompareTo = ((String) obj).compareTo(this.h);
        switch (re2$a.a[this.g.ordinal()]) {
            case 1:
                return iCompareTo == 0;
            case 2:
                return iCompareTo != 0;
            case 3:
                return iCompareTo > 0;
            case 4:
                return iCompareTo >= 0;
            case 5:
                return iCompareTo < 0;
            case 6:
                return iCompareTo <= 0;
            default:
                p71.a();
                return false;
        }
    }

    @Override // defpackage.re2$g
    public boolean j() {
        return this.g == re2$s.NE;
    }
}

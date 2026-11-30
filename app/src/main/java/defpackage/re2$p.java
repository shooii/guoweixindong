package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$p extends re2$g {
    public final String[] g;
    public final boolean h;

    public re2$p(String str, long j, String[] strArr, long[] jArr, String[] strArr2, boolean z) {
        super(str, j, strArr, jArr, null);
        this.g = strArr2;
        this.h = z;
    }

    @Override // defpackage.re2$g
    public boolean i(Object obj) {
        if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            for (String str : this.g) {
                if (collection.contains(str)) {
                }
            }
            return !this.h;
        }
        return this.h;
    }
}

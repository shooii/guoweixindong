package defpackage;

import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$k extends re2$g {
    public re2$k(String str, long j, String[] strArr, long[] jArr, Function function) {
        super(str, j, strArr, jArr, function);
    }

    @Override // defpackage.re2$g
    public boolean i(Object obj) {
        Function function = this.f;
        if (function != null) {
            obj = function.apply(obj);
        }
        return obj == null;
    }

    @Override // defpackage.re2$g
    public boolean j() {
        return true;
    }
}

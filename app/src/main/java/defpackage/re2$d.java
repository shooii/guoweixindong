package defpackage;

import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$d extends re2$g {
    public final re2$s g;
    public final vd2 h;

    public re2$d(String str, long j, String[] strArr, long[] jArr, Function function, re2$s re2_s, vd2 vd2Var) {
        super(str, j, strArr, jArr, function);
        this.g = re2_s;
        this.h = vd2Var;
    }

    @Override // defpackage.re2$g
    public boolean i(Object obj) {
        re2$s re2_s = this.g;
        Objects.requireNonNull(re2_s);
        if (re2_s == re2$s.EQ) {
            return this.h.equals(obj);
        }
        le2.a("not support operator : ", this.g);
        return false;
    }
}

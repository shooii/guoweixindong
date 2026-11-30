package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class on4 {
    public final Map a;
    public final int b;

    public /* synthetic */ on4(Map map, int i, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? lr2.g() : map, (i2 & 2) != 0 ? Integer.MAX_VALUE : i);
    }

    public final int a() {
        return this.b;
    }

    public final Map b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof on4)) {
            return false;
        }
        on4 on4Var = (on4) obj;
        return nc2.a(this.a, on4Var.a) && this.b == on4Var.b;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + Integer.hashCode(this.b);
    }

    public String toString() {
        return "StreamSpecQueryResult(streamSpecs=" + this.a + ", maxSupportedFrameRate=" + this.b + ')';
    }

    public on4(Map map, int i) {
        map.getClass();
        this.a = map;
        this.b = i;
    }
}

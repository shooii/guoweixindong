package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class au4 {
    public final Map a;
    public final Map b;
    public final int c;

    public au4(Map map, Map map2, int i) {
        map.getClass();
        map2.getClass();
        this.a = map;
        this.b = map2;
        this.c = i;
    }

    public final Map a() {
        return this.a;
    }

    public final Map b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof au4)) {
            return false;
        }
        au4 au4Var = (au4) obj;
        return nc2.a(this.a, au4Var.a) && nc2.a(this.b, au4Var.b) && this.c == au4Var.c;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Integer.hashCode(this.c);
    }

    public String toString() {
        return "SurfaceStreamSpecQueryResult(useCaseStreamSpecs=" + this.a + ", attachedSurfaceStreamSpecs=" + this.b + ", maxSupportedFrameRate=" + this.c + ')';
    }
}

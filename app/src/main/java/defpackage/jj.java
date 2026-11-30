package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jj extends d51$b {
    public final at4 a;
    public final at4 b;
    public final List c;

    public jj(at4 at4Var, at4 at4Var2, List list) {
        if (at4Var == null) {
            lj5.a("Null primarySurfaceEdge");
            throw null;
        }
        this.a = at4Var;
        if (at4Var2 == null) {
            lj5.a("Null secondarySurfaceEdge");
            throw null;
        }
        this.b = at4Var2;
        if (list != null) {
            this.c = list;
        } else {
            lj5.a("Null outConfigs");
            throw null;
        }
    }

    @Override // defpackage.d51$b
    public List a() {
        return this.c;
    }

    @Override // defpackage.d51$b
    public at4 b() {
        return this.a;
    }

    @Override // defpackage.d51$b
    public at4 c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d51$b) {
            d51$b d51_b = (d51$b) obj;
            if (this.a.equals(d51_b.b()) && this.b.equals(d51_b.c()) && this.c.equals(d51_b.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        return "In{primarySurfaceEdge=" + this.a + ", secondarySurfaceEdge=" + this.b + ", outConfigs=" + this.c + "}";
    }
}

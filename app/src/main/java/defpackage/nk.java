package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nk extends lt4$b {
    public final at4 a;
    public final List b;

    public nk(at4 at4Var, List list) {
        if (at4Var == null) {
            lj5.a("Null surfaceEdge");
            throw null;
        }
        this.a = at4Var;
        if (list != null) {
            this.b = list;
        } else {
            lj5.a("Null outConfigs");
            throw null;
        }
    }

    @Override // defpackage.lt4$b
    public List a() {
        return this.b;
    }

    @Override // defpackage.lt4$b
    public at4 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lt4$b) {
            lt4$b lt4_b = (lt4$b) obj;
            if (this.a.equals(lt4_b.b()) && this.b.equals(lt4_b.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "In{surfaceEdge=" + this.a + ", outConfigs=" + this.b + "}";
    }
}

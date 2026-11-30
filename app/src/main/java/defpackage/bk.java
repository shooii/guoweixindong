package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bk extends gy3$a {
    public final c61 a;
    public final c61 b;
    public final int c;
    public final List d;

    public bk(c61 c61Var, c61 c61Var2, int i, List list) {
        if (c61Var == null) {
            lj5.a("Null edge");
            throw null;
        }
        this.a = c61Var;
        if (c61Var2 == null) {
            lj5.a("Null postviewEdge");
            throw null;
        }
        this.b = c61Var2;
        this.c = i;
        if (list != null) {
            this.d = list;
        } else {
            lj5.a("Null outputFormats");
            throw null;
        }
    }

    @Override // defpackage.gy3$a
    public c61 a() {
        return this.a;
    }

    @Override // defpackage.gy3$a
    public int b() {
        return this.c;
    }

    @Override // defpackage.gy3$a
    public List c() {
        return this.d;
    }

    @Override // defpackage.gy3$a
    public c61 d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gy3$a) {
            gy3$a gy3_a = (gy3$a) obj;
            if (this.a.equals(gy3_a.a()) && this.b.equals(gy3_a.d()) && this.c == gy3_a.b() && this.d.equals(gy3_a.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003);
    }

    public String toString() {
        return "In{edge=" + this.a + ", postviewEdge=" + this.b + ", inputFormat=" + this.c + ", outputFormats=" + this.d + "}";
    }
}

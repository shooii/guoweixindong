package defpackage;

import android.util.Size;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qk extends xt4 {
    public final Size a;
    public final Map b;
    public final Size c;
    public final Map d;
    public final Size e;
    public final Map f;
    public final Map g;
    public final Map h;
    public final Map i;

    public qk(Size size, Map map, Size size2, Map map2, Size size3, Map map3, Map map4, Map map5, Map map6) {
        if (size == null) {
            lj5.a("Null analysisSize");
            throw null;
        }
        this.a = size;
        if (map == null) {
            lj5.a("Null s720pSizeMap");
            throw null;
        }
        this.b = map;
        if (size2 == null) {
            lj5.a("Null previewSize");
            throw null;
        }
        this.c = size2;
        if (map2 == null) {
            lj5.a("Null s1440pSizeMap");
            throw null;
        }
        this.d = map2;
        if (size3 == null) {
            lj5.a("Null recordSize");
            throw null;
        }
        this.e = size3;
        if (map3 == null) {
            lj5.a("Null maximumSizeMap");
            throw null;
        }
        this.f = map3;
        if (map4 == null) {
            lj5.a("Null maximum4x3SizeMap");
            throw null;
        }
        this.g = map4;
        if (map5 == null) {
            lj5.a("Null maximum16x9SizeMap");
            throw null;
        }
        this.h = map5;
        if (map6 != null) {
            this.i = map6;
        } else {
            lj5.a("Null ultraMaximumSizeMap");
            throw null;
        }
    }

    @Override // defpackage.xt4
    public Size b() {
        return this.a;
    }

    @Override // defpackage.xt4
    public Map d() {
        return this.h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xt4) {
            xt4 xt4Var = (xt4) obj;
            if (this.a.equals(xt4Var.b()) && this.b.equals(xt4Var.n()) && this.c.equals(xt4Var.i()) && this.d.equals(xt4Var.l()) && this.e.equals(xt4Var.j()) && this.f.equals(xt4Var.h()) && this.g.equals(xt4Var.f()) && this.h.equals(xt4Var.d()) && this.i.equals(xt4Var.p())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.xt4
    public Map f() {
        return this.g;
    }

    @Override // defpackage.xt4
    public Map h() {
        return this.f;
    }

    public int hashCode() {
        return this.i.hashCode() ^ ((((((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode()) * 1000003);
    }

    @Override // defpackage.xt4
    public Size i() {
        return this.c;
    }

    @Override // defpackage.xt4
    public Size j() {
        return this.e;
    }

    @Override // defpackage.xt4
    public Map l() {
        return this.d;
    }

    @Override // defpackage.xt4
    public Map n() {
        return this.b;
    }

    @Override // defpackage.xt4
    public Map p() {
        return this.i;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.a + ", s720pSizeMap=" + this.b + ", previewSize=" + this.c + ", s1440pSizeMap=" + this.d + ", recordSize=" + this.e + ", maximumSizeMap=" + this.f + ", maximum4x3SizeMap=" + this.g + ", maximum16x9SizeMap=" + this.h + ", ultraMaximumSizeMap=" + this.i + "}";
    }
}

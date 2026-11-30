package defpackage;

import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zi extends l00$k {
    public final String a;
    public final Class b;
    public final mf4 c;
    public final j75 d;
    public final Size e;
    public final nn4 f;
    public final List g;

    public zi(String str, Class cls, mf4 mf4Var, j75 j75Var, Size size, nn4 nn4Var, List list) {
        if (str == null) {
            lj5.a("Null useCaseId");
            throw null;
        }
        this.a = str;
        if (cls == null) {
            lj5.a("Null useCaseType");
            throw null;
        }
        this.b = cls;
        if (mf4Var == null) {
            lj5.a("Null sessionConfig");
            throw null;
        }
        this.c = mf4Var;
        if (j75Var == null) {
            lj5.a("Null useCaseConfig");
            throw null;
        }
        this.d = j75Var;
        this.e = size;
        this.f = nn4Var;
        this.g = list;
    }

    @Override // defpackage.l00$k
    public List c() {
        return this.g;
    }

    @Override // defpackage.l00$k
    public mf4 d() {
        return this.c;
    }

    @Override // defpackage.l00$k
    public nn4 e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        Size size;
        nn4 nn4Var;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof l00$k) {
            l00$k l00_k = (l00$k) obj;
            if (this.a.equals(l00_k.h()) && this.b.equals(l00_k.i()) && this.c.equals(l00_k.d()) && this.d.equals(l00_k.g()) && ((size = this.e) != null ? size.equals(l00_k.f()) : l00_k.f() == null) && ((nn4Var = this.f) != null ? nn4Var.equals(l00_k.e()) : l00_k.e() == null) && ((list = this.g) != null ? list.equals(l00_k.c()) : l00_k.c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.l00$k
    public Size f() {
        return this.e;
    }

    @Override // defpackage.l00$k
    public j75 g() {
        return this.d;
    }

    @Override // defpackage.l00$k
    public String h() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = (((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        Size size = this.e;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        nn4 nn4Var = this.f;
        int iHashCode3 = (iHashCode2 ^ (nn4Var == null ? 0 : nn4Var.hashCode())) * 1000003;
        List list = this.g;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // defpackage.l00$k
    public Class i() {
        return this.b;
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.a + ", useCaseType=" + this.b + ", sessionConfig=" + this.c + ", useCaseConfig=" + this.d + ", surfaceResolution=" + this.e + ", streamSpec=" + this.f + ", captureTypes=" + this.g + "}";
    }
}

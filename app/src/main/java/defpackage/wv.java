package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wv {
    public final Collection a;
    public final Collection b;
    public final List c;
    public final List d;
    public final List e;
    public final jn4 f;
    public final c75 g;
    public final Map h;
    public final on4 i;
    public final on4 j;

    public wv(Collection collection, Collection collection2, List list, List list2, List list3, jn4 jn4Var, c75 c75Var, Map map, on4 on4Var, on4 on4Var2) {
        collection.getClass();
        collection2.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        map.getClass();
        on4Var.getClass();
        this.a = collection;
        this.b = collection2;
        this.c = list;
        this.d = list2;
        this.e = list3;
        this.f = jn4Var;
        this.g = c75Var;
        this.h = map;
        this.i = on4Var;
        this.j = on4Var2;
    }

    public final Collection a() {
        return this.a;
    }

    public final Collection b() {
        return this.b;
    }

    public final List c() {
        return this.c;
    }

    public final List d() {
        return this.e;
    }

    public final List e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wv)) {
            return false;
        }
        wv wvVar = (wv) obj;
        return nc2.a(this.a, wvVar.a) && nc2.a(this.b, wvVar.b) && nc2.a(this.c, wvVar.c) && nc2.a(this.d, wvVar.d) && nc2.a(this.e, wvVar.e) && nc2.a(this.f, wvVar.f) && nc2.a(this.g, wvVar.g) && nc2.a(this.h, wvVar.h) && nc2.a(this.i, wvVar.i) && nc2.a(this.j, wvVar.j);
    }

    public final c75 f() {
        return this.g;
    }

    public final on4 g() {
        return this.i;
    }

    public final on4 h() {
        return this.j;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
        jn4 jn4Var = this.f;
        int iHashCode2 = (iHashCode + (jn4Var == null ? 0 : jn4Var.hashCode())) * 31;
        c75 c75Var = this.g;
        int iHashCode3 = (((((iHashCode2 + (c75Var == null ? 0 : c75Var.hashCode())) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31;
        on4 on4Var = this.j;
        return iHashCode3 + (on4Var != null ? on4Var.hashCode() : 0);
    }

    public final jn4 i() {
        return this.f;
    }

    public final Map j() {
        return this.h;
    }

    public String toString() {
        return "CalculatedUseCaseInfo(appUseCases=" + this.a + ", cameraUseCases=" + this.b + ", cameraUseCasesToAttach=" + this.c + ", cameraUseCasesToKeep=" + this.d + ", cameraUseCasesToDetach=" + this.e + ", streamSharing=" + this.f + ", placeholderForExtensions=" + this.g + ", useCaseConfigs=" + this.h + ", primaryStreamSpecResult=" + this.i + ", secondaryStreamSpecResult=" + this.j + ')';
    }
}

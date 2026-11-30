package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ui extends ff {
    public final ps4 a;
    public final int b;
    public final Size c;
    public final l51 d;
    public final List e;
    public final bi0 f;
    public final int g;
    public final Range h;
    public final boolean i;

    public ui(ps4 ps4Var, int i, Size size, l51 l51Var, List list, bi0 bi0Var, int i2, Range range, boolean z) {
        if (ps4Var == null) {
            lj5.a("Null surfaceConfig");
            throw null;
        }
        this.a = ps4Var;
        this.b = i;
        if (size == null) {
            lj5.a("Null size");
            throw null;
        }
        this.c = size;
        if (l51Var == null) {
            lj5.a("Null dynamicRange");
            throw null;
        }
        this.d = l51Var;
        if (list == null) {
            lj5.a("Null captureTypes");
            throw null;
        }
        this.e = list;
        this.f = bi0Var;
        this.g = i2;
        if (range == null) {
            lj5.a("Null targetFrameRate");
            throw null;
        }
        this.h = range;
        this.i = z;
    }

    @Override // defpackage.ff
    public List b() {
        return this.e;
    }

    @Override // defpackage.ff
    public l51 c() {
        return this.d;
    }

    @Override // defpackage.ff
    public int d() {
        return this.b;
    }

    @Override // defpackage.ff
    public bi0 e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        bi0 bi0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ff) {
            ff ffVar = (ff) obj;
            if (this.a.equals(ffVar.h()) && this.b == ffVar.d() && this.c.equals(ffVar.g()) && this.d.equals(ffVar.c()) && this.e.equals(ffVar.b()) && ((bi0Var = this.f) != null ? bi0Var.equals(ffVar.e()) : ffVar.e() == null) && this.g == ffVar.f() && this.h.equals(ffVar.i()) && this.i == ffVar.j()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ff
    public int f() {
        return this.g;
    }

    @Override // defpackage.ff
    public Size g() {
        return this.c;
    }

    @Override // defpackage.ff
    public ps4 h() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        bi0 bi0Var = this.f;
        return (this.i ? 1231 : 1237) ^ ((((((iHashCode ^ (bi0Var == null ? 0 : bi0Var.hashCode())) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003);
    }

    @Override // defpackage.ff
    public Range i() {
        return this.h;
    }

    @Override // defpackage.ff
    public boolean j() {
        return this.i;
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.a + ", imageFormat=" + this.b + ", size=" + this.c + ", dynamicRange=" + this.d + ", captureTypes=" + this.e + ", implementationOptions=" + this.f + ", sessionType=" + this.g + ", targetFrameRate=" + this.h + ", strictFrameRateRequired=" + this.i + "}";
    }
}

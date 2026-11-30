package defpackage;

import android.util.Range;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ik extends nn4 {
    public final Size b;
    public final Size c;
    public final l51 d;
    public final int e;
    public final Range f;
    public final bi0 g;
    public final boolean h;

    public ik(Size size, Size size2, l51 l51Var, int i, Range range, bi0 bi0Var, boolean z) {
        this.b = size;
        this.c = size2;
        this.d = l51Var;
        this.e = i;
        this.f = range;
        this.g = bi0Var;
        this.h = z;
    }

    @Override // defpackage.nn4
    public l51 b() {
        return this.d;
    }

    @Override // defpackage.nn4
    public Range c() {
        return this.f;
    }

    @Override // defpackage.nn4
    public bi0 d() {
        return this.g;
    }

    @Override // defpackage.nn4
    public Size e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        bi0 bi0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof nn4) {
            nn4 nn4Var = (nn4) obj;
            if (this.b.equals(nn4Var.f()) && this.c.equals(nn4Var.e()) && this.d.equals(nn4Var.b()) && this.e == nn4Var.g() && this.f.equals(nn4Var.c()) && ((bi0Var = this.g) != null ? bi0Var.equals(nn4Var.d()) : nn4Var.d() == null) && this.h == nn4Var.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.nn4
    public Size f() {
        return this.b;
    }

    @Override // defpackage.nn4
    public int g() {
        return this.e;
    }

    @Override // defpackage.nn4
    public boolean h() {
        return this.h;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode()) * 1000003;
        bi0 bi0Var = this.g;
        return (this.h ? 1231 : 1237) ^ ((iHashCode ^ (bi0Var == null ? 0 : bi0Var.hashCode())) * 1000003);
    }

    @Override // defpackage.nn4
    public nn4$a i() {
        return new ik$b(this, null);
    }

    public String toString() {
        return "StreamSpec{resolution=" + this.b + ", originalConfiguredResolution=" + this.c + ", dynamicRange=" + this.d + ", sessionType=" + this.e + ", expectedFrameRateRange=" + this.f + ", implementationOptions=" + this.g + ", zslDisabled=" + this.h + "}";
    }

    public /* synthetic */ ik(Size size, Size size2, l51 l51Var, int i, Range range, bi0 bi0Var, boolean z, ik$a ik_a) {
        this(size, size2, l51Var, i, range, bi0Var, z);
    }
}

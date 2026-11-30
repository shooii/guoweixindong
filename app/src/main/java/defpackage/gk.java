package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gk extends mf4$f {
    public final zw0 a;
    public final List b;
    public final String c;
    public final int d;
    public final int e;
    public final l51 f;

    public gk(zw0 zw0Var, List list, String str, int i, int i2, l51 l51Var) {
        this.a = zw0Var;
        this.b = list;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = l51Var;
    }

    @Override // defpackage.mf4$f
    public l51 b() {
        return this.f;
    }

    @Override // defpackage.mf4$f
    public int c() {
        return this.d;
    }

    @Override // defpackage.mf4$f
    public String d() {
        return this.c;
    }

    @Override // defpackage.mf4$f
    public List e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof mf4$f) {
            mf4$f mf4_f = (mf4$f) obj;
            if (this.a.equals(mf4_f.f()) && this.b.equals(mf4_f.e()) && ((str = this.c) != null ? str.equals(mf4_f.d()) : mf4_f.d() == null) && this.d == mf4_f.c() && this.e == mf4_f.g() && this.f.equals(mf4_f.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.mf4$f
    public zw0 f() {
        return this.a;
    }

    @Override // defpackage.mf4$f
    public int g() {
        return this.e;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        return this.f.hashCode() ^ ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003);
    }

    public String toString() {
        return "OutputConfig{surface=" + this.a + ", sharedSurfaces=" + this.b + ", physicalCameraId=" + this.c + ", mirrorMode=" + this.d + ", surfaceGroupId=" + this.e + ", dynamicRange=" + this.f + "}";
    }

    public /* synthetic */ gk(zw0 zw0Var, List list, String str, int i, int i2, l51 l51Var, gk$a gk_a) {
        this(zw0Var, list, str, i, i2, l51Var);
    }
}

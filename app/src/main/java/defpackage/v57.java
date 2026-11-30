package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v57 {
    public final t57 a;
    public final Integer b;
    public final Integer c = null;
    public final Boolean d = null;

    public /* synthetic */ v57(s57 s57Var, u57 u57Var) {
        this.a = s57.c(s57Var);
        this.b = s57.e(s57Var);
    }

    public final t57 a() {
        return this.a;
    }

    public final Integer b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v57)) {
            return false;
        }
        v57 v57Var = (v57) obj;
        return bi3.a(this.a, v57Var.a) && bi3.a(this.b, v57Var.b) && bi3.a(null, null) && bi3.a(null, null);
    }

    public final int hashCode() {
        return bi3.b(this.a, this.b, null, null);
    }
}

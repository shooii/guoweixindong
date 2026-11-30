package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gj extends hl0 {
    public final Context a;
    public final hc0 b;
    public final hc0 c;
    public final String d;

    public gj(Context context, hc0 hc0Var, hc0 hc0Var2, String str) {
        if (context == null) {
            lj5.a("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (hc0Var == null) {
            lj5.a("Null wallClock");
            throw null;
        }
        this.b = hc0Var;
        if (hc0Var2 == null) {
            lj5.a("Null monotonicClock");
            throw null;
        }
        this.c = hc0Var2;
        if (str != null) {
            this.d = str;
        } else {
            lj5.a("Null backendName");
            throw null;
        }
    }

    @Override // defpackage.hl0
    public Context b() {
        return this.a;
    }

    @Override // defpackage.hl0
    public String c() {
        return this.d;
    }

    @Override // defpackage.hl0
    public hc0 d() {
        return this.c;
    }

    @Override // defpackage.hl0
    public hc0 e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hl0) {
            hl0 hl0Var = (hl0) obj;
            if (this.a.equals(hl0Var.b()) && this.b.equals(hl0Var.e()) && this.c.equals(hl0Var.d()) && this.d.equals(hl0Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.a + ", wallClock=" + this.b + ", monotonicClock=" + this.c + ", backendName=" + this.d + "}";
    }
}

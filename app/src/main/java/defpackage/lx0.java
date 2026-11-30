package defpackage;

import com.umeng.analytics.pro.g;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class lx0 {
    public final Class a;
    public final int b;
    public final int c;

    public lx0(Class cls, int i, int i2) {
        this.a = (Class) gw3.c(cls, "Null dependency anInterface.");
        this.b = i;
        this.c = i2;
    }

    public static String a(int i) {
        if (i == 0) {
            return "direct";
        }
        if (i == 1) {
            return g.M;
        }
        if (i == 2) {
            return "deferred";
        }
        b75.a("Unsupported injection: ", i);
        return null;
    }

    public static lx0 g(Class cls) {
        return new lx0(cls, 1, 0);
    }

    public static lx0 h(Class cls) {
        return new lx0(cls, 1, 1);
    }

    public static lx0 i(Class cls) {
        return new lx0(cls, 2, 0);
    }

    public Class b() {
        return this.a;
    }

    public boolean c() {
        return this.c == 2;
    }

    public boolean d() {
        return this.c == 0;
    }

    public boolean e() {
        return this.b == 1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof lx0) {
            lx0 lx0Var = (lx0) obj;
            if (this.a == lx0Var.a && this.b == lx0Var.b && this.c == lx0Var.c) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.b == 2;
    }

    public int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i = this.b;
        if (i == 1) {
            str = "required";
        } else {
            str = i == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        sb.append(a(this.c));
        sb.append("}");
        return sb.toString();
    }
}

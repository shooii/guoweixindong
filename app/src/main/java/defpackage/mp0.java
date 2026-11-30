package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mp0 {
    public final String a;
    public final zr1 b;
    public final zr1 c;
    public final int d;
    public final int e;

    public mp0(String str, zr1 zr1Var, zr1 zr1Var2, int i, int i2) {
        fw3.d(i == 0 || i2 == 0);
        fw3.d(true ^ TextUtils.isEmpty(str));
        this.a = str;
        this.b = (zr1) fw3.n(zr1Var);
        this.c = (zr1) fw3.n(zr1Var2);
        this.d = i;
        this.e = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mp0.class == obj.getClass()) {
            mp0 mp0Var = (mp0) obj;
            if (this.d == mp0Var.d && this.e == mp0Var.e && this.a.equals(mp0Var.a) && this.b.equals(mp0Var.b) && this.c.equals(mp0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.d) * 31) + this.e) * 31) + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }
}

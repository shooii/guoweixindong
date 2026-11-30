package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class bv2 implements zu2 {
    public String a;
    public int b;
    public int c;

    public bv2(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bv2)) {
            return false;
        }
        bv2 bv2Var = (bv2) obj;
        if (this.b < 0 || bv2Var.b < 0) {
            return TextUtils.equals(this.a, bv2Var.a) && this.c == bv2Var.c;
        }
        return TextUtils.equals(this.a, bv2Var.a) && this.b == bv2Var.b && this.c == bv2Var.c;
    }

    public int hashCode() {
        return di3.b(this.a, Integer.valueOf(this.c));
    }
}

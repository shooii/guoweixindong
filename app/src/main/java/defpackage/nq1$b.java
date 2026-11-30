package defpackage;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nq1$b {
    public final SparseBooleanArray a = new SparseBooleanArray();
    public boolean b;

    public nq1$b a(int i) {
        fw3.s(!this.b);
        this.a.append(i, true);
        return this;
    }

    public nq1$b b(nq1 nq1Var) {
        for (int i = 0; i < nq1Var.d(); i++) {
            a(nq1Var.c(i));
        }
        return this;
    }

    public nq1$b c(int... iArr) {
        for (int i : iArr) {
            a(i);
        }
        return this;
    }

    public nq1$b d(int i, boolean z) {
        return z ? a(i) : this;
    }

    public nq1 e() {
        fw3.s(!this.b);
        this.b = true;
        return new nq1(this.a, null);
    }
}

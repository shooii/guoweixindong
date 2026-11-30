package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i9$b {
    public final nq1 a;
    public final SparseArray b;

    public i9$b(nq1 nq1Var, SparseArray sparseArray) {
        this.a = nq1Var;
        SparseArray sparseArray2 = new SparseArray(nq1Var.d());
        for (int i = 0; i < nq1Var.d(); i++) {
            int iC = nq1Var.c(i);
            sparseArray2.append(iC, (i9$a) fw3.n((i9$a) sparseArray.get(iC)));
        }
        this.b = sparseArray2;
    }

    public boolean a(int i) {
        return this.a.a(i);
    }

    public int b(int i) {
        return this.a.c(i);
    }

    public i9$a c(int i) {
        return (i9$a) fw3.n((i9$a) this.b.get(i));
    }

    public int d() {
        return this.a.d();
    }
}

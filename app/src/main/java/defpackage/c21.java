package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c21 implements g25 {
    public final byte[] a = new byte[4096];

    @Override // defpackage.g25
    public void c(op3 op3Var, int i, int i2) {
        op3Var.g0(i);
    }

    @Override // defpackage.g25
    public int f(ln0 ln0Var, int i, boolean z, int i2) throws EOFException {
        int i3 = ln0Var.read(this.a, 0, Math.min(this.a.length, i));
        if (i3 != -1) {
            return i3;
        }
        if (z) {
            return -1;
        }
        xk5.a();
        return 0;
    }

    @Override // defpackage.g25
    public void g(zr1 zr1Var) {
    }

    @Override // defpackage.g25
    public void b(long j, int i, int i2, int i3, g25$a g25_a) {
    }
}

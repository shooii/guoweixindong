package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class t52 {
    public final op3 a = new op3(10);

    public wx2 a(od1 od1Var, r52$a r52_a, int i) {
        wx2 wx2VarE = null;
        int i2 = 0;
        while (b(od1Var, i)) {
            int iG = this.a.g();
            this.a.g0(6);
            int iP = this.a.P();
            int i3 = iP + 10;
            if (wx2VarE == null) {
                byte[] bArr = new byte[i3];
                System.arraycopy(this.a.f(), iG, bArr, 0, 10);
                od1Var.o(bArr, 10, iP);
                wx2VarE = new r52(r52_a).e(bArr, i3);
            } else {
                od1Var.k(iP);
            }
            i2 += i3;
        }
        od1Var.g();
        od1Var.k(i2);
        return wx2VarE;
    }

    public final boolean b(od1 od1Var, int i) {
        int i2 = 0;
        do {
            int i3 = i2 % 10;
            int i4 = i3 + 10;
            if (i3 == 0 && i2 != 0) {
                System.arraycopy(this.a.f(), 10, this.a.f(), 0, 9);
            }
            int i5 = i2 != 0 ? 1 : 10;
            try {
                od1Var.o(this.a.f(), i4 - i5, i5);
                this.a.f0(i3);
                this.a.e0(i4);
                if (this.a.r() == 4801587) {
                    return true;
                }
                if (q23.j(this.a.p()) != -1) {
                    return false;
                }
                if (i2 == 0) {
                    this.a.d(20);
                }
                i2++;
            } catch (EOFException unused) {
            }
        } while (i2 <= i);
        return false;
    }
}

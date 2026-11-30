package defpackage;

import com.google.common.collect.p;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sn3 extends fn4 {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean n(op3 op3Var, byte[] bArr) {
        if (op3Var.a() < bArr.length) {
            return false;
        }
        int iG = op3Var.g();
        byte[] bArr2 = new byte[bArr.length];
        op3Var.u(bArr2, 0, bArr.length);
        op3Var.f0(iG);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean o(op3 op3Var) {
        return n(op3Var, o);
    }

    @Override // defpackage.fn4
    public long f(op3 op3Var) {
        return c(wn3.e(op3Var.f()));
    }

    @Override // defpackage.fn4
    public boolean i(op3 op3Var, long j, fn4$b fn4_b) {
        if (n(op3Var, o)) {
            byte[] bArrCopyOf = Arrays.copyOf(op3Var.f(), op3Var.j());
            int iC = wn3.c(bArrCopyOf);
            List listA = wn3.a(bArrCopyOf);
            if (fn4_b.a != null) {
                return true;
            }
            fn4_b.a = new zr1$b().W("audio/ogg").y0("audio/opus").T(iC).z0(48000).k0(listA).P();
            return true;
        }
        byte[] bArr = p;
        if (!n(op3Var, bArr)) {
            fw3.n(fn4_b.a);
            return false;
        }
        fw3.n(fn4_b.a);
        if (this.n) {
            return true;
        }
        this.n = true;
        op3Var.g0(bArr.length);
        wx2 wx2VarD = ie5.d(p.copyOf(ie5.k(op3Var, false, false).b));
        if (wx2VarD == null) {
            return true;
        }
        fn4_b.a = fn4_b.a.b().r0(wx2VarD.b(fn4_b.a.l)).P();
        return true;
    }

    @Override // defpackage.fn4
    public void l(boolean z) {
        super.l(z);
        if (z) {
            this.n = false;
        }
    }
}

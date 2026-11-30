package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jq1 extends fn4 {
    public lq1 n;
    public jq1$a o;

    public static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean p(op3 op3Var) {
        return op3Var.a() >= 5 && op3Var.Q() == 127 && op3Var.S() == 1179402563;
    }

    @Override // defpackage.fn4
    public long f(op3 op3Var) {
        if (o(op3Var.f())) {
            return n(op3Var);
        }
        return -1L;
    }

    @Override // defpackage.fn4
    public boolean i(op3 op3Var, long j, fn4$b fn4_b) {
        byte[] bArrF = op3Var.f();
        lq1 lq1Var = this.n;
        if (lq1Var == null) {
            lq1 lq1Var2 = new lq1(bArrF, 17);
            this.n = lq1Var2;
            fn4_b.a = lq1Var2.g(Arrays.copyOfRange(bArrF, 9, op3Var.j()), null).b().W("audio/ogg").P();
            return true;
        }
        if ((bArrF[0] & 127) == 3) {
            lq1$a lq1_aG = iq1.g(op3Var);
            lq1 lq1VarB = lq1Var.b(lq1_aG);
            this.n = lq1VarB;
            this.o = new jq1$a(lq1VarB, lq1_aG);
            return true;
        }
        if (!o(bArrF)) {
            return true;
        }
        jq1$a jq1_a = this.o;
        if (jq1_a != null) {
            jq1_a.d(j);
            fn4_b.b = this.o;
        }
        fw3.n(fn4_b.a);
        return false;
    }

    @Override // defpackage.fn4
    public void l(boolean z) {
        super.l(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }

    public final int n(op3 op3Var) {
        int i = (op3Var.f()[2] & Command.INFO_MAX_PACKET_SIZE) >> 4;
        if (i == 6 || i == 7) {
            op3Var.g0(4);
            op3Var.Z();
        }
        int iK = hq1.k(op3Var, i);
        op3Var.f0(0);
        return iK;
    }
}

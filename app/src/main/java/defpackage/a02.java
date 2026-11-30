package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a02 {
    public static boolean a(od1 od1Var, boolean z) {
        int i;
        op3 op3Var = new op3(16);
        boolean z2 = true;
        while (true) {
            op3Var.b0(8);
            if (!od1Var.e(op3Var.f(), 0, 8, true)) {
                return false;
            }
            long jS = op3Var.S();
            int iZ = op3Var.z();
            if (jS != 1) {
                i = 8;
            } else {
                if (!od1Var.e(op3Var.f(), 8, 8, true)) {
                    return false;
                }
                jS = op3Var.X();
                i = 16;
            }
            long j = i;
            if (jS < j) {
                return false;
            }
            int i2 = (int) (jS - j);
            if (z2) {
                if (iZ != 1718909296 || i2 < 8) {
                    return false;
                }
                op3Var.b0(4);
                od1Var.o(op3Var.f(), 0, 4);
                if (op3Var.z() != 1751476579) {
                    return false;
                }
                if (!z) {
                    return true;
                }
                od1Var.k(i2 - 4);
                z2 = false;
            } else {
                if (iZ == 1836086884) {
                    return true;
                }
                if (i2 != 0) {
                    od1Var.k(i2);
                }
            }
        }
    }
}

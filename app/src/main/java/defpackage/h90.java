package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class h90 {
    public static void a(long j, op3 op3Var, g25[] g25VarArr) {
        while (true) {
            if (op3Var.a() <= 1) {
                return;
            }
            int iC = c(op3Var);
            int iC2 = c(op3Var);
            int iG = op3Var.g() + iC2;
            if (iC2 == -1 || iC2 > op3Var.a()) {
                nn2.h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iG = op3Var.j();
            } else if (iC == 4 && iC2 >= 8) {
                int iQ = op3Var.Q();
                int iY = op3Var.Y();
                int iZ = iY == 49 ? op3Var.z() : 0;
                int iQ2 = op3Var.Q();
                if (iY == 47) {
                    op3Var.g0(1);
                }
                boolean z = iQ == 181 && (iY == 49 || iY == 47) && iQ2 == 3;
                if (iY == 49) {
                    z &= iZ == 1195456820;
                }
                if (z) {
                    b(j, op3Var, g25VarArr);
                }
            }
            op3Var.f0(iG);
        }
    }

    public static void b(long j, op3 op3Var, g25[] g25VarArr) {
        int iQ = op3Var.Q();
        if ((iQ & 64) != 0) {
            op3Var.g0(1);
            int i = (iQ & 31) * 3;
            int iG = op3Var.g();
            for (g25 g25Var : g25VarArr) {
                op3Var.f0(iG);
                g25Var.a(op3Var, i);
                fw3.s(j != -9223372036854775807L);
                g25Var.b(j, 1, i, 0, null);
            }
        }
    }

    public static int c(op3 op3Var) {
        int i = 0;
        while (op3Var.a() != 0) {
            int iQ = op3Var.Q();
            i += iQ;
            if (iQ != 255) {
                return i;
            }
        }
        return -1;
    }
}

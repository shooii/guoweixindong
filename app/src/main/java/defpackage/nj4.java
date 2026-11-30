package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class nj4 {
    public static int a(int i, op3 op3Var, int i2) {
        if (i == 12) {
            return 240;
        }
        if (i == 13) {
            return 120;
        }
        if (i == 21 && op3Var.a() >= 8 && op3Var.g() + 8 <= i2) {
            int iZ = op3Var.z();
            int iZ2 = op3Var.z();
            if (iZ >= 12 && iZ2 == 1936877170) {
                return op3Var.R();
            }
        }
        return -2147483647;
    }

    public static wx2 b(op3 op3Var, int i) {
        op3Var.g0(12);
        while (op3Var.g() < i) {
            int iG = op3Var.g();
            int iZ = op3Var.z();
            if (op3Var.z() == 1935766900) {
                if (iZ < 16) {
                    return null;
                }
                op3Var.g0(4);
                int i2 = -1;
                int i3 = 0;
                for (int i4 = 0; i4 < 2; i4++) {
                    int iQ = op3Var.Q();
                    int iQ2 = op3Var.Q();
                    if (iQ == 0) {
                        i2 = iQ2;
                    } else if (iQ == 1) {
                        i3 = iQ2;
                    }
                }
                int iA = a(i2, op3Var, i);
                if (iA == -2147483647) {
                    return null;
                }
                return new wx2(new oj4(iA, i3));
            }
            op3Var.f0(iG + iZ);
        }
        return null;
    }
}

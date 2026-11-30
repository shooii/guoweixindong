package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class hq1 {
    public static boolean a(op3 op3Var, lq1 lq1Var, int i, long j) {
        int iK = k(op3Var, i);
        long j2 = lq1Var.j;
        return iK != -1 && (((j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)) == 0 || ((j + ((long) iK)) > j2 ? 1 : ((j + ((long) iK)) == j2 ? 0 : -1)) >= 0) || iK >= lq1Var.a) && iK <= lq1Var.b;
    }

    public static boolean b(op3 op3Var, int i) {
        return op3Var.Q() == f85.x(op3Var.f(), i, op3Var.g() - 1, 0);
    }

    public static boolean c(op3 op3Var, lq1 lq1Var, boolean z, hq1$a hq1_a) {
        try {
            long jZ = op3Var.Z();
            if (!z) {
                jZ *= (long) lq1Var.b;
            }
            long j = lq1Var.j;
            if (j != 0 && jZ > j) {
                return false;
            }
            hq1_a.a = jZ;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean d(op3 op3Var, lq1 lq1Var, int i, hq1$a hq1_a) {
        int iG = op3Var.g();
        long jS = op3Var.S();
        long j = jS >>> 16;
        if (j != i) {
            return false;
        }
        return g((int) ((jS >> 4) & 15), lq1Var) && f((int) ((jS >> 1) & 7), lq1Var) && !(((jS & 1) > 1L ? 1 : ((jS & 1) == 1L ? 0 : -1)) == 0) && c(op3Var, lq1Var, ((j & 1) > 1L ? 1 : ((j & 1) == 1L ? 0 : -1)) == 0, hq1_a) && a(op3Var, lq1Var, (int) ((jS >> 12) & 15), hq1_a.a) && e(op3Var, lq1Var, (int) ((jS >> 8) & 15)) && b(op3Var, iG) && h(op3Var);
    }

    public static boolean e(op3 op3Var, lq1 lq1Var, int i) {
        int i2 = lq1Var.e;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            return i == lq1Var.f;
        }
        if (i == 12) {
            return op3Var.Q() * 1000 == i2;
        }
        if (i <= 14) {
            int iY = op3Var.Y();
            if (i == 14) {
                iY *= 10;
            }
            if (iY == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(int i, lq1 lq1Var) {
        return i == 0 || i == lq1Var.i;
    }

    public static boolean g(int i, lq1 lq1Var) {
        if (i <= 7) {
            return i == lq1Var.g - 1;
        }
        return i <= 10 && lq1Var.g == 2;
    }

    public static boolean h(op3 op3Var) {
        if (op3Var.a() == 0) {
            return true;
        }
        int iQ = op3Var.q();
        if ((iQ & 128) != 0) {
            return false;
        }
        int i = (iQ & 126) >> 1;
        if ((i < 2 || i > 7) && (i < 13 || i > 31)) {
            return true;
        }
        nn2.f("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i);
        return false;
    }

    public static boolean i(od1 od1Var, lq1 lq1Var, int i, hq1$a hq1_a) {
        long j = od1Var.j();
        op3 op3Var = new op3(17);
        od1Var.o(op3Var.f(), 0, 2);
        if (op3Var.l() != i) {
            od1Var.g();
            od1Var.k((int) (j - od1Var.getPosition()));
            return false;
        }
        op3Var.e0(qd1.d(od1Var, op3Var.f(), 2, 15) + 2);
        od1Var.g();
        od1Var.k((int) (j - od1Var.getPosition()));
        return d(op3Var, lq1Var, i, hq1_a);
    }

    public static long j(od1 od1Var, lq1 lq1Var) throws rp3 {
        od1Var.g();
        od1Var.k(1);
        byte[] bArr = new byte[1];
        od1Var.o(bArr, 0, 1);
        boolean z = (bArr[0] & 1) == 1;
        od1Var.k(2);
        int i = z ? 7 : 6;
        op3 op3Var = new op3(i);
        op3Var.e0(qd1.d(od1Var, op3Var.f(), 0, i));
        od1Var.g();
        hq1$a hq1_a = new hq1$a();
        if (c(op3Var, lq1Var, z, hq1_a)) {
            return hq1_a.a;
        }
        throw rp3.createForMalformedContainer(null, null);
    }

    public static int k(op3 op3Var, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return op3Var.Q() + 1;
            case 7:
                return op3Var.Y() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }
}

package defpackage;

import com.google.common.collect.p;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class iq1 {
    public static boolean a(od1 od1Var) {
        op3 op3Var = new op3(4);
        od1Var.o(op3Var.f(), 0, 4);
        return op3Var.S() == 1716281667;
    }

    public static int b(od1 od1Var) throws rp3 {
        od1Var.g();
        op3 op3Var = new op3(2);
        od1Var.o(op3Var.f(), 0, 2);
        int iY = op3Var.Y();
        if ((iY >> 2) == 16382) {
            od1Var.g();
            return iY;
        }
        od1Var.g();
        throw rp3.createForMalformedContainer("First frame does not start with sync code.", null);
    }

    public static wx2 c(od1 od1Var, boolean z) {
        wx2 wx2VarA = new t52().a(od1Var, z ? null : r52.b, 0);
        if (wx2VarA == null || wx2VarA.j() == 0) {
            return null;
        }
        return wx2VarA;
    }

    public static wx2 d(od1 od1Var, boolean z) {
        od1Var.g();
        long j = od1Var.j();
        wx2 wx2VarC = c(od1Var, z);
        od1Var.m((int) (od1Var.j() - j));
        return wx2VarC;
    }

    public static boolean e(od1 od1Var, iq1$a iq1_a) {
        od1Var.g();
        np3 np3Var = new np3(new byte[4]);
        od1Var.o(np3Var.a, 0, 4);
        boolean zG = np3Var.g();
        int iH = np3Var.h(7);
        int iH2 = np3Var.h(24) + 4;
        if (iH == 0) {
            iq1_a.a = h(od1Var);
            return zG;
        }
        lq1 lq1Var = iq1_a.a;
        if (lq1Var == null) {
            ce4.a();
            return false;
        }
        if (iH == 3) {
            iq1_a.a = lq1Var.b(f(od1Var, iH2));
            return zG;
        }
        if (iH == 4) {
            iq1_a.a = lq1Var.c(j(od1Var, iH2));
            return zG;
        }
        if (iH != 6) {
            od1Var.m(iH2);
            return zG;
        }
        op3 op3Var = new op3(iH2);
        od1Var.readFully(op3Var.f(), 0, iH2);
        op3Var.g0(4);
        iq1_a.a = lq1Var.a(p.of(it3.d(op3Var)));
        return zG;
    }

    public static lq1$a f(od1 od1Var, int i) {
        op3 op3Var = new op3(i);
        od1Var.readFully(op3Var.f(), 0, i);
        return g(op3Var);
    }

    public static lq1$a g(op3 op3Var) {
        op3Var.g0(1);
        int iT = op3Var.T();
        long jG = ((long) op3Var.g()) + ((long) iT);
        int i = iT / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            long J = op3Var.J();
            if (J == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = J;
            jArrCopyOf2[i2] = op3Var.J();
            op3Var.g0(2);
        }
        op3Var.g0((int) (jG - ((long) op3Var.g())));
        return new lq1$a(jArrCopyOf, jArrCopyOf2);
    }

    public static lq1 h(od1 od1Var) {
        byte[] bArr = new byte[38];
        od1Var.readFully(bArr, 0, 38);
        return new lq1(bArr, 4);
    }

    public static void i(od1 od1Var) throws rp3 {
        op3 op3Var = new op3(4);
        od1Var.readFully(op3Var.f(), 0, 4);
        if (op3Var.S() != 1716281667) {
            throw rp3.createForMalformedContainer("Failed to read FLAC stream marker.", null);
        }
    }

    public static List j(od1 od1Var, int i) {
        op3 op3Var = new op3(i);
        od1Var.readFully(op3Var.f(), 0, i);
        op3Var.g0(4);
        return Arrays.asList(ie5.k(op3Var, false, false).b);
    }
}

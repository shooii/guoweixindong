package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class bn5 extends kq5 {
    public static int a(iq5 iq5Var) {
        return iq5Var.n();
    }

    public static int b(iq5 iq5Var, int i, int i2, int i3) {
        iq5Var.q(3);
        h(iq5Var, i3);
        g(iq5Var, i2);
        e(iq5Var, i);
        return a(iq5Var);
    }

    public static int c(iq5 iq5Var, byte[] bArr) {
        iq5Var.h(1, bArr.length, 1);
        for (int length = bArr.length - 1; length >= 0; length--) {
            iq5Var.d(bArr[length]);
        }
        return iq5Var.a();
    }

    public static int d(iq5 iq5Var, int[] iArr) {
        iq5Var.h(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            iq5Var.e(iArr[length]);
        }
        return iq5Var.a();
    }

    private static void e(iq5 iq5Var, int i) {
        iq5Var.r(0, i);
    }

    public static int f(iq5 iq5Var, byte[] bArr) {
        iq5Var.h(1, bArr.length, 1);
        for (int length = bArr.length - 1; length >= 0; length--) {
            iq5Var.d(bArr[length]);
        }
        return iq5Var.a();
    }

    private static void g(iq5 iq5Var, int i) {
        iq5Var.r(1, i);
    }

    private static void h(iq5 iq5Var, int i) {
        iq5Var.r(2, i);
    }
}

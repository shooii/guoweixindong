package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class gn5 extends kq5 {
    private static int a(iq5 iq5Var) {
        return iq5Var.n();
    }

    public static int b(iq5 iq5Var, byte b, int i) {
        iq5Var.q(2);
        e(iq5Var, i);
        d(iq5Var, b);
        return a(iq5Var);
    }

    public static int c(iq5 iq5Var, byte[] bArr) {
        iq5Var.h(1, bArr.length, 1);
        for (int length = bArr.length - 1; length >= 0; length--) {
            iq5Var.d(bArr[length]);
        }
        return iq5Var.a();
    }

    private static void d(iq5 iq5Var, byte b) {
        iq5Var.f(0, b);
    }

    private static void e(iq5 iq5Var, int i) {
        iq5Var.r(1, i);
    }
}

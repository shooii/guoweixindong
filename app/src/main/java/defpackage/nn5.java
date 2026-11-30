package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class nn5 extends kq5 {
    private static int a(iq5 iq5Var) {
        return iq5Var.n();
    }

    public static int b(iq5 iq5Var, int i) {
        iq5Var.q(1);
        d(iq5Var, i);
        return a(iq5Var);
    }

    public static int c(iq5 iq5Var, int[] iArr) {
        iq5Var.h(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            iq5Var.e(iArr[length]);
        }
        return iq5Var.a();
    }

    private static void d(iq5 iq5Var, int i) {
        iq5Var.r(0, i);
    }
}

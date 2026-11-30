package androidx.media3.exoplayer;

import defpackage.zr1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface q {
    static int D(int i, int i2, int i3, int i4, int i5, int i6) {
        return i | i2 | i3 | i4 | i5 | i6;
    }

    static int G(int i) {
        return i & 64;
    }

    static int R(int i) {
        return i & 7;
    }

    static int k(int i) {
        return i & 384;
    }

    static boolean m(int i, boolean z) {
        int iR = R(i);
        if (iR != 4) {
            return z && iR == 3;
        }
        return true;
    }

    static int p(int i, int i2, int i3, int i4, int i5) {
        return D(i, i2, i3, i4, i5, 0);
    }

    static int q(int i, int i2, int i3, int i4) {
        return D(i, i2, i3, 0, 128, i4);
    }

    static int r(int i) {
        return i & 32;
    }

    static int s(int i) {
        return i & 24;
    }

    static int t(int i) {
        return q(i, 0, 0, 0);
    }

    static int x(int i) {
        return i & 3584;
    }

    void K(q$a q_a);

    int N();

    int a(zr1 zr1Var);

    int f();

    String getName();

    void i();
}

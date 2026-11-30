package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class l34 extends k34 {
    public static int b(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static int c(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    public static int d(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static z92 e(int i, int i2) {
        return z92.d.a(i, i2, -1);
    }

    public static z92 f(z92 z92Var, int i) {
        z92Var.getClass();
        k34.a(i > 0, Integer.valueOf(i));
        z92$a z92_a = z92.d;
        int iA = z92Var.a();
        int iC = z92Var.c();
        if (z92Var.d() <= 0) {
            i = -i;
        }
        return z92_a.a(iA, iC, i);
    }

    public static ba2 g(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? ba2.e.a() : new ba2(i, i2 - 1);
    }
}

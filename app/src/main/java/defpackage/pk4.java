package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class pk4 {
    public static final Object a = new Object();

    public static final /* synthetic */ void a(ok4 ok4Var) {
        d(ok4Var);
    }

    public static final /* synthetic */ Object b() {
        return a;
    }

    public static final Object c(ok4 ok4Var, int i) {
        Object obj;
        ok4Var.getClass();
        int iA = bk0.a(ok4Var.b, ok4Var.d, i);
        if (iA < 0 || (obj = ok4Var.c[iA]) == a) {
            return null;
        }
        return obj;
    }

    public static final void d(ok4 ok4Var) {
        int i = ok4Var.d;
        int[] iArr = ok4Var.b;
        Object[] objArr = ok4Var.c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        ok4Var.a = false;
        ok4Var.d = i2;
    }
}

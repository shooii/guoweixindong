package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class wd {
    public static final void a(ud udVar, int i) {
        udVar.getClass();
        udVar.j(new int[i]);
        udVar.i(new Object[i]);
    }

    public static final int b(ud udVar, int i) {
        udVar.getClass();
        try {
            return bk0.a(udVar.d(), udVar.g(), i);
        } catch (IndexOutOfBoundsException unused) {
            td.a();
            return 0;
        }
    }

    public static final int c(ud udVar, Object obj, int i) {
        udVar.getClass();
        int iG = udVar.g();
        if (iG == 0) {
            return -1;
        }
        int iB = b(udVar, i);
        if (iB < 0 || nc2.a(obj, udVar.c()[iB])) {
            return iB;
        }
        int i2 = iB + 1;
        while (i2 < iG && udVar.d()[i2] == i) {
            if (nc2.a(obj, udVar.c()[i2])) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iB - 1; i3 >= 0 && udVar.d()[i3] == i; i3--) {
            if (nc2.a(obj, udVar.c()[i3])) {
                return i3;
            }
        }
        return ~i2;
    }

    public static final int d(ud udVar) {
        udVar.getClass();
        return c(udVar, null, 0);
    }
}

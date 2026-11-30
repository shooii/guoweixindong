package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class el {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final float k;
    public final String l;

    public el(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f, String str) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = f;
        this.l = str;
    }

    public static byte[] a(op3 op3Var) {
        int iY = op3Var.Y();
        int iG = op3Var.g();
        op3Var.g0(iY);
        return zc0.k(op3Var.f(), iG, iY);
    }

    public static el b(op3 op3Var) {
        String strG;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        int i7;
        int i8;
        try {
            op3Var.g0(4);
            int iQ = (op3Var.Q() & 3) + 1;
            if (iQ == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iQ2 = op3Var.Q() & 31;
            for (int i9 = 0; i9 < iQ2; i9++) {
                arrayList.add(a(op3Var));
            }
            int iQ3 = op3Var.Q();
            for (int i10 = 0; i10 < iQ3; i10++) {
                arrayList.add(a(op3Var));
            }
            if (iQ2 > 0) {
                o33$m o33_mD = o33.D((byte[]) arrayList.get(0), o33.a.length, ((byte[]) arrayList.get(0)).length);
                int i11 = o33_mD.f;
                int i12 = o33_mD.g;
                int i13 = o33_mD.i + 8;
                int i14 = o33_mD.j + 8;
                int i15 = o33_mD.q;
                int i16 = o33_mD.r;
                int i17 = o33_mD.s;
                int i18 = o33_mD.t;
                float f2 = o33_mD.h;
                strG = zc0.g(o33_mD.a, o33_mD.b, o33_mD.c);
                i5 = i17;
                i6 = i18;
                f = f2;
                i4 = i14;
                i7 = i15;
                i8 = i16;
                i = i11;
                i2 = i12;
                i3 = i13;
            } else {
                strG = null;
                i = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = 16;
                f = 1.0f;
                i7 = -1;
                i8 = -1;
            }
            return new el(arrayList, iQ, i, i2, i3, i4, i7, i8, i5, i6, f, strG);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw rp3.createForMalformedContainer("Error parsing AVC config", e);
        }
    }
}

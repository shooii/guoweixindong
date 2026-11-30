package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class cm3 {
    public int a = -1;
    public int b = -1;

    public abstract int a();

    public final void b(int i, float f) {
        float f2 = i + f;
        float fA = a() - 1;
        if (f2 == fA) {
            f2 = fA - 1.0E-4f;
        }
        int i2 = (int) f2;
        int i3 = i2 + 1;
        if (i3 > fA || i2 < 0) {
            return;
        }
        c(i2, i3, f2 % 1.0f);
        int i4 = this.a;
        if (i4 != -1) {
            if (i2 > i4) {
                Iterator it = l34.g(i4, i2).iterator();
                while (it.hasNext()) {
                    d(((x92) it).nextInt());
                }
            }
            int i5 = this.b;
            if (i3 < i5) {
                d(i5);
                Iterator it2 = new ba2(i2 + 2, this.b).iterator();
                while (it2.hasNext()) {
                    d(((x92) it2).nextInt());
                }
            }
        }
        this.a = i2;
        this.b = i3;
    }

    public abstract void c(int i, int i2, float f);

    public abstract void d(int i);
}

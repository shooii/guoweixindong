package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class lq {
    public static kq a(List list) {
        int size = list.size() << 1;
        int i = size - 1;
        if (((yc1) list.get(list.size() - 1)).c() == null) {
            i = size - 2;
        }
        kq kqVar = new kq(i * 12);
        int i2 = 0;
        int iB = ((yc1) list.get(0)).c().b();
        for (int i3 = 11; i3 >= 0; i3--) {
            if (((1 << i3) & iB) != 0) {
                kqVar.k(i2);
            }
            i2++;
        }
        for (int i4 = 1; i4 < list.size(); i4++) {
            yc1 yc1Var = (yc1) list.get(i4);
            int iB2 = yc1Var.b().b();
            for (int i5 = 11; i5 >= 0; i5--) {
                if (((1 << i5) & iB2) != 0) {
                    kqVar.k(i2);
                }
                i2++;
            }
            if (yc1Var.c() != null) {
                int iB3 = yc1Var.c().b();
                for (int i6 = 11; i6 >= 0; i6--) {
                    if (((1 << i6) & iB3) != 0) {
                        kqVar.k(i2);
                    }
                    i2++;
                }
            }
        }
        return kqVar;
    }
}

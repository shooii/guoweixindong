package defpackage;

import android.graphics.Point;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class l25 {
    public static o25 a(ir2$a ir2_a, i25[] i25VarArr) {
        List[] listArr = new List[i25VarArr.length];
        for (int i = 0; i < i25VarArr.length; i++) {
            i25 i25Var = i25VarArr[i];
            listArr[i] = i25Var != null ? p.of(i25Var) : p.of();
        }
        return b(ir2_a, listArr);
    }

    public static o25 b(ir2$a ir2_a, List[] listArr) {
        boolean z;
        p$a p_a = new p$a();
        for (int i = 0; i < ir2_a.d(); i++) {
            e25 e25VarF = ir2_a.f(i);
            List list = listArr[i];
            for (int i2 = 0; i2 < e25VarF.a; i2++) {
                d25 d25VarA = e25VarF.a(i2);
                boolean z2 = ir2_a.a(i, i2, false) != 0;
                int i3 = d25VarA.a;
                int[] iArr = new int[i3];
                boolean[] zArr = new boolean[i3];
                for (int i4 = 0; i4 < d25VarA.a; i4++) {
                    iArr[i4] = ir2_a.g(i, i2, i4);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= list.size()) {
                            z = false;
                            break;
                        }
                        i25 i25Var = (i25) list.get(i5);
                        if (i25Var.d().equals(d25VarA) && i25Var.c(i4) != -1) {
                            z = true;
                            break;
                        }
                        i5++;
                    }
                    zArr[i4] = z;
                }
                p_a.j(new o25$a(d25VarA, z2, iArr, zArr));
            }
        }
        e25 e25VarH = ir2_a.h();
        for (int i6 = 0; i6 < e25VarH.a; i6++) {
            d25 d25VarA2 = e25VarH.a(i6);
            int[] iArr2 = new int[d25VarA2.a];
            Arrays.fill(iArr2, 0);
            p_a.j(new o25$a(d25VarA2, false, iArr2, new boolean[d25VarA2.a]));
        }
        return new o25(p_a.n());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    public static Point c(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            if ((i3 > i4) == (i > i2)) {
                i2 = i;
                i = i2;
            }
        } else {
            i2 = i;
            i = i2;
        }
        int i5 = i3 * i;
        int i6 = i4 * i2;
        return i5 >= i6 ? new Point(i2, f85.j(i6, i3)) : new Point(f85.j(i5, i4), i);
    }
}

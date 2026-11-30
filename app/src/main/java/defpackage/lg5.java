package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lg5 implements eq4 {
    public final op3 a = new op3();
    public final gg5 b = new gg5();

    public static int c(op3 op3Var) {
        int i = -1;
        int iG = 0;
        while (i == -1) {
            iG = op3Var.g();
            String strB = op3Var.B();
            if (strB == null) {
                i = 0;
            } else if ("STYLE".equals(strB)) {
                i = 2;
            } else {
                i = strB.startsWith("NOTE") ? 1 : 3;
            }
        }
        op3Var.f0(iG);
        return i;
    }

    public static void d(op3 op3Var) {
        while (!TextUtils.isEmpty(op3Var.B())) {
        }
    }

    @Override // defpackage.eq4
    public void a(byte[] bArr, int i, int i2, eq4$b eq4_b, wj0 wj0Var) {
        ig5 ig5VarN;
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        ArrayList arrayList = new ArrayList();
        try {
            mg5.d(this.a);
            while (!TextUtils.isEmpty(this.a.B())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iC = c(this.a);
                if (iC == 0) {
                    yj2.c(new og5(arrayList2), eq4_b, wj0Var);
                    return;
                }
                if (iC == 1) {
                    d(this.a);
                } else if (iC == 2) {
                    if (!arrayList2.isEmpty()) {
                        xm5.a("A style block was found after the first cue.");
                        return;
                    } else {
                        this.a.B();
                        arrayList.addAll(this.b.d(this.a));
                    }
                } else if (iC == 3 && (ig5VarN = jg5.n(this.a, arrayList)) != null) {
                    arrayList2.add(ig5VarN);
                }
            }
        } catch (rp3 e) {
            throw new IllegalArgumentException(e);
        }
    }
}

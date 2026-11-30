package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o23 implements eq4 {
    public final op3 a = new op3();

    public static vl0 c(op3 op3Var, int i) {
        CharSequence charSequenceR = null;
        vl0$b vl0_bP = null;
        while (i > 0) {
            fw3.e(i >= 8, "Incomplete vtt cue box header found.");
            int iZ = op3Var.z();
            int iZ2 = op3Var.z();
            int i2 = iZ - 8;
            String strH = f85.H(op3Var.f(), op3Var.g(), i2);
            op3Var.g0(i2);
            i = (i - 8) - i2;
            if (iZ2 == 1937011815) {
                vl0_bP = jg5.p(strH);
            } else if (iZ2 == 1885436268) {
                charSequenceR = jg5.r(null, strH.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceR == null) {
            charSequenceR = "";
        }
        return vl0_bP != null ? vl0_bP.o(charSequenceR).a() : jg5.m(charSequenceR);
    }

    @Override // defpackage.eq4
    public void a(byte[] bArr, int i, int i2, eq4$b eq4_b, wj0 wj0Var) {
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        ArrayList arrayList = new ArrayList();
        while (this.a.a() > 0) {
            fw3.e(this.a.a() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iZ = this.a.z();
            int iZ2 = this.a.z();
            op3 op3Var = this.a;
            if (iZ2 == 1987343459) {
                arrayList.add(c(op3Var, iZ - 8));
            } else {
                op3Var.g0(iZ - 8);
            }
        }
        wj0Var.accept(new dm0(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}

package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class o55 extends s55 {
    public final s55 i = new u51();

    public static w74 s(w74 w74Var) throws as1 {
        String strF = w74Var.f();
        if (strF.charAt(0) != '0') {
            throw as1.getFormatInstance();
        }
        w74 w74Var2 = new w74(strF.substring(1), null, w74Var.e(), an.UPC_A);
        if (w74Var.d() != null) {
            w74Var2.g(w74Var.d());
        }
        return w74Var2;
    }

    @Override // defpackage.qm3, defpackage.q34
    public w74 a(hq hqVar, Map map) {
        return s(this.i.a(hqVar, map));
    }

    @Override // defpackage.qm3, defpackage.q34
    public w74 b(hq hqVar) {
        return s(this.i.b(hqVar));
    }

    @Override // defpackage.s55, defpackage.qm3
    public w74 c(int i, kq kqVar, Map map) {
        return s(this.i.c(i, kqVar, map));
    }

    @Override // defpackage.s55
    public int l(kq kqVar, int[] iArr, StringBuilder sb) {
        return this.i.l(kqVar, iArr, sb);
    }

    @Override // defpackage.s55
    public w74 m(int i, kq kqVar, int[] iArr, Map map) {
        return s(this.i.m(i, kqVar, iArr, map));
    }

    @Override // defpackage.s55
    public an q() {
        return an.UPC_A;
    }
}

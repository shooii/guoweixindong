package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qt1$n implements qt1$m {
    public final String a;
    public final int b;
    public final int c;
    public final /* synthetic */ qt1 d;

    public qt1$n(qt1 qt1Var, String str, int i, int i2) {
        this.d = qt1Var;
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.qt1$m
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        ws1 ws1Var = this.d.y;
        if (ws1Var == null || this.b >= 0 || this.a != null || !ws1Var.u().U0()) {
            return this.d.X0(arrayList, arrayList2, this.a, this.b, this.c);
        }
        return false;
    }
}

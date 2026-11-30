package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class gx4$a extends k74$e {
    public final /* synthetic */ ix4 a;
    public final /* synthetic */ gx4 b;

    public gx4$a(gx4 gx4Var, ix4 ix4Var) {
        this.b = gx4Var;
        this.a = ix4Var;
    }

    public void f(int i) {
        gx4.c(this.b, true);
        this.a.a(i);
    }

    public void g(Typeface typeface) {
        gx4 gx4Var = this.b;
        gx4.b(gx4Var, Typeface.create(typeface, gx4Var.e));
        gx4.c(this.b, true);
        this.a.b(gx4.a(this.b), false);
    }
}

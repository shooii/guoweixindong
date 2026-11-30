package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qu0$a extends qu0$b {
    public final boolean c;
    public boolean d;
    public ct1$a e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu0$a(sk4$c sk4_c, d70 d70Var, boolean z) {
        super(sk4_c, d70Var);
        sk4_c.getClass();
        d70Var.getClass();
        this.c = z;
    }

    public final ct1$a e(Context context) {
        context.getClass();
        if (this.d) {
            return this.e;
        }
        ct1$a ct1_aB = ct1.b(context, b().g(), b().f() == sk4$c$b.VISIBLE, this.c);
        this.e = ct1_aB;
        this.d = true;
        return ct1_aB;
    }
}

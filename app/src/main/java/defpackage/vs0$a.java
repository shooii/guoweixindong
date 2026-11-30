package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vs0$a implements pn0$a {
    public final Context a;
    public final pn0$a b;
    public s25 c;

    public vs0$a(Context context, pn0$a pn0_a) {
        this.a = context.getApplicationContext();
        this.b = (pn0$a) fw3.n(pn0_a);
    }

    @Override // defpackage.pn0$a
    public /* bridge */ /* synthetic */ pn0 a() {
        return b();
    }

    public vs0 b() {
        vs0 vs0Var = new vs0(this.a, this.b.a());
        s25 s25Var = this.c;
        if (s25Var != null) {
            vs0Var.i(s25Var);
        }
        return vs0Var;
    }

    public vs0$a(Context context) {
        this(context, new qt0$b());
    }
}

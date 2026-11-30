package defpackage;

import android.content.Context;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ux3 {
    public static final ux3$a b = new ux3$a(null);
    public static final ux3 c = new ux3(new ok2());
    public final ok2 a;

    public ux3(ok2 ok2Var) {
        this.a = ok2Var;
    }

    public static final /* synthetic */ ux3 a() {
        return c;
    }

    public static final /* synthetic */ yl2 b(ux3 ux3Var, Context context) {
        return ux3Var.f(context);
    }

    public static final yl2 e(Context context) {
        return b.c(context);
    }

    public final r20 c(uk2 uk2Var, b60 b60Var, c75... c75VarArr) {
        uk2Var.getClass();
        b60Var.getClass();
        c75VarArr.getClass();
        return this.a.m(uk2Var, b60Var, (c75[]) Arrays.copyOf(c75VarArr, c75VarArr.length));
    }

    public List d() {
        return this.a.q();
    }

    public final yl2 f(Context context) {
        return this.a.v(context, null);
    }

    public final void g() {
        this.a.B();
    }
}

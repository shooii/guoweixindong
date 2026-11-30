package defpackage;

import android.content.Context;
import android.media.AudioFormat;
import android.os.Build$VERSION;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class js0 implements ms0$b {
    public final Context a;
    public Boolean b;

    public js0(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    @Override // defpackage.ms0$b
    public jg a(zr1 zr1Var, gf gfVar) {
        int i;
        fw3.n(zr1Var);
        fw3.n(gfVar);
        if (zr1Var.H == -1) {
            return jg.d;
        }
        boolean zB = b(this.a);
        int iD = vz2.d((String) fw3.n(zr1Var.o), zr1Var.k);
        if (iD == 0 || (i = Build$VERSION.SDK_INT) < f85.J(iD)) {
            return jg.d;
        }
        int iL = f85.L(zr1Var.G);
        if (iL == 0) {
            return jg.d;
        }
        try {
            AudioFormat audioFormatK = f85.K(zr1Var.H, iL, iD);
            return i >= 31 ? js0$b.a(audioFormatK, gfVar.a(), zB) : js0$a.a(audioFormatK, gfVar.a(), zB);
        } catch (IllegalArgumentException unused) {
            return jg.d;
        }
    }

    public final boolean b(Context context) {
        Boolean boolValueOf;
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context != null) {
            String parameters = ig.c(context).getParameters("offloadVariableRateSupported");
            boolValueOf = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            this.b = boolValueOf;
        } else {
            boolValueOf = Boolean.FALSE;
            this.b = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}

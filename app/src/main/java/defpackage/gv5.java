package defpackage;

import android.content.Context;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gv5 extends jy1 implements o03 {
    public static final pa$g k;
    public static final pa$a l;
    public static final pa m;

    static {
        pa$g pa_g = new pa$g();
        k = pa_g;
        xu5 xu5Var = new xu5();
        l = xu5Var;
        m = new pa("ModuleInstall.API", xu5Var, pa_g);
    }

    public gv5(Context context) {
        super(context, m, pa$d.a, jy1$a.c);
    }

    public static final ya n(boolean z, en3... en3VarArr) {
        ew3.l(en3VarArr, "Requested APIs must not be null.");
        ew3.b(en3VarArr.length > 0, "Please provide at least one OptionalModuleApi.");
        for (en3 en3Var : en3VarArr) {
            ew3.l(en3Var, "Requested API must not be null.");
        }
        return ya.c(Arrays.asList(en3VarArr), z);
    }

    @Override // defpackage.o03
    public final kw4 b(en3... en3VarArr) {
        ya yaVarN = n(false, en3VarArr);
        if (yaVarN.b().isEmpty()) {
            return sw4.d(new m03(true, 0));
        }
        lw4$a lw4_aA = lw4.a();
        lw4_aA.d(dv5.a);
        lw4_aA.e(27301);
        lw4_aA.c(false);
        lw4_aA.b(new hu5(this, yaVarN));
        return f(lw4_aA.a());
    }

    @Override // defpackage.o03
    public final kw4 c(q03 q03Var) {
        ya yaVarA = ya.a(q03Var);
        q03Var.b();
        q03Var.c();
        if (yaVarA.b().isEmpty()) {
            return sw4.d(new r03(0));
        }
        lw4$a lw4_aA = lw4.a();
        lw4_aA.d(dv5.a);
        lw4_aA.c(true);
        lw4_aA.e(27304);
        lw4_aA.b(new ru5(this, yaVarA));
        return f(lw4_aA.a());
    }
}

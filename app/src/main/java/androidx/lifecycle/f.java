package androidx.lifecycle;

import android.os.Bundle;
import defpackage.hb5;
import defpackage.tb4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f {
    public static final f a = new f();

    public static final void a(hb5 hb5Var, tb4 tb4Var, g gVar) {
        hb5Var.getClass();
        tb4Var.getClass();
        gVar.getClass();
        s sVar = (s) hb5Var.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (sVar == null || sVar.i()) {
            return;
        }
        sVar.a(tb4Var, gVar);
        a.c(tb4Var, gVar);
    }

    public static final s b(tb4 tb4Var, g gVar, String str, Bundle bundle) {
        tb4Var.getClass();
        gVar.getClass();
        str.getClass();
        s sVar = new s(str, q.c.a(tb4Var.a(str), bundle));
        sVar.a(tb4Var, gVar);
        a.c(tb4Var, gVar);
        return sVar;
    }

    public final void c(tb4 tb4Var, g gVar) {
        g$b g_bB = gVar.b();
        if (g_bB == g$b.INITIALIZED || g_bB.isAtLeast(g$b.STARTED)) {
            tb4Var.d(f$a.class);
        } else {
            gVar.a(new f$b(gVar, tb4Var));
        }
    }
}

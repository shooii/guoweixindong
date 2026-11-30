package androidx.lifecycle;

import android.os.Bundle;
import defpackage.kl0;
import defpackage.kl0$a;
import defpackage.kl0$c;
import defpackage.ob4;
import defpackage.ob5;
import defpackage.pb4;
import defpackage.tb4$b;
import defpackage.yb4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class t {
    public static final kl0$c a;
    public static final kl0$c b;
    public static final kl0$c c;

    static {
        kl0$a kl0_a = kl0.b;
        a = new t$b();
        b = new t$c();
        c = new t$d();
    }

    public static final q a(kl0 kl0Var) {
        kl0Var.getClass();
        yb4 yb4Var = (yb4) kl0Var.a(a);
        if (yb4Var == null) {
            xm5.a("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        ob5 ob5Var = (ob5) kl0Var.a(b);
        if (ob5Var == null) {
            xm5.a("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) kl0Var.a(c);
        String str = (String) kl0Var.a(w.c);
        if (str != null) {
            return b(yb4Var, ob5Var, str, bundle);
        }
        xm5.a("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        return null;
    }

    public static final q b(yb4 yb4Var, ob5 ob5Var, String str, Bundle bundle) {
        ob4 ob4VarD = d(yb4Var);
        pb4 pb4VarE = e(ob5Var);
        q qVar = (q) pb4VarE.a().get(str);
        if (qVar != null) {
            return qVar;
        }
        q qVarA = q.c.a(ob4VarD.c(str), bundle);
        pb4VarE.a().put(str, qVarA);
        return qVarA;
    }

    public static final void c(yb4 yb4Var) {
        yb4Var.getClass();
        g$b g_bB = yb4Var.getLifecycle().b();
        if (g_bB != g$b.INITIALIZED && g_bB != g$b.CREATED) {
            xm5.a("Failed requirement.");
        } else if (yb4Var.j().b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            ob4 ob4Var = new ob4(yb4Var.j(), (ob5) yb4Var);
            yb4Var.j().c("androidx.lifecycle.internal.SavedStateHandlesProvider", ob4Var);
            yb4Var.getLifecycle().a(new r(ob4Var));
        }
    }

    public static final ob4 d(yb4 yb4Var) {
        yb4Var.getClass();
        tb4$b tb4_bB = yb4Var.j().b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        ob4 ob4Var = tb4_bB instanceof ob4 ? (ob4) tb4_bB : null;
        if (ob4Var != null) {
            return ob4Var;
        }
        uk5.a("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        return null;
    }

    public static final pb4 e(ob5 ob5Var) {
        ob5Var.getClass();
        return (pb4) w$b.b(w.b, ob5Var, new t$a(), null, 4, null).c("androidx.lifecycle.internal.SavedStateHandlesVM", r44.b(pb4.class));
    }
}

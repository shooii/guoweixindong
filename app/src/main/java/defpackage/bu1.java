package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bu1 {
    public static final bu1 a = new bu1();
    public static bu1$c b = bu1$c.d;

    public static void a(String str, uc5 uc5Var) {
        uc5Var.getClass();
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, uc5Var);
        throw uc5Var;
    }

    public static final void e(ws1 ws1Var, String str) {
        ws1Var.getClass();
        str.getClass();
        vt1 vt1Var = new vt1(ws1Var, str);
        bu1 bu1Var = a;
        bu1Var.d(vt1Var);
        bu1$c bu1_cB = bu1Var.b(ws1Var);
        if (bu1_cB.a().contains(bu1$a.DETECT_FRAGMENT_REUSE) && bu1Var.k(bu1_cB, ws1Var.getClass(), vt1Var.getClass())) {
            bu1Var.c(bu1_cB, vt1Var);
        }
    }

    public static final void f(ws1 ws1Var, ViewGroup viewGroup) {
        ws1Var.getClass();
        cu1 cu1Var = new cu1(ws1Var, viewGroup);
        bu1 bu1Var = a;
        bu1Var.d(cu1Var);
        bu1$c bu1_cB = bu1Var.b(ws1Var);
        if (bu1_cB.a().contains(bu1$a.DETECT_FRAGMENT_TAG_USAGE) && bu1Var.k(bu1_cB, ws1Var.getClass(), cu1Var.getClass())) {
            bu1Var.c(bu1_cB, cu1Var);
        }
    }

    public static final void g(ws1 ws1Var) {
        ws1Var.getClass();
        ix1 ix1Var = new ix1(ws1Var);
        bu1 bu1Var = a;
        bu1Var.d(ix1Var);
        bu1$c bu1_cB = bu1Var.b(ws1Var);
        if (bu1_cB.a().contains(bu1$a.DETECT_TARGET_FRAGMENT_USAGE) && bu1Var.k(bu1_cB, ws1Var.getClass(), ix1Var.getClass())) {
            bu1Var.c(bu1_cB, ix1Var);
        }
    }

    public static final void h(ws1 ws1Var, ViewGroup viewGroup) {
        ws1Var.getClass();
        viewGroup.getClass();
        uh5 uh5Var = new uh5(ws1Var, viewGroup);
        bu1 bu1Var = a;
        bu1Var.d(uh5Var);
        bu1$c bu1_cB = bu1Var.b(ws1Var);
        if (bu1_cB.a().contains(bu1$a.DETECT_WRONG_FRAGMENT_CONTAINER) && bu1Var.k(bu1_cB, ws1Var.getClass(), uh5Var.getClass())) {
            bu1Var.c(bu1_cB, uh5Var);
        }
    }

    public static final void i(ws1 ws1Var, ws1 ws1Var2, int i) {
        ws1Var.getClass();
        ws1Var2.getClass();
        vh5 vh5Var = new vh5(ws1Var, ws1Var2, i);
        bu1 bu1Var = a;
        bu1Var.d(vh5Var);
        bu1$c bu1_cB = bu1Var.b(ws1Var);
        if (bu1_cB.a().contains(bu1$a.DETECT_WRONG_NESTED_HIERARCHY) && bu1Var.k(bu1_cB, ws1Var.getClass(), vh5Var.getClass())) {
            bu1Var.c(bu1_cB, vh5Var);
        }
    }

    public final bu1$c b(ws1 ws1Var) {
        while (ws1Var != null) {
            if (ws1Var.e0()) {
                qt1 qt1VarK = ws1Var.K();
                qt1VarK.getClass();
                if (qt1VarK.z0() != null) {
                    bu1$c bu1_cZ0 = qt1VarK.z0();
                    bu1_cZ0.getClass();
                    return bu1_cZ0;
                }
            }
            ws1Var = ws1Var.J();
        }
        return b;
    }

    public final void c(bu1$c bu1_c, uc5 uc5Var) {
        ws1 fragment = uc5Var.getFragment();
        String name = fragment.getClass().getName();
        bu1_c.a().contains(bu1$a.PENALTY_LOG);
        bu1_c.b();
        if (bu1_c.a().contains(bu1$a.PENALTY_DEATH)) {
            j(fragment, new au1(name, uc5Var));
        }
    }

    public final void d(uc5 uc5Var) {
        if (qt1.G0(3)) {
            uc5Var.getFragment().getClass();
        }
    }

    public final void j(ws1 ws1Var, Runnable runnable) {
        if (!ws1Var.e0()) {
            runnable.run();
            return;
        }
        Handler handlerL = ws1Var.K().t0().l();
        handlerL.getClass();
        if (nc2.a(handlerL.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerL.post(runnable);
        }
    }

    public final boolean k(bu1$c bu1_c, Class cls, Class cls2) {
        Set set = (Set) bu1_c.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (nc2.a(cls2.getSuperclass(), uc5.class) || !pf0.O(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}

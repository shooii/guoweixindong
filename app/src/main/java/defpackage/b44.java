package defpackage;

import android.os.Bundle;
import androidx.lifecycle.g$a;
import androidx.lifecycle.i;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b44 implements i {
    public static final b44$a b = new b44$a(null);
    public final yb4 a;

    public b44(yb4 yb4Var) {
        yb4Var.getClass();
        this.a = yb4Var;
    }

    public final void a(String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, b44.class.getClassLoader()).asSubclass(tb4$a.class);
            clsAsSubclass.getClass();
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    objNewInstance.getClass();
                    ((tb4$a) objNewInstance).a(this.a);
                } catch (Exception e) {
                    z34.a("Failed to instantiate ", str, e);
                }
            } catch (NoSuchMethodException e2) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
            }
        } catch (ClassNotFoundException e3) {
            a44.a("Class ", str, " wasn't found", e3);
        }
    }

    @Override // androidx.lifecycle.i
    public void e(uk2 uk2Var, g$a g_a) {
        uk2Var.getClass();
        g_a.getClass();
        if (g_a != g$a.ON_CREATE) {
            nj5.a("Next event must be ON_CREATE");
            return;
        }
        uk2Var.getLifecycle().c(this);
        Bundle bundleA = this.a.j().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        List listE = qb4.e(qb4.a(bundleA), "classes_to_restore");
        if (listE == null) {
            uk5.a("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            return;
        }
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            a((String) it.next());
        }
    }
}

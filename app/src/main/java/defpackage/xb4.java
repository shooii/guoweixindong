package defpackage;

import android.os.Bundle;
import androidx.lifecycle.g$a;
import androidx.lifecycle.g$b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xb4 {
    public static final xb4$a i = new xb4$a(null);
    public final yb4 a;
    public final ev1 b;
    public final yu4 c;
    public final Map d;
    public boolean e;
    public Bundle f;
    public boolean g;
    public boolean h;

    public xb4(yb4 yb4Var, ev1 ev1Var) {
        yb4Var.getClass();
        ev1Var.getClass();
        this.a = yb4Var;
        this.b = ev1Var;
        this.c = new yu4();
        this.d = new LinkedHashMap();
        this.h = true;
    }

    public static void a(xb4 xb4Var, uk2 uk2Var, g$a g_a) {
        uk2Var.getClass();
        g_a.getClass();
        if (g_a == g$a.ON_START) {
            xb4Var.h = true;
        } else if (g_a == g$a.ON_STOP) {
            xb4Var.h = false;
        }
    }

    public static final /* synthetic */ Map b(xb4 xb4Var) {
        return xb4Var.d;
    }

    public final Bundle c(String str) {
        str.getClass();
        if (!this.g) {
            uk5.a("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = this.f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleA = qb4.a(bundle);
        Bundle bundleC = qb4.b(bundleA, str) ? qb4.c(bundleA, str) : null;
        ac4.e(ac4.a(bundle), str);
        if (qb4.f(qb4.a(bundle))) {
            this.f = null;
        }
        return bundleC;
    }

    public final tb4$b d(String str) {
        tb4$b tb4_b;
        str.getClass();
        synchronized (this.c) {
            Iterator it = b(this).entrySet().iterator();
            do {
                tb4_b = null;
                if (!it.hasNext()) {
                    break;
                }
                Map$Entry map$Entry = (Map$Entry) it.next();
                String str2 = (String) map$Entry.getKey();
                tb4$b tb4_b2 = (tb4$b) map$Entry.getValue();
                if (nc2.a(str2, str)) {
                    tb4_b = tb4_b2;
                }
            } while (tb4_b == null);
        }
        return tb4_b;
    }

    public final boolean e() {
        return this.h;
    }

    public final void f() {
        if (this.a.getLifecycle().b() != g$b.INITIALIZED) {
            uk5.a("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.e) {
                uk5.a("SavedStateRegistry was already attached.");
                return;
            }
            this.b.invoke();
            this.a.getLifecycle().a(new wb4(this));
            this.e = true;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: ki2 */
    public final void g(Bundle bundle) throws ki2 {
        if (!this.e) {
            f();
        }
        if (this.a.getLifecycle().b().isAtLeast(g$b.STARTED)) {
            bl3.a("performRestore cannot be called when owner is ", this.a.getLifecycle().b());
            return;
        }
        if (this.g) {
            uk5.a("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundleC = null;
        if (bundle != null) {
            Bundle bundleA = qb4.a(bundle);
            if (qb4.b(bundleA, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundleC = qb4.c(bundleA, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        this.f = bundleC;
        this.g = true;
    }

    public final void h(Bundle bundle) {
        ep3[] ep3VarArr;
        bundle.getClass();
        Map mapG = lr2.g();
        if (mapG.isEmpty()) {
            ep3VarArr = new ep3[0];
        } else {
            ArrayList arrayList = new ArrayList(mapG.size());
            for (Map$Entry map$Entry : mapG.entrySet()) {
                arrayList.add(q45.a((String) map$Entry.getKey(), map$Entry.getValue()));
            }
            ep3VarArr = (ep3[]) arrayList.toArray(new ep3[0]);
        }
        Bundle bundleA = iu.a((ep3[]) Arrays.copyOf(ep3VarArr, ep3VarArr.length));
        Bundle bundleA2 = ac4.a(bundleA);
        Bundle bundle2 = this.f;
        if (bundle2 != null) {
            ac4.b(bundleA2, bundle2);
        }
        synchronized (this.c) {
            try {
                for (Map$Entry map$Entry2 : b(this).entrySet()) {
                    ac4.c(bundleA2, (String) map$Entry2.getKey(), ((tb4$b) map$Entry2.getValue()).a());
                }
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (qb4.f(qb4.a(bundleA))) {
            return;
        }
        ac4.c(ac4.a(bundle), "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleA);
    }

    public final void i(String str, tb4$b tb4_b) {
        str.getClass();
        tb4_b.getClass();
        synchronized (this.c) {
            if (b(this).containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            b(this).put(str, tb4_b);
            y55 y55Var = y55.a;
        }
    }
}

package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class u65 {
    public final Context a;
    public final gm b;
    public final v91 c;
    public final nh5 d;
    public final Executor e;
    public final ku4 f;
    public final hc0 g;

    public u65(Context context, gm gmVar, v91 v91Var, nh5 nh5Var, Executor executor, ku4 ku4Var, hc0 hc0Var) {
        this.a = context;
        this.b = gmVar;
        this.c = v91Var;
        this.d = nh5Var;
        this.e = executor;
        this.f = ku4Var;
        this.g = hc0Var;
    }

    public static /* synthetic */ Iterable b(u65 u65Var, q35 q35Var) {
        return u65Var.c.s(q35Var);
    }

    public static /* synthetic */ Object c(u65 u65Var, im imVar, Iterable iterable, q35 q35Var, int i) {
        if (imVar.c() == im$a.TRANSIENT_ERROR) {
            u65Var.c.A(iterable);
            u65Var.d.a(q35Var, i + 1);
            return null;
        }
        u65Var.c.q(iterable);
        if (imVar.c() == im$a.OK) {
            u65Var.c.Q(q35Var, u65Var.g.a() + imVar.b());
        }
        if (!u65Var.c.z(q35Var)) {
            return null;
        }
        u65Var.d.b(q35Var, 1, true);
        return null;
    }

    public static /* synthetic */ Object d(u65 u65Var, q35 q35Var, int i) {
        u65Var.d.a(q35Var, i + 1);
        return null;
    }

    public static /* synthetic */ void e(u65 u65Var, q35 q35Var, int i, Runnable runnable) {
        try {
            ku4 ku4Var = u65Var.f;
            v91 v91Var = u65Var.c;
            v91Var.getClass();
            ku4Var.a(s65.a(v91Var));
            if (u65Var.a()) {
                u65Var.f(q35Var, i);
            } else {
                u65Var.f.a(t65.a(u65Var, q35Var, i));
            }
        } catch (ju4 unused) {
            u65Var.d.a(q35Var, i + 1);
        } finally {
            runnable.run();
        }
    }

    public boolean a() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public void f(q35 q35Var, int i) {
        im imVarB;
        p35 p35Var = this.b.get(q35Var.b());
        Iterable iterable = (Iterable) this.f.a(q65.a(this, q35Var));
        if (iterable.iterator().hasNext()) {
            if (p35Var == null) {
                bo2.a("Uploader", "Unknown backend for %s, deleting event batch for it...", q35Var);
                imVarB = im.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((bs3) it.next()).b());
                }
                imVarB = p35Var.b(hm.a().b(arrayList).c(q35Var.c()).a());
            }
            this.f.a(r65.a(this, imVarB, iterable, q35Var, i));
        }
    }

    public void g(q35 q35Var, int i, Runnable runnable) {
        this.e.execute(p65.a(this, q35Var, i, runnable));
    }
}

package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.e;
import androidx.lifecycle.g;
import androidx.lifecycle.g$a;
import androidx.lifecycle.g$b;
import androidx.lifecycle.j;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import androidx.lifecycle.w$a;
import androidx.lifecycle.w$c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ju1 implements e, yb4, ob5 {
    public final ws1 a;
    public final nb5 b;
    public final Runnable c;
    public w$c d;
    public j e = null;
    public vb4 f = null;

    public ju1(ws1 ws1Var, nb5 nb5Var, Runnable runnable) {
        this.a = ws1Var;
        this.b = nb5Var;
        this.c = runnable;
    }

    public void a(g$a g_a) {
        this.e.h(g_a);
    }

    public void b() {
        if (this.e == null) {
            this.e = new j(this);
            vb4 vb4VarA = vb4.a(this);
            this.f = vb4VarA;
            vb4VarA.c();
            this.c.run();
        }
    }

    public boolean c() {
        return this.e != null;
    }

    public void d(Bundle bundle) {
        this.f.d(bundle);
    }

    public void e(Bundle bundle) {
        this.f.e(bundle);
    }

    public void f(g$b g_b) {
        this.e.m(g_b);
    }

    @Override // defpackage.uk2
    public g getLifecycle() {
        b();
        return this.e;
    }

    @Override // defpackage.ob5
    public nb5 i() {
        b();
        return this.b;
    }

    @Override // defpackage.yb4
    public tb4 j() {
        b();
        return this.f.b();
    }

    @Override // androidx.lifecycle.e
    public w$c q() {
        Application application;
        w$c w_cQ = this.a.q();
        if (!w_cQ.equals(this.a.W)) {
            this.d = w_cQ;
            return w_cQ;
        }
        w$c w_c = this.d;
        if (w_c != null) {
            return w_c;
        }
        for (Context applicationContext = this.a.w1().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                ws1 ws1Var = this.a;
                u uVar = new u(application, ws1Var, ws1Var.t());
                this.d = uVar;
                return uVar;
            }
        }
        application = null;
        ws1 ws1Var2 = this.a;
        u uVar2 = new u(application, ws1Var2, ws1Var2.t());
        this.d = uVar2;
        return uVar2;
    }

    @Override // androidx.lifecycle.e
    public kl0 r() {
        Application application;
        Context applicationContext = this.a.w1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        e33 e33Var = new e33();
        if (application != null) {
            e33Var.c(w$a.h, application);
        }
        e33Var.c(t.a, this.a);
        e33Var.c(t.b, this);
        if (this.a.t() != null) {
            e33Var.c(t.c, this.a.t());
        }
        return e33Var;
    }
}

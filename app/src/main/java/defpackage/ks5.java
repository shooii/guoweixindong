package defpackage;

import android.util.Log;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ks5 implements xn$c, at5 {
    public final pa$f a;
    public final za b;
    public c52 c = null;
    public Set d = null;
    public boolean e = false;
    public final /* synthetic */ ny1 f;

    public ks5(ny1 ny1Var, pa$f pa_f, za zaVar) {
        this.f = ny1Var;
        this.a = pa_f;
        this.b = zaVar;
    }

    public static /* bridge */ /* synthetic */ pa$f e(ks5 ks5Var) {
        return ks5Var.a;
    }

    public static /* bridge */ /* synthetic */ za f(ks5 ks5Var) {
        return ks5Var.b;
    }

    public static /* bridge */ /* synthetic */ void g(ks5 ks5Var, boolean z) {
        ks5Var.e = true;
    }

    public static /* bridge */ /* synthetic */ void h(ks5 ks5Var) {
        ks5Var.i();
    }

    @Override // defpackage.xn$c
    public final void a(hi0 hi0Var) {
        ny1.n(this.f).post(new js5(this, hi0Var));
    }

    @Override // defpackage.at5
    public final void b(c52 c52Var, Set set) {
        if (c52Var == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            c(new hi0(4));
        } else {
            this.c = c52Var;
            this.d = set;
            i();
        }
    }

    @Override // defpackage.at5
    public final void c(hi0 hi0Var) {
        gs5 gs5Var = (gs5) ny1.w(this.f).get(this.b);
        if (gs5Var != null) {
            gs5Var.H(hi0Var);
        }
    }

    @Override // defpackage.at5
    public final void d(int i) {
        gs5 gs5Var = (gs5) ny1.w(this.f).get(this.b);
        if (gs5Var != null) {
            if (gs5.L(gs5Var)) {
                gs5Var.H(new hi0(17));
            } else {
                gs5Var.onConnectionSuspended(i);
            }
        }
    }

    public final void i() {
        c52 c52Var;
        if (!this.e || (c52Var = this.c) == null) {
            return;
        }
        this.a.h(c52Var, this.d);
    }
}

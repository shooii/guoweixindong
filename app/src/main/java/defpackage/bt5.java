package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bt5 extends ss5 implements my1$a, my1$b {
    public static final pa$a h = it5.c;
    public final Context a;
    public final Handler b;
    public final pa$a c;
    public final Set d;
    public final cc0 e;
    public mt5 f;
    public at5 g;

    public bt5(Context context, Handler handler, cc0 cc0Var) {
        pa$a pa_a = h;
        this.a = context;
        this.b = handler;
        this.e = (cc0) ew3.l(cc0Var, "ClientSettings must not be null");
        this.d = cc0Var.e();
        this.c = pa_a;
    }

    public static /* bridge */ /* synthetic */ void A(bt5 bt5Var, gu5 gu5Var) {
        hi0 hi0VarA = gu5Var.a();
        if (hi0VarA.e()) {
            ev5 ev5Var = (ev5) ew3.k(gu5Var.b());
            hi0 hi0VarA2 = ev5Var.a();
            if (!hi0VarA2.e()) {
                String strValueOf = String.valueOf(hi0VarA2);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                bt5Var.g.c(hi0VarA2);
                bt5Var.f.disconnect();
                return;
            }
            bt5Var.g.b(ev5Var.b(), bt5Var.d);
        } else {
            bt5Var.g.c(hi0VarA);
        }
        bt5Var.f.disconnect();
    }

    public static /* bridge */ /* synthetic */ at5 z(bt5 bt5Var) {
        return bt5Var.g;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [mt5, pa$f] */
    public final void B(at5 at5Var) {
        mt5 mt5Var = this.f;
        if (mt5Var != null) {
            mt5Var.disconnect();
        }
        this.e.i(Integer.valueOf(System.identityHashCode(this)));
        pa$a pa_a = this.c;
        Context context = this.a;
        Handler handler = this.b;
        cc0 cc0Var = this.e;
        this.f = pa_a.b(context, handler.getLooper(), cc0Var, cc0Var.f(), this, this);
        this.g = at5Var;
        Set set = this.d;
        if (set == null || set.isEmpty()) {
            this.b.post(new ys5(this));
        } else {
            this.f.g();
        }
    }

    public final void C() {
        mt5 mt5Var = this.f;
        if (mt5Var != null) {
            mt5Var.disconnect();
        }
    }

    @Override // defpackage.fi0
    public final void a(Bundle bundle) {
        this.f.c(this);
    }

    @Override // defpackage.tl3
    public final void b(hi0 hi0Var) {
        this.g.c(hi0Var);
    }

    @Override // defpackage.nt5
    public final void c(gu5 gu5Var) {
        this.b.post(new zs5(this, gu5Var));
    }

    @Override // defpackage.fi0
    public final void onConnectionSuspended(int i) {
        this.g.d(i);
    }
}

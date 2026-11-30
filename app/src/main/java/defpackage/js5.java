package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class js5 implements Runnable {
    public final /* synthetic */ hi0 a;
    public final /* synthetic */ ks5 b;

    public js5(ks5 ks5Var, hi0 hi0Var) {
        this.b = ks5Var;
        this.a = hi0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ks5 ks5Var = this.b;
        gs5 gs5Var = (gs5) ny1.w(ks5Var.f).get(ks5.f(ks5Var));
        if (gs5Var == null) {
            return;
        }
        if (!this.a.e()) {
            gs5Var.G(this.a, null);
            return;
        }
        ks5.g(this.b, true);
        boolean zF = ks5.e(this.b).f();
        ks5 ks5Var2 = this.b;
        if (zF) {
            ks5.h(ks5Var2);
            return;
        }
        try {
            ks5.e(ks5Var2).h(null, ks5.e(ks5Var2).i());
        } catch (SecurityException e) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
            ks5.e(this.b).a("Failed to get service from broker.");
            gs5Var.G(new hi0(10), null);
        }
    }
}

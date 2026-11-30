package defpackage;

import android.app.Activity;
import com.google.android.gms.common.api.internal.LifecycleCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sr5 extends wu5 {
    public final ud f;
    public final ny1 g;

    public sr5(qk2 qk2Var, ny1 ny1Var, ky1 ky1Var) {
        super(qk2Var, ky1Var);
        this.f = new ud();
        this.g = ny1Var;
        this.a.a("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, ny1 ny1Var, za zaVar) {
        qk2 qk2VarD = LifecycleCallback.d(activity);
        sr5 sr5Var = (sr5) qk2VarD.b("ConnectionlessLifecycleHelper", sr5.class);
        if (sr5Var == null) {
            sr5Var = new sr5(qk2VarD, ny1Var, ky1.m());
        }
        ew3.l(zaVar, "ApiKey cannot be null");
        sr5Var.f.add(zaVar);
        ny1Var.a(sr5Var);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        super.h();
        v();
    }

    @Override // defpackage.wu5, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        v();
    }

    @Override // defpackage.wu5, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        this.g.b(this);
    }

    @Override // defpackage.wu5
    public final void m(hi0 hi0Var, int i) {
        this.g.B(hi0Var, i);
    }

    @Override // defpackage.wu5
    public final void n() {
        this.g.C();
    }

    public final ud t() {
        return this.f;
    }

    public final void v() {
        if (this.f.isEmpty()) {
            return;
        }
        this.g.a(this);
    }
}

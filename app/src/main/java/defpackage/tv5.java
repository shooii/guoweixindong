package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class tv5 extends j46 {
    public final int d;
    public final Bundle e;
    public final /* synthetic */ xn f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv5(xn xnVar, int i, Bundle bundle) {
        super(xnVar, Boolean.TRUE);
        this.f = xnVar;
        this.d = i;
        this.e = bundle;
    }

    @Override // defpackage.j46
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        if (this.d != 0) {
            xn.W(this.f, 1, null);
            Bundle bundle = this.e;
            f(new hi0(this.d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (g()) {
                return;
            }
            xn.W(this.f, 1, null);
            f(new hi0(8, null));
        }
    }

    public abstract void f(hi0 hi0Var);

    public abstract boolean g();

    @Override // defpackage.j46
    public final void b() {
    }
}

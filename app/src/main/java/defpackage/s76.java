package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s76 extends vw5 {
    public xn a;
    public final int b;

    public s76(xn xnVar, int i) {
        this.a = xnVar;
        this.b = i;
    }

    @Override // defpackage.e52
    public final void g(int i, IBinder iBinder, Bundle bundle) {
        ew3.l(this.a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.a.J(i, iBinder, bundle, this.b);
        this.a = null;
    }

    @Override // defpackage.e52
    public final void m(int i, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // defpackage.e52
    public final void n(int i, IBinder iBinder, ut6 ut6Var) {
        xn xnVar = this.a;
        ew3.l(xnVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        ew3.k(ut6Var);
        xn.X(xnVar, ut6Var);
        g(i, iBinder, ut6Var.a);
    }
}

package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ed6 extends tv5 {
    public final IBinder g;
    public final /* synthetic */ xn h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed6(xn xnVar, int i, IBinder iBinder, Bundle bundle) {
        super(xnVar, i, bundle);
        this.h = xnVar;
        this.g = iBinder;
    }

    @Override // defpackage.tv5
    public final void f(hi0 hi0Var) {
        if (xn.Q(this.h) != null) {
            xn.Q(this.h).b(hi0Var);
        }
        this.h.H(hi0Var);
    }

    @Override // defpackage.tv5
    public final boolean g() {
        try {
            IBinder iBinder = this.g;
            ew3.k(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            boolean zEquals = this.h.A().equals(interfaceDescriptor);
            xn xnVar = this.h;
            if (!zEquals) {
                Log.w("GmsClient", "service descriptor mismatch: " + xnVar.A() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceO = xnVar.o(this.g);
            if (iInterfaceO == null || !(xn.b0(this.h, 2, 4, iInterfaceO) || xn.b0(this.h, 3, 4, iInterfaceO))) {
                return false;
            }
            xn.U(this.h, null);
            xn xnVar2 = this.h;
            Bundle bundleT = xnVar2.t();
            if (xn.P(xnVar2) == null) {
                return true;
            }
            xn.P(this.h).a(bundleT);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}

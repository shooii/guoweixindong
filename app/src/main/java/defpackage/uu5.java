package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class uu5 extends gy1 {
    public final yw4 I;

    public uu5(Context context, Looper looper, cc0 cc0Var, yw4 yw4Var, fi0 fi0Var, tl3 tl3Var) {
        super(context, looper, 270, cc0Var, fi0Var, tl3Var);
        this.I = yw4Var;
    }

    @Override // defpackage.xn
    public final String A() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // defpackage.xn
    public final String B() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // defpackage.xn
    public final boolean E() {
        return true;
    }

    @Override // defpackage.xn, defpackage.pa$f
    public final int k() {
        return 203400000;
    }

    @Override // defpackage.xn
    public final /* synthetic */ IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof cu5 ? (cu5) iInterfaceQueryLocalInterface : new cu5(iBinder);
    }

    @Override // defpackage.xn
    public final uh1[] r() {
        return qt5.b;
    }

    @Override // defpackage.xn
    public final Bundle w() {
        return this.I.b();
    }
}

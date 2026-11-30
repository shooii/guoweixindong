package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class eb6 implements ServiceConnection {
    public final int a;
    public final /* synthetic */ xn b;

    public eb6(xn xnVar, int i) {
        this.b = xnVar;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        xn xnVar = this.b;
        if (iBinder == null) {
            xn.Y(xnVar, 16);
            return;
        }
        synchronized (xn.R(xnVar)) {
            try {
                xn xnVar2 = this.b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                xn.V(xnVar2, (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof f52)) ? new cx5(iBinder) : (f52) iInterfaceQueryLocalInterface);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b.Z(0, null, this.a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (xn.R(this.b)) {
            xn.V(this.b, null);
        }
        xn xnVar = this.b;
        int i = this.a;
        Handler handler = xnVar.l;
        handler.sendMessage(handler.obtainMessage(6, i, 1));
    }
}

package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Messenger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class zm5$b implements ServiceConnection {
    public final /* synthetic */ zm5 a;

    public zm5$b(zm5 zm5Var) {
        this.a = zm5Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.a.q = new Messenger(iBinder);
            zm5.G(this.a, true);
            this.a.A = true;
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "onServiceConnected");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zm5 zm5Var = this.a;
        zm5Var.q = null;
        zm5.G(zm5Var, false);
    }
}

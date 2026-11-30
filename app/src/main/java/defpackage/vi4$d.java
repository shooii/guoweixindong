package defpackage;

import android.net.ConnectivityManager;
import android.net.ConnectivityManager$NetworkCallback;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vi4$d implements vi4$c {
    public boolean a;
    public final li0$a b;
    public final by1$b c;
    public final ConnectivityManager$NetworkCallback d = new vi4$d$a(this);

    public vi4$d(by1$b by1_b, li0$a li0_a) {
        this.c = by1_b;
        this.b = li0_a;
    }

    @Override // defpackage.vi4$c
    public boolean a() {
        this.a = ((ConnectivityManager) this.c.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) this.c.get()).registerDefaultNetworkCallback(this.d);
            return true;
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e);
            }
            return false;
        }
    }

    @Override // defpackage.vi4$c
    public void b() {
        ((ConnectivityManager) this.c.get()).unregisterNetworkCallback(this.d);
    }
}

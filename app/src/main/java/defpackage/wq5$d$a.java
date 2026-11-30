package defpackage;

import android.net.ConnectivityManager$NetworkCallback;
import android.net.Network;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class wq5$d$a extends ConnectivityManager$NetworkCallback {
    public final /* synthetic */ wq5$d a;

    public wq5$d$a(wq5$d wq5_d) {
        this.a = wq5_d;
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public final void onAvailable(Network network) {
        super.onAvailable(network);
        wq5.Y();
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public final void onLost(Network network) {
        super.onLost(network);
        wq5.Y();
    }
}

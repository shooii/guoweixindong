package defpackage;

import android.net.ConnectivityManager$NetworkCallback;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class i43$a extends ConnectivityManager$NetworkCallback {
    public final /* synthetic */ i43$b a;
    public final /* synthetic */ i43 b;

    public i43$a(i43 i43Var, i43$b i43_b) {
        this.b = i43Var;
        this.a = i43_b;
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public void onAvailable(Network network) {
        NetworkCapabilities networkCapabilities = i43.a(this.b).getNetworkCapabilities(network);
        if (networkCapabilities == null) {
            return;
        }
        this.a.b(networkCapabilities.hasTransport(1), networkCapabilities.hasTransport(0));
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public void onLost(Network network) {
        this.a.a();
    }
}

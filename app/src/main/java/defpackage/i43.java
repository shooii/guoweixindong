package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.ConnectivityManager$NetworkCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class i43 {
    public final ConnectivityManager a;
    public ConnectivityManager$NetworkCallback b;

    public i43(Context context, i43$b i43_b) {
        this.a = (ConnectivityManager) context.getSystemService("connectivity");
        this.b = new i43$a(this, i43_b);
    }

    public static /* bridge */ /* synthetic */ ConnectivityManager a(i43 i43Var) {
        return i43Var.a;
    }

    public void b() {
        this.a.registerDefaultNetworkCallback(this.b);
    }

    public void c() {
        ConnectivityManager$NetworkCallback connectivityManager$NetworkCallback = this.b;
        if (connectivityManager$NetworkCallback != null) {
            this.a.unregisterNetworkCallback(connectivityManager$NetworkCallback);
        }
    }
}

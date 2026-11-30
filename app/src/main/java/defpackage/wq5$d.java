package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.ConnectivityManager$NetworkCallback;
import android.net.NetworkRequest;
import android.net.NetworkRequest$Builder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class wq5$d {
    public static Context a;
    public static ConnectivityManager b;
    public static NetworkRequest c;
    public static ConnectivityManager$NetworkCallback d;

    public final void a(Context context) {
        if (wq5.s(context, fr5.t("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && context != null && b == null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            b = connectivityManager;
            if (connectivityManager != null) {
                c = new NetworkRequest$Builder().addCapability(12).addTransportType(1).addTransportType(0).build();
                wq5$d$a wq5_d_a = new wq5$d$a(this);
                d = wq5_d_a;
                b.registerNetworkCallback(c, wq5_d_a);
                a = context;
            }
        }
    }
}

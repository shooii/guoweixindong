package com.amap.api.col.s;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.ConnectivityManager$NetworkCallback;
import android.net.NetworkRequest;
import android.net.NetworkRequest$Builder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bv$b {
    private static Context a;
    private static BroadcastReceiver b;
    private static ConnectivityManager c;
    private static NetworkRequest d;
    private static ConnectivityManager$NetworkCallback e;

    public final void a(Context context) {
        if (bv.b(context, cd.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && context != null && c == null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            c = connectivityManager;
            if (connectivityManager != null) {
                d = new NetworkRequest$Builder().addCapability(0).addCapability(1).build();
                bv$b$2 bv_b_2 = new bv$b$2(this);
                e = bv_b_2;
                c.registerNetworkCallback(d, bv_b_2);
                a = context;
            }
        }
    }
}

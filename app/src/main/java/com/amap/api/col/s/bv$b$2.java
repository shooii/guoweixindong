package com.amap.api.col.s;

import android.net.ConnectivityManager$NetworkCallback;
import android.net.Network;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bv$b$2 extends ConnectivityManager$NetworkCallback {
    final /* synthetic */ bv$b a;

    public bv$b$2(bv$b bv_b) {
        this.a = bv_b;
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public final void onAvailable(Network network) {
        super.onAvailable(network);
        bv.g();
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public final void onLost(Network network) {
        super.onLost(network);
        bv.g();
    }
}

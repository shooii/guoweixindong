package com.umeng.commonsdk.framework;

import android.content.Context;
import android.net.ConnectivityManager$NetworkCallback;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$1 extends ConnectivityManager$NetworkCallback {
    final /* synthetic */ Context a;

    public a$1(Context context) {
        this.a = context;
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public void onAvailable(Network network) {
        Context context = this.a;
        UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.E, b.a(context).a(), null);
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        super.onCapabilitiesChanged(network, networkCapabilities);
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public void onLost(Network network) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onLost");
        Context context = this.a;
        UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.E, b.a(context).a(), null, 2000L);
    }
}

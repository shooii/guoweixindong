package com.amap.api.mapcore2d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gi$a extends BroadcastReceiver {
    final /* synthetic */ gi a;

    private gi$a(gi giVar) {
        this.a = giVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        try {
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                if (gi.a(this.a) != null) {
                    gi.a(this.a).c();
                }
            } else {
                if (!action.equals("android.net.wifi.WIFI_STATE_CHANGED") || gi.a(this.a) == null) {
                    return;
                }
                gi.a(this.a).d();
            }
        } catch (Throwable th) {
            gu.a(th, "MapNetLocation", "onReceive");
        }
    }

    public /* synthetic */ gi$a(gi giVar, byte b) {
        this(giVar);
    }
}

package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class so5$b extends BroadcastReceiver {
    public final /* synthetic */ so5 a;

    public so5$b(so5 so5Var) {
        this.a = so5Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        kp5 kp5Var;
        kp5 kp5Var2;
        if (context == null || intent == null) {
            return;
        }
        try {
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                kp5 kp5Var3 = this.a.c;
                if (kp5Var3 != null) {
                    kp5Var3.v();
                }
                try {
                    if (intent.getExtras() == null || !intent.getExtras().getBoolean("resultsUpdated", true) || (kp5Var2 = this.a.c) == null) {
                        return;
                    }
                    kp5Var2.u();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            if (action.equals("android.net.wifi.WIFI_STATE_CHANGED")) {
                kp5 kp5Var4 = this.a.c;
                if (kp5Var4 != null) {
                    kp5Var4.w();
                    return;
                }
                return;
            }
            if (!action.equals("android.net.wifi.STATE_CHANGE") || (kp5Var = this.a.c) == null) {
                return;
            }
            kp5Var.t();
        } catch (Throwable th) {
            xp5.h(th, "Aps", "onReceive");
        }
    }
}

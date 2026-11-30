package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallTranslateActivity$a extends BroadcastReceiver {
    public final /* synthetic */ CallTranslateActivity a;

    public CallTranslateActivity$a(CallTranslateActivity callTranslateActivity) {
        this.a = callTranslateActivity;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("CALL_ANSWERED_ACTION".equals(intent.getAction())) {
            intent.getStringExtra("phone_number");
            intent.getLongExtra("timestamp", 0L);
        }
    }
}

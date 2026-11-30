package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import defpackage.ox3;
import defpackage.q35;
import defpackage.q35$a;
import defpackage.w35;
import defpackage.w8;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        w35.f(context);
        q35$a q35_aD = q35.a().b(queryParameter).d(ox3.b(iIntValue));
        if (queryParameter2 != null) {
            q35_aD.c(Base64.decode(queryParameter2, 0));
        }
        w35.c().e().g(q35_aD.a(), i, w8.a());
    }

    public static /* synthetic */ void a() {
    }
}

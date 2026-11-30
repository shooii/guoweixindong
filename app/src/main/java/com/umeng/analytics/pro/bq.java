package com.umeng.analytics.pro;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class bq implements bf {
    @Override // com.umeng.analytics.pro.bf
    public String a(Context context) {
        bq$a bq_a = new bq$a(null);
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        if (context.bindService(intent, bq_a, 1)) {
            try {
                return e$b.a(bq_a.a()).a();
            } catch (Exception unused) {
            } finally {
                context.unbindService(bq_a);
            }
        }
        return null;
    }
}

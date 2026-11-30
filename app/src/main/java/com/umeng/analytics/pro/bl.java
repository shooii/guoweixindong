package com.umeng.analytics.pro;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
class bl implements bf {
    private static final String a = "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";
    private static final int b = 1;
    private static final int c = 2;

    @Override // com.umeng.analytics.pro.bf
    public String a(Context context) {
        bl$a bl_a = new bl$a(null);
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        if (context.bindService(intent, bl_a, 1)) {
            try {
                return new bl$b(bl_a.a()).a();
            } catch (Exception unused) {
            } finally {
                context.unbindService(bl_a);
            }
        }
        return null;
    }
}

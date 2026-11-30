package com.umeng.analytics.pro;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class bm implements bf {
    private static final String a = "Lenovo";
    private static final String b = "com.zui.deviceidservice";
    private static final String c = "com.zui.deviceidservice.DeviceidService";
    private volatile String d = "";
    private CountDownLatch e;
    private Context f;

    public static /* synthetic */ CountDownLatch b(bm bmVar) {
        return bmVar.e;
    }

    @Override // com.umeng.analytics.pro.bf
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        this.f = context.getApplicationContext();
        this.e = new CountDownLatch(1);
        bm$1 bm_1 = new bm$1(this);
        try {
            Intent intent = new Intent();
            intent.setClassName(b, c);
            this.f.bindService(intent, bm_1, 1);
            if (!this.e.await(500L, TimeUnit.MILLISECONDS)) {
                Log.e(a, "getOAID time-out");
            }
            String str = this.d;
            this.f.unbindService(bm_1);
            return str;
        } catch (Throwable th) {
            try {
                Log.e(a, "getOAID interrupted. e=" + th.getMessage());
                return null;
            } finally {
                this.f.unbindService(bm_1);
            }
        }
    }

    public static /* synthetic */ String a(bm bmVar, String str) {
        bmVar.d = str;
        return str;
    }

    public static /* synthetic */ String a(bm bmVar) {
        return bmVar.d;
    }
}

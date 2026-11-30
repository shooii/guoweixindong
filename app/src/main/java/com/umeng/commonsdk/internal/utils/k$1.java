package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class k$1 extends Thread {
    final /* synthetic */ String[] a;
    final /* synthetic */ Context b;

    public k$1(String[] strArr, Context context) {
        this.a = strArr;
        this.b = context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        try {
            this.a[0] = k.c();
            this.a[1] = k.a();
            this.a[2] = k.b();
            ULog.i("diskType = " + this.a[0] + "; ThremalZone = " + this.a[1] + "; GoldFishRc = " + this.a[2]);
            k.a(this.b, this.a);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.b, th);
        }
    }
}

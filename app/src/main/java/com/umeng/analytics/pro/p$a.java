package com.umeng.analytics.pro;

import com.umeng.commonsdk.debug.UMRTLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class p$a implements Runnable {
    final /* synthetic */ p a;

    public p$a(p pVar) {
        this.a = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!p.a(this.a) || !p.b(this.a)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> still foreground.");
            return;
        }
        p.a(this.a, false);
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> went background.");
        for (int i = 0; i < p.c(this.a).size(); i++) {
            ((q) p.c(this.a).get(i)).n();
        }
    }
}

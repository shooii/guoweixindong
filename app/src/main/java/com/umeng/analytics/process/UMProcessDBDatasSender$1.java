package com.umeng.analytics.process;

import com.umeng.commonsdk.debug.UMRTLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMProcessDBDatasSender$1 implements Runnable {
    final /* synthetic */ UMProcessDBDatasSender a;

    public UMProcessDBDatasSender$1(UMProcessDBDatasSender uMProcessDBDatasSender) {
        this.a = uMProcessDBDatasSender;
    }

    @Override // java.lang.Runnable
    public void run() {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> call processDBToMain start.");
        UMProcessDBHelper.getInstance(UMProcessDBDatasSender.access$000(this.a)).processDBToMain();
    }
}

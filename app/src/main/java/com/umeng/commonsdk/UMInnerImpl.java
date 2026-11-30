package com.umeng.commonsdk;

import android.content.Context;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMInnerImpl {
    public static final /* synthetic */ int a = 0;
    private static boolean isInternal = false;

    public static synchronized void initAndSendInternal(Context context) {
        if (context != null) {
            try {
                if (!isInternal) {
                    new Thread(new UMInnerImpl$2(context)).start();
                    isInternal = true;
                    sendInternal(context);
                }
            } catch (Throwable th) {
                ULog.e(UMModuleRegister.INNER, "e is " + th.getMessage());
                UMCrashManager.reportCrash(context, th);
            }
        }
    }

    private static synchronized void sendInternal(Context context) {
        if (context != null) {
            try {
                new Thread(new UMInnerImpl$1(context)).start();
                isInternal = true;
            } catch (Throwable th) {
                ULog.e(UMModuleRegister.INNER, "e is " + th.getMessage());
                UMCrashManager.reportCrash(context, th);
            }
        }
    }
}

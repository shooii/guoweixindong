package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.c;
import com.umeng.commonsdk.internal.utils.k;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMInnerImpl$2 implements Runnable {
    final /* synthetic */ Context a;

    public UMInnerImpl$2(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String currentProcessName = UMFrUtils.getCurrentProcessName(this.a);
            String packageName = this.a.getPackageName();
            if (TextUtils.isEmpty(currentProcessName) || TextUtils.isEmpty(packageName) || !currentProcessName.equals(packageName)) {
                return;
            }
            try {
                if (FieldManager.allow(d.aq) && !c.a(this.a).a()) {
                    c.a(this.a).b();
                }
            } catch (Throwable th) {
                ULog.e(UMModuleRegister.INNER, "e is " + th);
            }
            try {
                k.b(this.a);
            } catch (Throwable th2) {
                ULog.e(UMModuleRegister.INNER, "e is " + th2);
            }
        } catch (Throwable th3) {
            UMCrashManager.reportCrash(this.a, th3);
        }
    }
}

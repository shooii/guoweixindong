package com.umeng.analytics.pro;

import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.os.Bundle;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cn$3 implements AccountManagerCallback<Bundle> {
    final /* synthetic */ String a;
    final /* synthetic */ int b;
    final /* synthetic */ cn c;

    public cn$3(cn cnVar, String str, int i) {
        this.c = cnVar;
        this.a = str;
        this.b = i;
    }

    @Override // android.accounts.AccountManagerCallback
    public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
        int i = 1;
        try {
            accountManagerFuture.getResult();
            i = 0;
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [ncc]: umc_cfg p s!");
        } catch (Throwable unused) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [ncc]: umc_cfg p f!");
        }
        cm.a(UMGlobalContext.getAppContext(), 305, cn.a(), new cn$b(this.c, this.a, this.b, i));
    }
}

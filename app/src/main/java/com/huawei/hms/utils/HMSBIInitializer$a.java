package com.huawei.hms.utils;

import android.text.TextUtils;
import com.huawei.hms.framework.network.grs.IQueryUrlCallBack;
import com.huawei.hms.hatool.HmsHiAnalyticsUtils;
import com.huawei.hms.stats.a;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HMSBIInitializer$a implements IQueryUrlCallBack {
    final /* synthetic */ HMSBIInitializer a;

    public HMSBIInitializer$a(HMSBIInitializer hMSBIInitializer) {
        this.a = hMSBIInitializer;
    }

    @Override // com.huawei.hms.framework.network.grs.IQueryUrlCallBack
    public void onCallBackFail(int i) {
        HMSLog.e("HMSBIInitializer", "get grs failed, the errorcode is " + i);
        HMSBIInitializer.c(this.a).set(false);
        a.c().a();
    }

    @Override // com.huawei.hms.framework.network.grs.IQueryUrlCallBack
    public void onCallBackSuccess(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                boolean zA = HMSBIInitializer.a(this.a);
                HMSBIInitializer hMSBIInitializer = this.a;
                if (zA) {
                    HMSBIInitializer.b(hMSBIInitializer, str);
                } else {
                    HmsHiAnalyticsUtils.init(HMSBIInitializer.b(hMSBIInitializer), false, false, false, str, "com.huawei.hwid");
                }
                HMSLog.i("HMSBIInitializer", "BI URL acquired successfully");
            } catch (Throwable th) {
                HMSLog.e("HMSBIInitializer", "HA Init error, message : " + th.getMessage());
            }
        }
        HMSBIInitializer.c(this.a).set(false);
        a.c().b();
    }
}

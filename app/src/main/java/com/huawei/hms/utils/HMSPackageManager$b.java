package com.huawei.hms.utils;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import com.huawei.hms.support.log.HMSLog;
import com.umeng.analytics.pro.bc;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HMSPackageManager$b implements Runnable {
    final /* synthetic */ HMSPackageManager a;

    public HMSPackageManager$b(HMSPackageManager hMSPackageManager) {
        this.a = hMSPackageManager;
    }

    @Override // java.lang.Runnable
    public void run() {
        HMSLog.i("HMSPackageManager", "enter asyncOnceCheckMDMState");
        try {
            List<ResolveInfo> listQueryIntentServices = HMSPackageManager.a(this.a).getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), bc.d);
            if (listQueryIntentServices == null || listQueryIntentServices.size() == 0) {
                HMSLog.w("HMSPackageManager", "resolveInfoList is empty.");
                return;
            }
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                if ("com.huawei.hwid".equals(it.next().serviceInfo.applicationInfo.packageName)) {
                    HMSPackageManager.b(this.a);
                }
            }
            HMSLog.i("HMSPackageManager", "quit asyncOnceCheckMDMState");
        } catch (Exception e) {
            HMSLog.e("HMSPackageManager", "asyncOnceCheckMDMState query hms action failed. " + e.getMessage());
        }
    }
}

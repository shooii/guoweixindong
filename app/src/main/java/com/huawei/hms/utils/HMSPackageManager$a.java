package com.huawei.hms.utils;

import android.content.pm.ResolveInfo;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HMSPackageManager$a implements Comparator<ResolveInfo> {
    final /* synthetic */ HMSPackageManager a;

    public HMSPackageManager$a(HMSPackageManager hMSPackageManager) {
        this.a = hMSPackageManager;
    }

    public int a(ResolveInfo resolveInfo, ResolveInfo resolveInfo2) {
        String str = resolveInfo.serviceInfo.applicationInfo.packageName;
        String str2 = resolveInfo2.serviceInfo.applicationInfo.packageName;
        if (HMSPackageManager.a().containsKey(str) && HMSPackageManager.a().containsKey(str2)) {
            return str.compareTo(str2);
        }
        if (HMSPackageManager.a().containsKey(str)) {
            return -1;
        }
        return HMSPackageManager.a().containsKey(str2) ? 1 : 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(ResolveInfo resolveInfo, ResolveInfo resolveInfo2) {
        return a(resolveInfo, resolveInfo2);
    }
}

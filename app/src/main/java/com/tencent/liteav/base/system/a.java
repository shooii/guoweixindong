package com.tencent.liteav.base.system;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.tencent.liteav.base.ContextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class a {
    private static final com.tencent.liteav.base.util.q<PackageInfo> a = new com.tencent.liteav.base.util.q<>(b.a());

    public static String a() {
        PackageInfo packageInfoA = a.a();
        return packageInfoA == null ? "" : packageInfoA.packageName;
    }

    public static String b() {
        PackageInfo packageInfoA;
        Context applicationContext = ContextUtils.getApplicationContext();
        return (applicationContext == null || (packageInfoA = a.a()) == null) ? "" : applicationContext.getPackageManager().getApplicationLabel(packageInfoA.applicationInfo).toString();
    }

    public static String c() {
        PackageInfo packageInfoA = a.a();
        return packageInfoA == null ? "" : packageInfoA.versionName;
    }

    public static /* synthetic */ PackageInfo d() throws Exception {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        return applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0);
    }
}

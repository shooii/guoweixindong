package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.content.pm.PackageManager$NameNotFoundException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class f {
    private static final String a = "f";

    public static String a(String str) {
        Context contextUtil = ContextUtil.getInstance();
        if (contextUtil == null) {
            return "";
        }
        try {
            return contextUtil.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager$NameNotFoundException e) {
            e.b(a, "getVersion NameNotFoundException : " + e.getMessage());
            return "";
        } catch (Exception e2) {
            e.b(a, "getVersion: " + e2.getMessage());
            return "";
        } catch (Throwable unused) {
            e.b(a, "throwable");
            return "";
        }
    }

    public static int b(String str) {
        Context contextUtil = ContextUtil.getInstance();
        if (contextUtil == null) {
            return 0;
        }
        try {
            return contextUtil.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (PackageManager$NameNotFoundException unused) {
            e.b(a, "getVersion NameNotFoundException");
            return 0;
        } catch (Exception e) {
            e.b(a, "getVersion: " + e.getMessage());
            return 0;
        }
    }
}

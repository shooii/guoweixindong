package cn.jiguang.commons.L;

import android.app.AppOpsManager;
import android.content.pm.PackageInfo;
import android.os.Build$VERSION;
import android.text.TextUtils;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class u {
    public static boolean a(String str) {
        try {
            if (h.a().getApplicationInfo().targetSdkVersion < 23) {
                String strPermissionToOp = AppOpsManager.permissionToOp(str);
                if (strPermissionToOp == null || ((AppOpsManager) h.a().getSystemService("appops")).noteProxyOpNoThrow(strPermissionToOp, h.a().getPackageName()) == 0) {
                    return true;
                }
            } else if (h.a().checkSelfPermission(str) == 0) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("PermissionUtils", "checkPermission error: " + th.getMessage());
            return false;
        }
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            PackageInfo packageInfoA = t.a();
            if (packageInfoA != null) {
                for (String str2 : packageInfoA.requestedPermissions) {
                    if (str.equals(str2)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("PermissionUtils", "hasPermissionDefined error: " + th.getMessage());
        }
        return false;
    }

    public static boolean d() {
        return c("android.permission.ACCESS_WIFI_STATE");
    }

    public static boolean e() {
        try {
            if (Build$VERSION.SDK_INT >= 31) {
                return i();
            }
            return g() && k();
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("PermissionUtils", "check bluetooth permissions failed: " + e.getMessage());
            return false;
        }
    }

    public static boolean f() {
        return a("android.permission.BLUETOOTH_ADMIN");
    }

    public static boolean g() {
        return h() && f();
    }

    public static boolean h() {
        return a("android.permission.BLUETOOTH");
    }

    public static boolean i() {
        return Build$VERSION.SDK_INT >= 31 ? a("android.permission.BLUETOOTH_SCAN") : k();
    }

    public static boolean j() {
        return false;
    }

    public static boolean k() {
        return c() || a();
    }

    public static boolean l() {
        try {
            return Build$VERSION.SDK_INT < 30 || h.a().getApplicationInfo().targetSdkVersion < 30 || c("android.permission.QUERY_ALL_PACKAGES");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean m() {
        return a("android.permission.READ_EXTERNAL_STORAGE");
    }

    public static boolean n() {
        return a("android.permission.READ_PHONE_STATE");
    }

    public static boolean o() {
        return a("android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static boolean c() {
        return a("android.permission.ACCESS_FINE_LOCATION");
    }

    public static boolean a() {
        return a("android.permission.ACCESS_COARSE_LOCATION");
    }
}

package cn.jiguang.av;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p {
    public static boolean a(Context context, String str) {
        try {
            if (context.getApplicationInfo().targetSdkVersion >= 23) {
                return context.checkSelfPermission(str) == 0;
            }
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            return strPermissionToOp == null || ((AppOpsManager) context.getSystemService("appops")).noteProxyOpNoThrow(strPermissionToOp, context.getPackageName()) == 0;
        } catch (Throwable th) {
            cn.jiguang.w.f.i("PermissionUtils", "checkPermission error:" + th.getMessage());
            return false;
        }
    }

    public static boolean b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            xm5.a("empty params");
            return false;
        }
        try {
            PackageInfo packageInfoA = o.a(context, 4096);
            if (packageInfoA != null) {
                for (String str2 : packageInfoA.requestedPermissions) {
                    if (str.equals(str2)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.j("PermissionUtils", "hasPermissionDefined error:" + th.getMessage());
        }
        return false;
    }

    public static List<String> a(Context context, List<String> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!a(context, str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}

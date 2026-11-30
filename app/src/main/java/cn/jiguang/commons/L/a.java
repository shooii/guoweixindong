package cn.jiguang.commons.L;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.iflytek.sparkchain.utils.DataUtil;
import java.net.URISyntaxException;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a {
    private static Intent a(PackageManager packageManager, String str) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.INFO");
        intent.setPackage(str);
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        if (resolveInfoResolveActivity == null) {
            intent.removeCategory("android.intent.category.INFO");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setPackage(str);
            resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        }
        if (resolveInfoResolveActivity == null) {
            return null;
        }
        Intent intent2 = new Intent(intent);
        intent2.setFlags(268435456);
        ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
        intent2.setClassName(activityInfo.packageName, activityInfo.name);
        return intent2;
    }

    public static boolean c(String str) {
        PackageManager packageManager = h.a().getPackageManager();
        try {
            if (packageManager.checkPermission("android.permission.INTERNET", str) == 0) {
                return true;
            }
        } catch (Throwable unused) {
        }
        try {
            return a(packageManager, str) != null;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public static boolean d(String str) {
        try {
            PackageManager packageManager = h.a().getPackageManager();
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit.length <= 1) {
                return false;
            }
            Intent intentA = a(strArrSplit[1]);
            intentA.setPackage(strArrSplit[0]);
            if (packageManager.resolveActivity(intentA, 0) != null) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean e(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = h.a().getPackageManager();
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
                if (launchIntentForPackage != null && packageManager.resolveActivity(launchIntentForPackage, DataUtil.SIZE_64K) != null) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private static Intent a(String str) {
        return a(str, 4);
    }

    public static Intent a(String str, int i) throws URISyntaxException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Intent uri = Intent.parseUri(str, i);
        Intent intent = new Intent(uri);
        uri.addCategory("android.intent.category.BROWSABLE");
        uri.setComponent(null);
        uri.setSelector(null);
        return intent;
    }
}

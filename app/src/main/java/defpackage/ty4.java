package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager$NameNotFoundException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class ty4 {
    public static boolean a(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (PackageManager$NameNotFoundException unused) {
            return false;
        }
    }

    public static void b(Context context, String str) {
        if (!a(context, str)) {
            r05.c(context, "应用未安装");
            return;
        }
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage == null) {
                r05.c(context, "应用未安装");
            } else {
                launchIntentForPackage.addFlags(268435456);
                context.startActivity(launchIntentForPackage);
            }
        } catch (Exception unused) {
            r05.c(context, "打开App失败");
        }
    }
}

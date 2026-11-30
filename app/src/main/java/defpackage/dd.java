package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager$NameNotFoundException;
import android.util.Log;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class dd {
    public static final ConcurrentMap a = new ConcurrentHashMap();

    public static PackageInfo a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager$NameNotFoundException e) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e);
            return null;
        }
    }

    public static String b(PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    public static fi2 c(Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap concurrentMap = a;
        fi2 fi2Var = (fi2) concurrentMap.get(packageName);
        if (fi2Var != null) {
            return fi2Var;
        }
        fi2 fi2VarD = d(context);
        fi2 fi2Var2 = (fi2) concurrentMap.putIfAbsent(packageName, fi2VarD);
        return fi2Var2 == null ? fi2VarD : fi2Var2;
    }

    public static fi2 d(Context context) {
        return new j63(b(a(context)));
    }
}

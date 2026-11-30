package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class qy1 {
    public static qy1 b;
    public final Context a;

    public qy1(Context context) {
        this.a = context.getApplicationContext();
    }

    public static qy1 a(Context context) {
        qy1 qy1Var;
        ew3.k(context);
        synchronized (qy1.class) {
            try {
                qy1Var = b;
                if (qy1Var == null) {
                    h17.a(context);
                    qy1Var = new qy1(context);
                    b = qy1Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qy1Var;
    }

    public static final xq6 b(PackageInfo packageInfo, xq6... xq6VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            du6 du6Var = new du6(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < xq6VarArr.length; i++) {
                if (xq6VarArr[i].equals(du6Var)) {
                    return xq6VarArr[i];
                }
            }
        }
        return null;
    }

    public static final boolean c(PackageInfo packageInfo, boolean z) {
        PackageInfo packageInfo2;
        if (!z) {
            packageInfo2 = packageInfo;
        } else if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            packageInfo2 = packageInfo;
        } else {
            packageInfo2 = null;
        }
        if (packageInfo != null && packageInfo2.signatures != null) {
            if ((z ? b(packageInfo2, zy6.a) : b(packageInfo2, zy6.a[0])) != null) {
                return true;
            }
        }
        return false;
    }
}

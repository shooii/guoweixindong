package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$NameNotFoundException;
import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.analytics.pro.bc;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class tq5 {
    public static String a = "";
    public static String b = "";
    public static String c = "";
    public static String d = "";
    public static String e = null;
    public static boolean f = false;

    public static String a(Context context) {
        try {
            return l(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return d;
        }
    }

    public static void b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        d = str;
        if (context != null) {
            jm5.f().d(new tq5$a(context, str));
        }
    }

    public static void c(String str) {
        b = str;
    }

    public static boolean d() {
        try {
            if (f) {
                return true;
            }
            if (f(e)) {
                f = true;
                return true;
            }
            if (!TextUtils.isEmpty(e)) {
                f = false;
                e = null;
                return false;
            }
            if (f(b)) {
                f = true;
                return true;
            }
            if (!TextUtils.isEmpty(b)) {
                f = false;
                b = null;
                return false;
            }
            return true;
        } catch (Throwable unused) {
        }
    }

    public static String e(Context context) {
        try {
            if (!"".equals(a)) {
                return a;
            }
            PackageManager packageManager = context.getPackageManager();
            a = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0));
            return a;
        } catch (Throwable th) {
            xj5.c(th, "AI", "gAN");
        }
    }

    public static boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.toCharArray();
        for (char c2 : str.toCharArray()) {
            if (('A' > c2 || c2 > 'z') && (('0' > c2 || c2 > ':') && c2 != '.')) {
                try {
                    ak5.m(fr5.h(), str, "errorPackage");
                } catch (Throwable unused) {
                }
                return false;
            }
        }
        return true;
    }

    public static String g(Context context) {
        try {
            String str = b;
            if (str != null && !"".equals(str)) {
                return b;
            }
            String packageName = context.getPackageName();
            b = packageName;
            if (!f(packageName)) {
                b = context.getPackageName();
            }
            return b;
        } catch (Throwable th) {
            xj5.c(th, "AI", "gpck");
        }
    }

    public static String h(Context context) {
        try {
            if (!"".equals(c)) {
                return c;
            }
            c = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            String str = c;
            return str == null ? "" : str;
        } catch (Throwable th) {
            xj5.c(th, "AI", "gAV");
        }
    }

    public static String i(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            byte[] bArrDigest = MessageDigest.getInstance(fr5.t("IU0hBMQ")).digest(packageInfo.signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                String upperCase = Integer.toHexString(b2 & 255).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                stringBuffer.append(":");
            }
            String strG = packageInfo.packageName;
            if (f(strG)) {
                strG = packageInfo.packageName;
            }
            if (!TextUtils.isEmpty(b)) {
                strG = g(context);
            }
            stringBuffer.append(strG);
            String string = stringBuffer.toString();
            e = string;
            return string;
        } catch (Throwable th) {
            xj5.c(th, "AI", "gsp");
            return e;
        }
    }

    public static String j(Context context) {
        try {
            uq5.e(context);
        } catch (Throwable unused) {
        }
        try {
            return l(context);
        } catch (Throwable th) {
            xj5.c(th, "AI", "gKy");
            return d;
        }
    }

    public static String k(Context context) {
        FileInputStream fileInputStream;
        Throwable th;
        File file = new File(yj5.i(context, "k.store"));
        if (!file.exists()) {
            return "";
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                String strF = fr5.f(bArr);
                String str = strF.length() == 32 ? strF : "";
                try {
                    fileInputStream.close();
                    return str;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return str;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    xj5.c(th, "AI", "gKe");
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            th5.printStackTrace();
                        }
                    }
                    return "";
                } catch (Throwable th6) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th7) {
                            th7.printStackTrace();
                        }
                    }
                    throw th6;
                }
            }
        } catch (Throwable th8) {
            fileInputStream = null;
            th = th8;
        }
    }

    public static String l(Context context) throws PackageManager$NameNotFoundException {
        Bundle bundle;
        String str = d;
        if (str == null || str.equals("")) {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), bc.d);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return d;
            }
            String string = bundle.getString("com.amap.api.v2.apikey");
            d = string;
            if (string == null) {
                d = k(context);
            }
        }
        return d;
    }
}

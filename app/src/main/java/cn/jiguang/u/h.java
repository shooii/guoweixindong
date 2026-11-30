package cn.jiguang.u;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h {
    private static String a = "";
    private static String b;

    public static String a(Context context) {
        Bundle bundle;
        if (TextUtils.isEmpty(a)) {
            a = f.c();
        }
        if (TextUtils.isEmpty(a)) {
            try {
                if (context != null) {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                        String strA = a(bundle, "JPUSH_APPKEY");
                        a = strA;
                        if (!TextUtils.isEmpty(strA)) {
                            a = a.toLowerCase(Locale.getDefault());
                        }
                    }
                } else {
                    cn.jiguang.t.b.b("MetaInfoFetcher", "[getAppKey] context is null");
                }
            } catch (Throwable unused) {
            }
        }
        return a;
    }

    public static String b(Context context) {
        StringBuilder sb;
        Bundle bundle;
        if (b == null && context != null) {
            try {
                String strD = f.d(context);
                b = strD;
                if (strD != null) {
                    sb = new StringBuilder("get option channel - ");
                    sb.append(b);
                } else {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                        String strA = a(bundle, "JPUSH_CHANNEL");
                        b = strA;
                        if (!TextUtils.isEmpty(strA)) {
                            b = j.b(b);
                        }
                    }
                    sb = new StringBuilder("manifest:channel - ");
                    sb.append(b);
                }
                cn.jiguang.t.b.c("MetaInfoFetcher", sb.toString());
            } catch (Throwable unused) {
            }
        }
        return b;
    }

    public static String a(Bundle bundle, String str) {
        Object obj;
        if (bundle == null || (obj = bundle.get(str)) == null) {
            return null;
        }
        return obj.toString();
    }
}

package cn.jiguang.v;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.av.o;
import cn.jiguang.av.p;
import cn.jiguang.av.v;
import cn.jiguang.internal.JConstants;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static String a = "";
    private static String b;
    private static Boolean c;
    private static Pair<String, Long> d;
    private static final ArrayList<String> e;
    private static final ArrayList<String> f;
    private static final ArrayList<String> g;
    private static final ArrayList<String> h;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        e = arrayList;
        ArrayList<String> arrayList2 = new ArrayList<>();
        f = arrayList2;
        ArrayList<String> arrayList3 = new ArrayList<>();
        g = arrayList3;
        ArrayList<String> arrayList4 = new ArrayList<>();
        h = arrayList4;
        arrayList2.add("android.permission.INTERNET");
        arrayList2.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList4.add("com.huawei.android.launcher.permission.CHANGE_BADGE");
        arrayList4.add("com.vivo.notification.permission.BADGE_ICON");
        arrayList4.add("com.hihonor.android.launcher.permission.CHANGE_BADGE");
        arrayList3.add("android.permission.CHANGE_WIFI_STATE");
        arrayList3.add("android.permission.VIBRATE");
        arrayList3.add("android.permission.WAKE_LOCK");
        arrayList3.add("android.permission.WRITE_EXTERNAL_STORAGE");
        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        arrayList.add("android.permission.ACCESS_LOCATION_EXTRA_COMMANDS");
        arrayList.add("android.permission.ACCESS_WIFI_STATE");
    }

    public static String a(Context context) {
        try {
            if (c == null && !TextUtils.isEmpty(JConstants.APP_KEY)) {
                return JConstants.APP_KEY;
            }
        } catch (Throwable unused) {
            c = Boolean.FALSE;
        }
        b(context);
        return a;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:10:0x0019, B:13:0x002b, B:15:0x002f, B:17:0x003b, B:19:0x0045, B:21:0x004b, B:23:0x0051, B:26:0x0062, B:25:0x005f, B:27:0x007f), top: B:31:0x0017 }] */
    public static String b(Context context) {
        String strA;
        Bundle bundle;
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        if (TextUtils.isEmpty(a)) {
            try {
                if (context != null) {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                        strA = "";
                    } else {
                        strA = a(bundle, "JPUSH_APPKEY");
                        if (!TextUtils.isEmpty(strA)) {
                            strA = strA.toLowerCase(Locale.getDefault());
                        }
                    }
                    if (TextUtils.isEmpty("") || TextUtils.isEmpty(strA)) {
                        a = strA;
                    } else {
                        String lowerCase = "".toLowerCase(Locale.getDefault());
                        if (lowerCase.contains(strA)) {
                            a = strA;
                        } else {
                            cn.jiguang.w.f.d("CheckManifestHelper", "[key-step]appkey " + strA + " not in limitAppkeys:" + lowerCase);
                            cn.jiguang.w.f.l("CheckManifestHelper", "[key-step]You use the customized sdk, but your appkey not in valid appkey list. If you want to enable it, please contact us.");
                        }
                    }
                } else {
                    cn.jiguang.w.f.c("CheckManifestHelper", "[getAppKey] context is null");
                }
            } catch (Throwable unused) {
            }
        }
        return a;
    }

    public static String c(Context context) {
        StringBuilder sb;
        Bundle bundle;
        if (b == null && context != null) {
            try {
                String strC = cn.jiguang.d.a.c(context);
                b = strC;
                if (strC != null) {
                    sb = new StringBuilder("get option channel - ");
                    sb.append(b);
                } else {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                        String strA = a(bundle, "JPUSH_CHANNEL");
                        b = strA;
                        if (!TextUtils.isEmpty(strA)) {
                            b = v.b(b);
                        }
                    }
                    sb = new StringBuilder("manifest:channel - ");
                    sb.append(b);
                }
                cn.jiguang.w.f.d("CheckManifestHelper", sb.toString());
            } catch (Throwable unused) {
            }
        }
        return b;
    }

    public static Pair<String, Long> d(Context context) {
        if (d == null) {
            try {
                PackageInfo packageInfoA = o.a(context, 0);
                if (packageInfoA != null) {
                    String str = packageInfoA.versionName;
                    byte[] bytes = str.getBytes("UTF-8");
                    if (bytes.length > 30) {
                        str = new String(bytes, 0, 30);
                    }
                    d = new Pair<>(str, Long.valueOf(a(packageInfoA)));
                } else {
                    cn.jiguang.w.f.d("CheckManifestHelper", "NO versionCode or versionName defined in manifest.");
                }
            } catch (Throwable unused) {
                cn.jiguang.w.f.d("CheckManifestHelper", "NO versionCode or versionName defined in manifest.");
            }
        }
        return d;
    }

    public static int e(Context context) {
        String strA = a(context);
        if (TextUtils.isEmpty(strA)) {
            cn.jiguang.w.f.n("CheckManifestHelper", "errorcode:10001,metadata: JCore appKey - not defined in manifest");
            cn.jiguang.av.a.a(context, " 未在manifest中配置AppKey", -1);
            return 10001;
        }
        if (strA.length() == 24) {
            return 0;
        }
        cn.jiguang.w.f.n("CheckManifestHelper", "errorcode:1008,Invalid appKey : " + strA + ", Please get your Appkey from JIGUANG web console!");
        cn.jiguang.av.a.a(context, " AppKey:" + strA + " 是无效的AppKey,请确认与JIGUANG web端的AppKey一致", -1);
        return AMapException.CODE_AMAP_INVALID_USER_SCODE;
    }

    public static int f(Context context) {
        c(context);
        if (c.a().e() || c.a().d()) {
            String str = context.getPackageName() + cn.jiguang.a.a.a;
            if (!p.b(context, str)) {
                cn.jiguang.w.f.m("CheckManifestHelper", "The permission should be defined - ".concat(str));
                return 1001;
            }
        }
        ArrayList<String> arrayList = f;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str2 = arrayList.get(i);
            i++;
            String str3 = str2;
            if (!p.a(context, str3)) {
                cn.jiguang.w.f.m("CheckManifestHelper", "The permissoin is required - " + str3);
                return 1002;
            }
        }
        ArrayList<String> arrayList2 = g;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            String str4 = arrayList2.get(i2);
            i2++;
            String str5 = str4;
            if (!p.b(context, str5)) {
                cn.jiguang.w.f.i("CheckManifestHelper", "We recommend you add the permission - " + str5);
            }
        }
        ArrayList<String> arrayList3 = h;
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            String str6 = arrayList3.get(i3);
            i3++;
            String str7 = str6;
            if (!p.b(context, str7)) {
                cn.jiguang.w.f.k("CheckManifestHelper", "We recommend you add the permission - " + str7 + ",Otherwise set badge number will failed");
            }
        }
        ArrayList<String> arrayList4 = e;
        int size4 = arrayList4.size();
        int i4 = 0;
        while (i4 < size4) {
            String str8 = arrayList4.get(i4);
            i4++;
            String str9 = str8;
            if (!p.b(context, str9)) {
                cn.jiguang.w.f.i("CheckManifestHelper", "We recommend you add the permission - " + str9 + ", otherwise you can not locate the devices.");
            }
        }
        return 0;
    }

    public static long a(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    public static String a(Bundle bundle, String str) {
        Object obj;
        if (bundle == null || (obj = bundle.get(str)) == null) {
            return null;
        }
        return obj.toString();
    }

    public static void a(Context context, String str) {
        b = str;
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.Z().a(str)});
        c(context);
        cn.jiguang.f.b.a(str);
    }

    private static long b(PackageInfo packageInfo) {
        return packageInfo.versionCode;
    }
}

package cn.jiguang.commons.L;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Base64;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class t {
    private static volatile Object a;
    private static final ConcurrentHashMap c = new ConcurrentHashMap();
    private static final ConcurrentHashMap d = new ConcurrentHashMap();
    private static final AtomicReference e = new AtomicReference(null);
    private static String f = "";

    private static String a(PackageInfo packageInfo, String str) {
        byte[] bArrF;
        if (packageInfo == null) {
            return "";
        }
        String str2 = packageInfo.packageName + "_" + str;
        ConcurrentHashMap concurrentHashMap = d;
        String str3 = (String) concurrentHashMap.get(str2);
        if (str3 != null) {
            return str3;
        }
        Signature[] signatureArrE = e(packageInfo);
        if (signatureArrE != null && signatureArrE.length != 0) {
            try {
                byte[] byteArray = signatureArrE[0].toByteArray();
                if (TextUtils.equals(str, cn.jiguang.commons.p000a.d.g)) {
                    bArrF = k.c(byteArray);
                } else if (TextUtils.equals(str, cn.jiguang.commons.p000a.d.h)) {
                    bArrF = k.e(byteArray);
                } else {
                    bArrF = TextUtils.equals(str, cn.jiguang.commons.p000a.d.i) ? k.f(byteArray) : null;
                }
                if (bArrF == null) {
                    return "";
                }
                String strA = k.a(bArrF, ':');
                concurrentHashMap.put(str2, strA);
                return strA;
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public static int c(String str, boolean z) {
        if (!z) {
            return 0;
        }
        try {
            PackageManager packageManager = h.a().getPackageManager();
            Intent intent = new Intent();
            intent.setClassName(str, cn.jiguang.commons.p000a.d.d);
            int i = packageManager.resolveService(intent, 0) != null ? 2 : 0;
            try {
                Intent intent2 = new Intent();
                intent2.setClassName(str, cn.jiguang.commons.p000a.d.e);
                if (packageManager.resolveService(intent2, 0) != null) {
                    i++;
                }
                Intent intent3 = new Intent();
                intent3.setClassName(str, cn.jiguang.commons.p000a.d.f);
                return packageManager.resolveService(intent3, 0) != null ? i + 4 : i;
            } catch (Throwable unused) {
                return i;
            }
        } catch (Throwable unused2) {
            return 0;
        }
    }

    public static String[] d(PackageInfo packageInfo) {
        if (packageInfo != null) {
            try {
                ServiceInfo[] serviceInfoArr = packageInfo.services;
                if (serviceInfoArr != null && serviceInfoArr.length != 0) {
                    String[] strArr = new String[serviceInfoArr.length];
                    if (serviceInfoArr.length > 0) {
                        for (int i = 0; i < serviceInfoArr.length; i++) {
                            strArr[i] = serviceInfoArr[i].name;
                        }
                    }
                    return strArr;
                }
            } catch (Exception unused) {
                return new String[0];
            }
        }
        return new String[0];
    }

    public static PackageInfo e(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (a == null) {
                synchronized (t.class) {
                    try {
                        if (a == null) {
                            a = Class.forName(new String(Base64.decode("YW5kcm9pZC5hcHAuQWN0aXZpdHlUaHJlYWQ=", 0))).getMethod(new String(Base64.decode("Z2V0UGFja2FnZU1hbmFnZXI=", 0)), null).invoke(null, null);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            IBinder iBinderAsBinder = ((IInterface) a).asBinder();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(iBinderAsBinder.getInterfaceDescriptor());
                parcelObtain.writeString(str);
                parcelObtain.writeLong(i);
                parcelObtain.writeInt(0);
                iBinderAsBinder.transact(3, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0 ? (PackageInfo) PackageInfo.CREATOR.createFromParcel(parcelObtain2) : null;
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.f("PackageUtils", "b method failed: " + str + ", error: " + e2.getMessage());
            return null;
        }
    }

    private static void f() {
        ConcurrentHashMap concurrentHashMap = c;
        if (concurrentHashMap.size() < 100) {
            return;
        }
        String str = h.a().getPackageName() + "_";
        Iterator it = concurrentHashMap.keySet().iterator();
        while (it.hasNext()) {
            if (!((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
        cn.jiguang.commons.w.a.a("PackageUtils", "Cache full, cleared non-current app entries");
    }

    public static String g(PackageInfo packageInfo, boolean z) {
        return !z ? "" : a(packageInfo, cn.jiguang.commons.p000a.d.h);
    }

    public static String h(PackageInfo packageInfo, boolean z) {
        return !z ? "" : a(packageInfo, cn.jiguang.commons.p000a.d.i);
    }

    private static PackageInfo d(String str, int i) {
        int iA = a(i);
        String strA = a(str, iA);
        ConcurrentHashMap concurrentHashMap = c;
        PackageInfo packageInfo = (PackageInfo) concurrentHashMap.get(strA);
        if (packageInfo != null) {
            return packageInfo;
        }
        PackageInfo packageInfoF = f(str, iA);
        if (packageInfoF == null) {
            return null;
        }
        f();
        concurrentHashMap.put(strA, packageInfoF);
        return packageInfoF;
    }

    public static String d() {
        if (!TextUtils.isEmpty(f)) {
            return f;
        }
        String packageName = h.a().getPackageName();
        f = packageName;
        return packageName;
    }

    public static boolean d(String str) {
        return TextUtils.equals(str, d());
    }

    public static long d(PackageInfo packageInfo, boolean z) {
        if (z && packageInfo != null) {
            return packageInfo.lastUpdateTime;
        }
        return 0L;
    }

    public static int c(PackageInfo packageInfo, boolean z) {
        ApplicationInfo applicationInfo;
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
            return -1;
        }
        return a(applicationInfo, z);
    }

    private static PackageInfo c(String str, int i) {
        String strA = a(str, i);
        ConcurrentHashMap concurrentHashMap = c;
        PackageInfo packageInfo = (PackageInfo) concurrentHashMap.get(strA);
        if (packageInfo != null) {
            return packageInfo;
        }
        PackageInfo packageInfoF = f(str, i);
        if (packageInfoF != null) {
            f();
            concurrentHashMap.put(strA, packageInfoF);
        }
        return packageInfoF;
    }

    public static String c() {
        try {
            return c(h.a().getApplicationInfo().loadLabel(h.a().getPackageManager()).toString());
        } catch (Exception unused) {
            return null;
        }
    }

    public static String c(ApplicationInfo applicationInfo, boolean z) {
        if (z && applicationInfo != null) {
            return applicationInfo.sourceDir;
        }
        return null;
    }

    private static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strA = a(str);
        try {
            byte[] bytes = str.getBytes();
            return bytes.length > 30 ? strA.substring(0, new String(bytes, 0, 30, "UTF-8").length()) : str;
        } catch (Throwable unused) {
            return str;
        }
    }

    private static PackageInfo f(String str, int i) {
        try {
            PackageInfo packageInfoE = e(str, i);
            return packageInfoE != null ? packageInfoE : h.a().getPackageManager().getPackageInfo(str, i);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean c(int i) {
        return i == 1 || i == 2 || i == 3;
    }

    public static String[] f(PackageInfo packageInfo, boolean z) {
        if (z && packageInfo != null) {
            return packageInfo.requestedPermissions;
        }
        return null;
    }

    public static boolean c(PackageInfo packageInfo) {
        if (packageInfo == null || packageInfo.applicationInfo == null) {
            return false;
        }
        return c(a(packageInfo.applicationInfo, cn.jiguang.commons.p005g.l.a().a(1033, false)));
    }

    private static int a(ApplicationInfo applicationInfo, boolean z) {
        if (applicationInfo == null) {
            return -1;
        }
        try {
            int i = applicationInfo.flags;
            if ((i & 1) != 0) {
                return (i & 128) != 0 ? 2 : 1;
            }
            String strC = c(applicationInfo, z);
            if (TextUtils.isEmpty(strC)) {
                return -1;
            }
            return (strC.startsWith("/system/") || strC.startsWith("/vendor/") || strC.startsWith("/product/") || !strC.contains(applicationInfo.packageName)) ? 3 : 0;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static int a(boolean z) {
        return a(false, z, 0, false);
    }

    public static int a(boolean z, boolean z2, int i, boolean z3) {
        if (z) {
            return z3 ? i : e() | 4239 | i;
        }
        cn.jiguang.commons.p005g.l lVarA = cn.jiguang.commons.p005g.l.a();
        boolean zA = lVarA.a(1038, z2);
        boolean zA2 = lVarA.a(1300, z2);
        int iE = zA ? 4 | e() : 4;
        if (zA2) {
            iE |= 4096;
        }
        if (i == 0) {
            return iE;
        }
        if (!zA) {
            i &= -134217793;
        }
        if (!zA2) {
            i &= -4097;
        }
        return iE | i;
    }

    public static long a(PackageInfo packageInfo, boolean z) {
        if (z && packageInfo != null) {
            return packageInfo.firstInstallTime;
        }
        return 0L;
    }

    public static PackageInfo a() {
        return a(h.a().getPackageName(), false);
    }

    public static PackageInfo a(String str, boolean z) {
        return a(str, z, 0, false);
    }

    public static PackageInfo a(String str, boolean z, int i) {
        return a(str, z, i, false);
    }

    public static PackageInfo a(String str, boolean z, int i, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            boolean zD = d(str);
            PackageInfo packageInfoD = zD ? d(str, i) : null;
            if (packageInfoD != null) {
                return packageInfoD;
            }
            if (!z2 || i == 0) {
                i = a(zD, z, i, true);
            }
            return c(str, i);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.a("PackageUtils", "get package info error: " + str, th);
            return null;
        }
    }

    public static String a(PackageInfo packageInfo) {
        ApplicationInfo applicationInfo;
        if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
            try {
                return c(applicationInfo.loadLabel(h.a().getPackageManager()).toString());
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private static int a(int i) {
        if (i != 0) {
            return i | e() | 4239;
        }
        AtomicReference atomicReference = e;
        Integer num = (Integer) atomicReference.get();
        if (num != null) {
            return num.intValue();
        }
        int iE = e() | 4239;
        return gx3.a(atomicReference, (Object) null, Integer.valueOf(iE)) ? iE : ((Integer) atomicReference.get()).intValue();
    }

    private static String a(String str) {
        return Pattern.compile("\n|\r|\r\n|\n\r|\t").matcher(str).replaceAll("");
    }

    private static String a(String str, int i) {
        return str + "_" + i;
    }

    private static int e() {
        return 134217792;
    }

    public static String e(PackageInfo packageInfo, boolean z) {
        return !z ? "" : a(packageInfo, cn.jiguang.commons.p000a.d.g);
    }

    private static Signature[] e(PackageInfo packageInfo) {
        SigningInfo signingInfo;
        if (packageInfo == null || (signingInfo = packageInfo.signingInfo) == null) {
            return null;
        }
        boolean zHasMultipleSigners = signingInfo.hasMultipleSigners();
        SigningInfo signingInfo2 = packageInfo.signingInfo;
        return zHasMultipleSigners ? signingInfo2.getApkContentsSigners() : signingInfo2.getSigningCertificateHistory();
    }
}

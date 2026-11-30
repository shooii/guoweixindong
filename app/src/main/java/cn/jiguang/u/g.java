package cn.jiguang.u;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.service.JCommonService;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g {
    private static String a;
    private static String b;
    private static String c;

    private static ComponentInfo a(Context context, String str, Class<?> cls) {
        int i;
        ComponentInfo[] componentInfoArr;
        if (context == null || TextUtils.isEmpty(str) || cls == null) {
            cn.jiguang.t.b.e("JDyAndroidUtils", "Action - hasComponent, invalide param, context:" + context + ",packageName:" + str + ",cls:" + cls);
            return null;
        }
        try {
            if (Service.class.isAssignableFrom(cls)) {
                i = 4;
            } else if (BroadcastReceiver.class.isAssignableFrom(cls)) {
                i = 2;
            } else if (Activity.class.isAssignableFrom(cls)) {
                i = 1;
            } else {
                i = ContentProvider.class.isAssignableFrom(cls) ? 8 : 0;
            }
            PackageInfo packageInfoA = f.a(context, str, Integer.valueOf(i));
            if (packageInfoA == null) {
                return null;
            }
            if (i == 1) {
                componentInfoArr = packageInfoA.activities;
            } else if (i == 2) {
                componentInfoArr = packageInfoA.receivers;
            } else if (i != 4) {
                componentInfoArr = i != 8 ? null : packageInfoA.providers;
            } else {
                componentInfoArr = packageInfoA.services;
            }
            if (componentInfoArr == null) {
                return null;
            }
            for (ComponentInfo componentInfo : componentInfoArr) {
                try {
                    if (cls.isAssignableFrom(Class.forName(componentInfo.name))) {
                        return componentInfo;
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            cn.jiguang.t.b.f("JDyAndroidUtils", "hasComponent error:" + th);
        }
        return null;
    }

    public static String b() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.t.b.g("ReflectUtils", "getCurrentProcessNameByActivityThread: " + th.getMessage());
            return null;
        }
    }

    public static String c(Context context) {
        StringBuilder sb;
        String str = c;
        if (str != null) {
            return str;
        }
        String strD = d(context);
        if (TextUtils.isEmpty(strD)) {
            c = context.getPackageName();
            sb = new StringBuilder("user serviceProcess is curProcessName:");
        } else {
            c = a(context, strD);
            sb = new StringBuilder("user serviceProcess is:");
        }
        sb.append(c);
        cn.jiguang.t.b.b("JDyAndroidUtils", sb.toString());
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009b  */
    private static String d(Context context) {
        Class<JCommonService> cls;
        Object th;
        ComponentInfo componentInfoA;
        try {
            String str = b;
            if (str != null) {
                return str;
            }
            cls = JCommonService.class;
            int i = JCommonService.a;
            try {
                Intent intent = new Intent();
                intent.setAction(JConstants.USER_SERVICE_ACTION);
                intent.setPackage(context.getPackageName());
                String strA = a(context, intent, "");
                if (!TextUtils.isEmpty(strA) && cls.isAssignableFrom(Class.forName(strA))) {
                    b = strA;
                    cn.jiguang.t.b.d("JDyAndroidUtils", "found userServiceClass :" + b + " by getCommonServiceNames");
                }
            } catch (Throwable th2) {
                th = th2;
                cn.jiguang.t.b.b("JDyAndroidUtils", "getUserServiceClass failed:" + th);
            }
            if (TextUtils.isEmpty(b) && (componentInfoA = a(context, context.getPackageName(), cls)) != null) {
                b = componentInfoA.name;
                cn.jiguang.t.b.d("JDyAndroidUtils", "found userServiceClass :" + b + " by getComponentInfo");
            }
            if (TextUtils.isEmpty(b)) {
                b = "";
            }
            return b;
        } catch (Throwable th3) {
            cls = null;
            th = th3;
        }
        cn.jiguang.t.b.b("JDyAndroidUtils", "getUserServiceClass failed:" + th);
        if (TextUtils.isEmpty(b)) {
            b = componentInfoA.name;
            cn.jiguang.t.b.d("JDyAndroidUtils", "found userServiceClass :" + b + " by getComponentInfo");
        }
        if (TextUtils.isEmpty(b)) {
            b = "";
        }
        return b;
    }

    public static boolean b(Context context) {
        if (context == null) {
            return false;
        }
        String strA = a(context);
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        return strA.equals(c(context));
    }

    public static String a() {
        StringBuilder sb = new StringBuilder();
        try {
            FileInputStream fileInputStream = new FileInputStream("/proc/self/cmdline");
            try {
                byte[] bArr = new byte[256];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i <= 0) {
                        fileInputStream.close();
                        return sb.toString();
                    }
                    for (int i2 = 0; i2 < i; i2++) {
                        byte b2 = bArr[i2];
                        if (b2 == 0) {
                            break;
                        }
                        sb.append((char) b2);
                    }
                    return "";
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return "";
        }
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        try {
            String processName = Application.getProcessName();
            a = processName;
            if (TextUtils.isEmpty(processName)) {
                String strB = b();
                a = strB;
                if (TextUtils.isEmpty(strB)) {
                    a = a();
                    return a;
                }
            }
            return a;
        } catch (Throwable th) {
            cn.jiguang.t.b.f("JDyAndroidUtils", "#unexcepted - getCurProcessName failed:" + th.getMessage());
        }
    }

    private static String a(Context context, Intent intent, String str) {
        try {
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
            PackageManager packageManager = context.getPackageManager();
            ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
            if (serviceInfo == null) {
                return "";
            }
            String str2 = serviceInfo.name;
            if (TextUtils.isEmpty(str2)) {
                return "";
            }
            return (TextUtils.isEmpty(str) || packageManager.checkPermission(str, resolveInfoResolveService.activityInfo.packageName) == 0) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String a(Context context, String str) {
        try {
            return context.getPackageManager().getServiceInfo(new ComponentName(context.getPackageName(), str), 128).processName;
        } catch (Throwable unused) {
            return "";
        }
    }
}

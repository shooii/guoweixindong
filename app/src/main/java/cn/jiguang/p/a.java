package cn.jiguang.p;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$NameNotFoundException;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import cn.jiguang.av.k;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static final ArrayList<String> a;
    private static final ArrayList<String> b;
    private static boolean c;
    private static Boolean d;
    private static final String e;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        a = arrayList;
        ArrayList<String> arrayList2 = new ArrayList<>();
        b = arrayList2;
        arrayList.add(k.b(new byte[]{122, 103, 123, Command.COMMAND_GESTURE_DISABLED, 67, 79, 113, 125, Command.COMMAND_LE_AUDIO_BIS_SELECT, 127, 85, 87, 106, 107, 122, 120, 85, 78, 109}));
        arrayList2.add(k.b(new byte[]{107, 121, 124, 30, 84, 124, 102, 117, 116, 94, 84, Command.COMMAND_LE_AUDIO_BIS_STATUS, 105, 120, 117, 66, 79, 112, 108, Command.COMMAND_LE_AUDIO_BIS_SELECT, 96, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 68, 118, 127, 120, 125, 95, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 125, 109, 100}));
        e = "Xiaomi".toLowerCase();
    }

    private static void a(Context context, boolean z, String str, Class cls) {
        String str2;
        String str3;
        if (context == null) {
            str3 = "context is null, give up setComponentEnabled";
        } else {
            try {
                PackageManager packageManager = context.getApplicationContext().getPackageManager();
                if (packageManager != null) {
                    String packageName = context.getPackageName();
                    int i = z ? 1 : 2;
                    Intent intent = new Intent();
                    intent.setPackage(packageName);
                    intent.setAction(str);
                    ResolveInfo resolveInfoResolveService = packageManager.resolveService(intent, 512);
                    if (resolveInfoResolveService != null) {
                        ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
                        if (serviceInfo == null) {
                            return;
                        }
                        String str4 = serviceInfo.name;
                        if (TextUtils.isEmpty(str4)) {
                            return;
                        }
                        try {
                            if (!cls.isAssignableFrom(Class.forName(str4))) {
                                cn.jiguang.w.f.j("JComponentHelper", "give up setting, as " + str4 + " is not extend from: " + cls.getName());
                                return;
                            }
                            ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                            cn.jiguang.w.f.c("JComponentHelper", componentName + " setComponentEnabledSetting newState: " + i);
                            if (packageManager.getComponentEnabledSetting(componentName) != i) {
                                packageManager.setComponentEnabledSetting(componentName, i, 1);
                                return;
                            }
                            cn.jiguang.w.f.c("JComponentHelper", "DaemonService  enabled is :" + z + ", no need repeat set.");
                            return;
                        } catch (ClassNotFoundException unused) {
                            str2 = "cant't find service class:" + str4;
                        }
                    } else {
                        str2 = "cant't find DaemonService";
                    }
                    cn.jiguang.w.f.i("JComponentHelper", str2);
                    return;
                }
                str3 = "PackageManager is null, give up setComponentEnabled";
            } catch (Throwable th) {
                cn.jiguang.w.f.i("JComponentHelper", "setServiceEnabled throwable:" + th.getMessage());
                return;
            }
        }
        cn.jiguang.w.f.j("JComponentHelper", str3);
    }

    private static void b(Context context, boolean z, Class cls) {
        String str;
        if (context == null) {
            str = "context is null, give up setComponentEnabled";
        } else {
            try {
                PackageManager packageManager = context.getApplicationContext().getPackageManager();
                if (packageManager != null) {
                    int i = z ? 1 : 2;
                    ComponentName componentName = new ComponentName(context, (Class<?>) cls);
                    if (packageManager.getComponentEnabledSetting(componentName) == i) {
                        cn.jiguang.w.f.c("JComponentHelper", componentName.getClassName() + " enabled is :" + z + ", no need repeat set.");
                        return;
                    }
                    cn.jiguang.w.f.c("JComponentHelper", componentName + " setDownloadProviderEnabledSetting newState: " + i);
                    packageManager.setComponentEnabledSetting(componentName, i, 1);
                    return;
                }
                str = "PackageManager is null, give up setComponentEnabled";
            } catch (Throwable th) {
                cn.jiguang.w.f.i("JComponentHelper", "setContentProviderEnabled throwable:" + th.getMessage());
                return;
            }
        }
        cn.jiguang.w.f.j("JComponentHelper", str);
    }

    private static boolean b(Context context) {
        try {
            String strU = cn.jiguang.av.a.a().u(context);
            return !TextUtils.isEmpty(strU) && TextUtils.equals(e, strU.toLowerCase());
        } catch (Throwable th) {
            cn.jiguang.w.f.j("JComponentHelper", "get MANUFACTURER failed - error:" + th);
            return false;
        }
    }

    public static void a(Context context, boolean z) {
        try {
            if (c == z) {
                return;
            }
            c = z;
            a(context, z, "cn.jpush.android.intent.DaemonService", Class.forName("cn.jpush.android.service.DaemonService", false, context.getClassLoader()));
            b(context, z, Class.forName("cn.jpush.android.service.DownloadProvider", false, context.getClassLoader()));
            a(context, z, Class.forName("cn.jpush.android.service.DActivity", false, context.getClassLoader()));
            a(context, z, Class.forName("cn.jpush.android.service.BActivity", false, context.getClassLoader()));
        } catch (Throwable th) {
            cn.jiguang.w.f.c("JComponentHelper", "setComponentEnable failed, " + th.getMessage());
        }
    }

    private static void a(Context context, boolean z, Class cls) {
        String str;
        if (context == null) {
            str = "context is null, give up setComponentEnabled";
        } else {
            if (cls == null) {
                return;
            }
            try {
                PackageManager packageManager = context.getApplicationContext().getPackageManager();
                if (packageManager != null) {
                    int i = z ? 1 : 2;
                    ComponentName componentName = new ComponentName(context, (Class<?>) cls);
                    if (packageManager.getComponentEnabledSetting(componentName) == i) {
                        cn.jiguang.w.f.c("JComponentHelper", componentName.getClassName() + " enabled is :" + z + ", no need repeat set.");
                        return;
                    }
                    cn.jiguang.w.f.c("JComponentHelper", componentName + " setActivityEnabledSetting newState: " + i);
                    packageManager.setComponentEnabledSetting(componentName, i, 1);
                    return;
                }
                str = "PackageManager is null, give up setComponentEnabled";
            } catch (Throwable th) {
                cn.jiguang.w.f.i("JComponentHelper", "setActivityEnabled throwable:" + th.getMessage());
                return;
            }
        }
        cn.jiguang.w.f.j("JComponentHelper", str);
    }

    public static cn.jiguang.n.c a(Context context, PackageManager packageManager, String str, String str2) {
        StringBuilder sb;
        String message;
        if (packageManager != null && !TextUtils.isEmpty(str)) {
            try {
                int iCheckPermission = packageManager.checkPermission(str + ".permission.JPUSH_MESSAGE", str);
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
                if (applicationInfo != null && applicationInfo.metaData != null) {
                    String strA = cn.jiguang.v.a.a(context);
                    Intent intent = new Intent();
                    intent.setClassName(str, "cn.jpush.android.service.PushService");
                    boolean z = packageManager.resolveService(intent, 0) != null;
                    if (iCheckPermission == 0 && z && !TextUtils.isEmpty(strA) && strA.length() == 24) {
                        cn.jiguang.n.c cVar = new cn.jiguang.n.c(str, str2, applicationInfo.targetSdkVersion);
                        cVar.d = str + ".DownloadProvider";
                        return cVar;
                    }
                }
            } catch (PackageManager$NameNotFoundException e2) {
                sb = new StringBuilder("checkWhetherToStart exception:");
                message = e2.toString();
                sb.append(message);
                cn.jiguang.w.f.i("JComponentHelper", sb.toString());
            } catch (Throwable th) {
                sb = new StringBuilder("checkWhetherToStart throwable:");
                message = th.getMessage();
                sb.append(message);
                cn.jiguang.w.f.i("JComponentHelper", sb.toString());
            }
        }
        return null;
    }

    public static boolean a(Context context) {
        Boolean bool = d;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = b(context) ? Boolean.TRUE : Boolean.FALSE;
        d = bool2;
        return bool2.booleanValue();
    }

    public static boolean a(Context context, String str, Intent intent, boolean z) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            intent.setPackage(str);
            if (!z) {
                intent.setAction("cn.jpush.android.intent.DActivity");
                intent.addCategory(str);
            }
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            if (resolveInfoResolveActivity == null) {
                cn.jiguang.w.f.i("JComponentHelper", "getDActivity resolveInfo was null from:" + intent);
                return false;
            }
            cn.jiguang.w.f.c("JComponentHelper", "target actvity name:" + resolveInfoResolveActivity.activityInfo.name + ", theme:" + resolveInfoResolveActivity.activityInfo.theme + ", exported:" + resolveInfoResolveActivity.activityInfo.exported + ", enable: " + resolveInfoResolveActivity.activityInfo.enabled);
            if (resolveInfoResolveActivity.activityInfo.exported && (!a(str) || resolveInfoResolveActivity.activityInfo.enabled)) {
                if (b.contains(str) || resolveInfoResolveActivity.activityInfo.theme == 16973840) {
                    cn.jiguang.w.f.c("JComponentHelper", "dIntent:" + intent);
                    return true;
                }
                cn.jiguang.w.f.i("JComponentHelper", resolveInfoResolveActivity.activityInfo.name + "activity theme must config as @android:style/Theme.Translucent.NoTitleBar");
                return false;
            }
            cn.jiguang.w.f.i("JComponentHelper", "activity muse be exported and enabled");
            return false;
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JComponentHelper", "get deeplink activity error#" + th);
            return false;
        }
    }

    private static boolean a(String str) {
        boolean zContains = a.contains(str);
        StringBuilder sb = new StringBuilder("package[");
        sb.append(str);
        sb.append("] need check activity enable state, ");
        sb.append(!zContains);
        cn.jiguang.w.f.f("JComponentHelper", sb.toString());
        return !zContains;
    }
}

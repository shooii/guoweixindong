package cn.jpush.android.s;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static int a = 0;
    private static WeakReference<Activity> b = null;
    private static String c = "";
    private static AtomicLong e = new AtomicLong(System.currentTimeMillis());
    private String d;

    public void a(Activity activity) {
        b = new WeakReference<>(activity);
    }

    public void b(Activity activity) {
        String str;
        if (activity == null) {
            str = "onActivityStarted activity is null";
        } else {
            try {
                String name = activity.getClass().getName();
                Logger.d("InAppLifeListener", "[onActivityStarted], gLatestActivityName: " + c + ", activityTaskCount: " + a + " currentActivity: " + name);
                a(activity);
                Context appContext = JPushConstants.getAppContext(activity);
                String packageName = appContext.getPackageName();
                Logger.d("InAppLifeListener", "mLastPkg=" + this.d + " currentPkg=" + packageName);
                if (a != 0) {
                    if (!TextUtils.equals(name, c) && TextUtils.equals(packageName, this.d)) {
                        Logger.d("InAppLifeListener", "use enter new activity,show inapp message");
                    }
                    c = name;
                    this.d = packageName;
                    a++;
                    return;
                }
                Logger.d("InAppLifeListener", "is foreground, change foreground state");
                e.set(System.currentTimeMillis());
                cn.jpush.android.o.a.a().a(appContext, true, name);
                c = name;
                this.d = packageName;
                a++;
                return;
            } catch (Throwable th) {
                str = "onActivityStarted error, " + th.getMessage();
            }
        }
        Logger.w("InAppLifeListener", str);
    }

    public void c(Activity activity) {
        a(activity);
    }

    public void d(Activity activity) {
        String str;
        WeakReference<Activity> weakReference;
        if (activity == null || ((weakReference = b) != null && weakReference.get() == null)) {
            str = "onActivityPaused activity is null";
        } else {
            try {
                WeakReference<Activity> weakReference2 = b;
                if (weakReference2 == null || weakReference2.get() != activity) {
                    return;
                }
                b = new WeakReference<>(null);
                return;
            } catch (Throwable th) {
                str = " onActivityDestroyed error, " + th.getMessage();
            }
        }
        Logger.w("InAppLifeListener", str);
    }

    public void e(Activity activity) {
        String str;
        if (activity == null) {
            str = "onActivityStopped activity is null";
        } else {
            try {
                String name = activity.getClass().getName();
                Logger.d("InAppLifeListener", "[onActivityStopped], curClzName: " + name + ", latestCurClzName: " + c + ", activityTaskCount: " + a);
                cn.jpush.android.o.a.a().a(activity.getApplicationContext(), name);
                int i = a;
                if (i > 0) {
                    i--;
                    a = i;
                }
                if (i == 0 && !c.equals(name)) {
                    a++;
                    return;
                }
                return;
            } catch (Throwable th) {
                str = "onActivityStopped error, " + th.getMessage();
            }
        }
        Logger.w("InAppLifeListener", str);
    }

    public void f(Activity activity) {
        String str;
        Logger.d("InAppLifeListener", "[onActivityDestroyed]");
        if (activity == null) {
            str = "onActivityDestroyed activity is null";
        } else {
            try {
                cn.jpush.android.o.a.a().a(activity.getApplicationContext(), activity.getClass().getCanonicalName());
                return;
            } catch (Throwable th) {
                str = "onActivityDestroyed error, " + th.getMessage();
            }
        }
        Logger.w("InAppLifeListener", str);
    }

    public static Activity a(Context context) {
        return b(context);
    }

    public static long a() {
        return e.get();
    }

    private static Activity b(Context context) {
        try {
            if (b != null) {
                Logger.d("InAppLifeListener", "mActivity is null, try to user weakActivity: " + b);
                Activity activity = b.get();
                if (activity != null && !activity.isFinishing()) {
                    Logger.dd("InAppLifeListener", "use weak activity, " + b.get().getLocalClassName());
                    return activity;
                }
            }
            Activity activityK = cn.jpush.android.ad.b.k(context);
            if (activityK == null || activityK.isFinishing()) {
                return null;
            }
            Logger.dd("InAppLifeListener", "use current stack activity, " + activityK.getLocalClassName());
            b = new WeakReference<>(activityK);
            return null;
        } catch (Throwable th) {
            Logger.w("InAppLifeListener", "getActivityInternal error, " + th.getMessage());
            return null;
        }
    }
}

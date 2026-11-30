package com.tencent.liteav.base.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityManager$RunningAppProcessInfo;
import android.app.Application;
import android.app.Application$ActivityLifecycleCallbacks;
import android.content.Context;
import android.os.Bundle;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class i implements Application$ActivityLifecycleCallbacks {
    private static final q<Boolean> b = new q<>(k.a());
    public volatile boolean a;
    private volatile WeakReference<Activity> c;
    private volatile Boolean d;
    private volatile i$a e;
    private final Set<Integer> f;
    private final Set<Integer> g;
    private final m h;

    private i() {
        this.c = null;
        this.d = null;
        this.f = new HashSet();
        this.g = new HashSet();
        this.h = new m();
        this.a = false;
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            Log.e("ProcessLifecycleOwner", "ProcessStateOwner init failed. Context is null", new Object[0]);
        } else {
            ((Application) applicationContext.getApplicationContext()).registerActivityLifecycleCallbacks(this);
        }
    }

    private static boolean a(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                Log.e("ProcessLifecycleOwner", "activityManager is null.", new Object[0]);
                return false;
            }
            List<ActivityManager$RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses == null) {
                Log.e("ProcessLifecycleOwner", "processInfoList is null.", new Object[0]);
                return false;
            }
            for (ActivityManager$RunningAppProcessInfo activityManager$RunningAppProcessInfo : runningAppProcesses) {
                if (activityManager$RunningAppProcessInfo.importance == 100 && context.getPackageName().equals(activityManager$RunningAppProcessInfo.processName)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            Log.e("ProcessLifecycleOwner", "Get App background state failed. ".concat(String.valueOf(e)), new Object[0]);
            return false;
        }
    }

    private synchronized void b(boolean z) {
        try {
            if (this.d == null || this.d.booleanValue() != z) {
                this.d = Boolean.valueOf(z);
                b.a(Boolean.valueOf(z));
                i$a i_a = this.e;
                if (i_a != null && this.a) {
                    this.h.a(j.a(this, i_a, z));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ Boolean d() throws Exception {
        return Boolean.valueOf(a(ContextUtils.getApplicationContext()));
    }

    public final Activity c() {
        WeakReference<Activity> weakReference = this.c;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final synchronized void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final synchronized void onActivityDestroyed(Activity activity) {
        try {
            if (this.a) {
                StringBuilder sb = new StringBuilder("onActivityDestroyed, activity=");
                sb.append(activity);
                sb.append(" mActivity=");
                sb.append(this.c != null ? this.c.get() : "null");
                Log.i("ProcessLifecycleOwner", sb.toString(), new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final synchronized void onActivityPaused(Activity activity) {
        this.g.add(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final synchronized void onActivityResumed(Activity activity) {
        b(activity);
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final synchronized void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final synchronized void onActivityStarted(Activity activity) {
        b(activity);
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final synchronized void onActivityStopped(Activity activity) {
        try {
            if (this.a) {
                StringBuilder sb = new StringBuilder("onActivityStopped, activity=");
                sb.append(activity);
                sb.append(" mActivity=");
                sb.append(this.c != null ? this.c.get() : "null");
                Log.i("ProcessLifecycleOwner", sb.toString(), new Object[0]);
            }
            int iHashCode = activity.hashCode();
            boolean zContains = this.f.contains(Integer.valueOf(iHashCode));
            Set<Integer> set = this.f;
            if (zContains) {
                set.remove(Integer.valueOf(iHashCode));
                b(this.f.size() == 0);
                if (this.c != null && this.c.get() == activity) {
                    this.c = null;
                }
            } else if (set.size() != 0) {
                b(false);
            } else if (this.g.contains(Integer.valueOf(iHashCode))) {
                b(true);
            }
            this.g.remove(Integer.valueOf(iHashCode));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean b() {
        try {
            if (this.d == null) {
                this.d = b.a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.d.booleanValue();
    }

    private void b(Activity activity) {
        this.f.add(Integer.valueOf(activity.hashCode()));
        this.c = new WeakReference<>(activity);
        b(false);
        if (this.a) {
            Log.i("ProcessLifecycleOwner", "update activity to ".concat(String.valueOf(activity)), new Object[0]);
        }
    }

    public /* synthetic */ i(byte b2) {
        this();
    }

    public static i a() {
        return i$b.a();
    }

    public final synchronized void a(Activity activity) {
        if (activity == null) {
            return;
        }
        if (c() != null) {
            Log.i("ProcessLifecycleOwner", "activity is exists, don't need activity from user", new Object[0]);
            return;
        }
        this.c = new WeakReference<>(activity);
        Log.i("ProcessLifecycleOwner", "update activity to " + activity + " from user", new Object[0]);
    }

    public final synchronized void a(i$a i_a) {
        this.e = i_a;
    }

    public static /* synthetic */ void a(i iVar, i$a i_a, boolean z) {
        if (iVar.a && i_a == iVar.e) {
            i_a.a(z);
        }
    }

    public static void a(boolean z) {
        b.a(Boolean.valueOf(z));
    }
}

package com.tencent.bugly.proguard;

import android.app.Activity;
import android.app.Application$ActivityLifecycleCallbacks;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class s$a implements Application$ActivityLifecycleCallbacks {
    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        String name = activity.getClass().getName();
        if (s.b() == null || s.b().getName().equals(name)) {
            al.c(">>> %s onCreated <<<", name);
            aa aaVarB = aa.b();
            if (aaVarB != null) {
                aaVarB.M.add(s.a(name, "onCreated"));
            }
        }
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        String name = activity.getClass().getName();
        if (s.b() == null || s.b().getName().equals(name)) {
            al.c(">>> %s onDestroyed <<<", name);
            aa aaVarB = aa.b();
            if (aaVarB != null) {
                aaVarB.M.add(s.a(name, "onDestroyed"));
            }
        }
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        String name = activity.getClass().getName();
        if (s.b() == null || s.b().getName().equals(name)) {
            al.c(">>> %s onPaused <<<", name);
            aa aaVarB = aa.b();
            if (aaVarB == null) {
                return;
            }
            aaVarB.M.add(s.a(name, "onPaused"));
            long jCurrentTimeMillis = System.currentTimeMillis();
            aaVarB.B = jCurrentTimeMillis;
            aaVarB.C = jCurrentTimeMillis - aaVarB.A;
            s.c(jCurrentTimeMillis);
            if (aaVarB.C < 0) {
                aaVarB.C = 0L;
            }
            aaVarB.z = "background";
        }
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        String name = activity.getClass().getName();
        if (s.b() == null || s.b().getName().equals(name)) {
            al.c(">>> %s onResumed <<<", name);
            aa aaVarB = aa.b();
            if (aaVarB == null) {
                return;
            }
            aaVarB.M.add(s.a(name, "onResumed"));
            aaVarB.z = name;
            long jCurrentTimeMillis = System.currentTimeMillis();
            aaVarB.A = jCurrentTimeMillis;
            aaVarB.D = jCurrentTimeMillis - s.c();
            long jD = aaVarB.A - s.d();
            if (jD > (s.e() > 0 ? s.e() : s.f())) {
                aaVarB.d();
                s.g();
                al.a("[session] launch app one times (app in background %d seconds and over %d seconds)", Long.valueOf(jD / 1000), Long.valueOf(s.f() / 1000));
                if (s.h() % s.i() == 0) {
                    s.b.a(4, s.j());
                    return;
                }
                s.b.a(4, false);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 - s.k() > s.l()) {
                    s.b(jCurrentTimeMillis2);
                    al.a("add a timer to upload hot start user info", new Object[0]);
                    if (s.j()) {
                        ak.a().a(new r$a(s.b, null, true), s.l());
                    }
                }
            }
        }
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        al.c(">>> %s onStart <<<", activity.getClass().getName());
        aa.b().a(activity.hashCode(), true);
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        al.c(">>> %s onStop <<<", activity.getClass().getName());
        aa.b().a(activity.hashCode(), false);
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}

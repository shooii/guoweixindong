package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application$ActivityLifecycleCallbacks;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cj implements Application$ActivityLifecycleCallbacks {
    private static final String a = "ForegroundBackgroundListener";
    private static final long b = 500;
    private List<cj$a> c = new ArrayList();
    private boolean d = false;
    private int e = 0;
    private Handler f = new Handler(Looper.getMainLooper());
    private Runnable g = new cj$1(this);

    private void b() {
        Iterator<cj$a> it = this.c.iterator();
        while (it.hasNext()) {
            try {
                it.next().a();
            } catch (Throwable th) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: Error in onSwitchForeground callback: " + th.getMessage());
            }
        }
    }

    private void c() {
        Iterator<cj$a> it = this.c.iterator();
        while (it.hasNext()) {
            try {
                it.next().b();
            } catch (Throwable th) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: Error in onSwitchBackground callback: " + th.getMessage());
            }
        }
    }

    public static /* synthetic */ void d(cj cjVar) {
        cjVar.b();
    }

    public void a(cj$a cj_a) {
        if (cj_a == null || this.c.contains(cj_a)) {
            return;
        }
        this.c.add(cj_a);
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.e++;
        this.f.removeCallbacks(this.g);
        this.f.postDelayed(this.g, b);
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.e--;
        this.f.removeCallbacks(this.g);
        this.f.postDelayed(this.g, b);
    }

    public static /* synthetic */ boolean a(cj cjVar, boolean z) {
        cjVar.d = z;
        return z;
    }

    public static /* synthetic */ int a(cj cjVar) {
        return cjVar.e;
    }

    public boolean a() {
        return this.d;
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public static /* synthetic */ void c(cj cjVar) {
        cjVar.c();
    }

    public void b(cj$a cj_a) {
        if (cj_a != null) {
            this.c.remove(cj_a);
        }
    }

    public static /* synthetic */ boolean b(cj cjVar) {
        return cjVar.d;
    }
}

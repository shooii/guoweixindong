package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.app.Application$ActivityLifecycleCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.tencent.trtc.hardwareearmonitor.honor.HonorResultCode;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class p implements Application$ActivityLifecycleCallbacks {
    private static p a = new p();
    private final int b = HonorResultCode.AUDIO_PLAY_SERVICE_SUCCESS;
    private boolean c = false;
    private boolean d = true;
    private Handler e = new Handler(Looper.getMainLooper());
    private ArrayList<q> f = new ArrayList<>();
    private p$a g = new p$a(this);

    private p() {
    }

    public static /* synthetic */ ArrayList c(p pVar) {
        return pVar.f;
    }

    public synchronized void a(q qVar) {
        if (qVar != null) {
            this.f.add(qVar);
        }
    }

    public synchronized void b(q qVar) {
        if (qVar != null) {
            for (int i = 0; i < this.f.size(); i++) {
                try {
                    if (this.f.get(i) == qVar) {
                        this.f.remove(i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.d = true;
        p$a p_a = this.g;
        if (p_a != null) {
            this.e.removeCallbacks(p_a);
            this.e.postDelayed(this.g, 3000L);
        }
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.d = false;
        this.c = true;
        p$a p_a = this.g;
        if (p_a != null) {
            this.e.removeCallbacks(p_a);
        }
    }

    public static /* synthetic */ boolean a(p pVar, boolean z) {
        pVar.c = z;
        return z;
    }

    public static void a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(a);
        }
    }

    public static p a() {
        return a;
    }

    public static /* synthetic */ boolean a(p pVar) {
        return pVar.c;
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public static /* synthetic */ boolean b(p pVar) {
        return pVar.d;
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}

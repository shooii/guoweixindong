package net.bitdynamic.bitdynamicapp;

import defpackage.*;
import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.os.Bundle;
import android.util.Log;
import com.umeng.analytics.MobclickAgent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MyApplication$a implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ MyApplication a;

    public MyApplication$a(MyApplication myApplication) {
        this.a = myApplication;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        MyApplication.c(this.a).add(activity);
        MyApplication myApplication = this.a;
        MyApplication.d(myApplication, MyApplication.b(myApplication) + 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        MyApplication.c(this.a).remove(activity);
        if (MyApplication.c(this.a).isEmpty()) {
            MobclickAgent.onKillProcess(MyApplication.c);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        MyApplication myApplication = this.a;
        MyApplication.d(myApplication, MyApplication.b(myApplication) - 1);
        if (MyApplication.b(this.a) == 0) {
            Log.e("AABB", "所有Activity都停止，APP进入后台运行");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}

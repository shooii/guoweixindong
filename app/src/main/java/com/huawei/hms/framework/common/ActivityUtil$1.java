package com.huawei.hms.framework.common;

import android.app.Activity;
import android.app.Application$ActivityLifecycleCallbacks;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ActivityUtil$1 implements Application$ActivityLifecycleCallbacks {
    private int activityStartCount = 0;
    final /* synthetic */ ActivityUtil this$0;

    public ActivityUtil$1(ActivityUtil activityUtil) {
        this.this$0 = activityUtil;
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        int i = this.activityStartCount + 1;
        this.activityStartCount = i;
        if (i == 1) {
            ActivityUtil.access$002(this.this$0, true);
            Logger.d("ActivityUtil", "onActivityStarted");
            for (int i2 = 0; i2 < ActivityUtil.access$100(this.this$0).size(); i2++) {
                ((ActivityUtil$OnAppStatusListener) ActivityUtil.access$100(this.this$0).get(i2)).onFront();
            }
        }
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i = this.activityStartCount - 1;
        this.activityStartCount = i;
        if (i == 0) {
            Logger.d("ActivityUtil", "onActivityStopped");
            ActivityUtil.access$002(this.this$0, false);
            for (int i2 = 0; i2 < ActivityUtil.access$100(this.this$0).size(); i2++) {
                ((ActivityUtil$OnAppStatusListener) ActivityUtil.access$100(this.this$0).get(i2)).onBack();
            }
        }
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
}

package com.huawei.hms.framework.common;

import android.app.Activity;
import android.app.Application$ActivityLifecycleCallbacks;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CommonActivityUtil$1 implements Application$ActivityLifecycleCallbacks {
    private int activityStartCount = 0;
    final /* synthetic */ CommonActivityUtil this$0;

    public CommonActivityUtil$1(CommonActivityUtil commonActivityUtil) {
        this.this$0 = commonActivityUtil;
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Logger.i("CommonActivityUtil", "onActivityStarted");
        int i = this.activityStartCount + 1;
        this.activityStartCount = i;
        if (i == 1) {
            CommonActivityUtil.access$002(this.this$0, true);
            Logger.d("CommonActivityUtil", "onActivityStarted");
            for (int i2 = 0; i2 < CommonActivityUtil.access$100(this.this$0).size(); i2++) {
                ((CommonActivityUtil$OnAppStatusListener) CommonActivityUtil.access$100(this.this$0).get(i2)).onFront();
            }
        }
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.activityStartCount--;
        Logger.i("CommonActivityUtil", "onActivityStopped");
        if (this.activityStartCount == 0) {
            Logger.d("CommonActivityUtil", "onActivityStopped");
            CommonActivityUtil.access$002(this.this$0, false);
            for (int i = 0; i < CommonActivityUtil.access$100(this.this$0).size(); i++) {
                ((CommonActivityUtil$OnAppStatusListener) CommonActivityUtil.access$100(this.this$0).get(i)).onBack();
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

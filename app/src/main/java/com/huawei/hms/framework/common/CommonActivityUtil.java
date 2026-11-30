package com.huawei.hms.framework.common;

import android.app.Application;
import android.app.Application$ActivityLifecycleCallbacks;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CommonActivityUtil {
    private static final int MAX_NUM = 20;
    private static final String TAG = "CommonActivityUtil";
    private static volatile CommonActivityUtil instance;
    private boolean isForeground;
    private List<CommonActivityUtil$OnAppStatusListener> onAppStatusListeners = new ArrayList();
    private boolean isRegistered = false;
    private Application$ActivityLifecycleCallbacks activityLifecycleCallbacks = new CommonActivityUtil$1(this);

    private CommonActivityUtil() {
    }

    public static /* synthetic */ boolean access$002(CommonActivityUtil commonActivityUtil, boolean z) {
        commonActivityUtil.isForeground = z;
        return z;
    }

    public static /* synthetic */ List access$100(CommonActivityUtil commonActivityUtil) {
        return commonActivityUtil.onAppStatusListeners;
    }

    public static PendingIntent getActivities(Context context, int i, Intent[] intentArr, int i2) {
        if (context == null) {
            Logger.w(TAG, "context is null");
            return null;
        }
        try {
            return PendingIntent.getActivities(context, i, intentArr, i2);
        } catch (RuntimeException e) {
            Logger.e(TAG, "dealType rethrowFromSystemServer:", e);
            return null;
        }
    }

    public static CommonActivityUtil getInstance() {
        if (instance == null) {
            synchronized (CommonActivityUtil.class) {
                try {
                    if (instance == null) {
                        Logger.i(TAG, "new CommonActivityUtil");
                        instance = new CommonActivityUtil();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    @Deprecated
    public static boolean isForeground(Context context) {
        return getInstance().isForeground();
    }

    public boolean isRegistered() {
        return this.isRegistered;
    }

    public void register(Context context) {
        if (context == null) {
            Logger.i(TAG, "appContext is null");
        }
        if (!(context instanceof Application)) {
            Logger.w(TAG, "context is not application, register background fail");
        } else {
            ((Application) context).registerActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
            this.isRegistered = true;
        }
    }

    public void setOnAppStatusListener(CommonActivityUtil$OnAppStatusListener commonActivityUtil$OnAppStatusListener) {
        if (commonActivityUtil$OnAppStatusListener == null) {
            Logger.w(TAG, "onAppStatusListener is null");
        } else if (this.onAppStatusListeners.size() >= 20) {
            Logger.w(TAG, "onAppStatusListener of count is max");
        } else {
            this.onAppStatusListeners.add(commonActivityUtil$OnAppStatusListener);
        }
    }

    public void unRegister() {
        Context appContext = ContextHolder.getAppContext();
        if (appContext instanceof Application) {
            ((Application) appContext).unregisterActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
        } else {
            Logger.w(TAG, "context is not application, unRegister background fail");
        }
    }

    public boolean isForeground() {
        return this.isForeground;
    }
}

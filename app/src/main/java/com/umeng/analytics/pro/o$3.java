package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application$ActivityLifecycleCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import com.umeng.analytics.MobclickAgent$PageMode;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class o$3 implements Application$ActivityLifecycleCallbacks {
    final /* synthetic */ o a;

    public o$3(o oVar) {
        this.a = oVar;
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        o.z().a(activity, bundle);
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (FieldManager.allow(com.umeng.commonsdk.utils.d.F)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger enabled.");
            synchronized (o.x()) {
                try {
                    if (o.y()) {
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger disabled.");
        }
        if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent$PageMode.AUTO) {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent$PageMode.MANUAL) {
                com.umeng.analytics.b.a().i();
            }
        } else {
            o.c(this.a, activity);
            com.umeng.analytics.b.a().i();
            this.a.b = false;
            o.z().d(activity);
        }
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "***>>> 触发 " + activity.getClass().getName() + " onResumed 事件");
        if (o.c(this.a) && o.d(this.a) && !o.n(this.a)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jE = jCurrentTimeMillis - o.e(this.a);
            int i = jE >= 1500 ? 1 : 0;
            o.c(this.a, true);
            o oVar = this.a;
            o$d o_d = new o$d(oVar, o.a(oVar), activity.getClass().getName(), jCurrentTimeMillis, jE, i);
            synchronized (o.r()) {
                o.o(this.a).add(o_d);
            }
            if (UMConfigure.getInitStatus()) {
                com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.A, com.umeng.ccg.d.a(), null, 0L);
            }
            o.a(this.a, false);
            o.a(this.a, (String) null);
        }
        if (FieldManager.allow(com.umeng.commonsdk.utils.d.F)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger enabled.");
            synchronized (o.x()) {
                try {
                    if (o.y()) {
                        o.c(false);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            o.b(this.a, activity);
        } else {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger disabled.");
            o.b(this.a, activity);
        }
        o.z().c(activity);
        o.A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (activity != null) {
            if (o.i(this.a) <= 0) {
                if (o.d == null) {
                    o.d = UUID.randomUUID().toString();
                }
                int i = o.e;
                ?? r0 = i;
                if (i == -1) {
                    ?? IsTaskRoot = activity.isTaskRoot();
                    o.e = IsTaskRoot;
                    r0 = IsTaskRoot;
                }
                if (r0 == 0 && UMUtils.isMainProgress(activity)) {
                    HashMap map = new HashMap();
                    map.put("activityName", activity.toString());
                    map.put("pid", Integer.valueOf(Process.myPid()));
                    map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                    com.umeng.analytics.b bVarA = com.umeng.analytics.b.a();
                    if (bVarA != null) {
                        bVarA.a((Context) activity, "$$_onUMengEnterForegroundInitError", (Map<String, Object>) map);
                    }
                    o.e = -2;
                    if (UMConfigure.isDebugLog()) {
                        UMLog.mutlInfo(2, m.ar);
                    }
                } else if (o.e == 1 || !UMUtils.isMainProgress(activity)) {
                    HashMap map2 = new HashMap();
                    map2.put("pairUUID", o.d);
                    map2.put("pid", Integer.valueOf(Process.myPid()));
                    map2.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                    map2.put("activityName", activity.toString());
                    if (com.umeng.analytics.b.a() != null) {
                        com.umeng.analytics.b.a().a((Context) activity, "$$_onUMengEnterForeground", (Map<String, Object>) map2);
                    }
                }
            }
            int iJ = o.j(this.a);
            o oVar = this.a;
            if (iJ < 0) {
                o.k(oVar);
            } else {
                o.l(oVar);
            }
        }
        if (!o.s()) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "PI: local switch is off!");
            return;
        }
        if (!o.t()) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "PI: cloud switch is off!");
            return;
        }
        String strA = o.a(this.a, activity);
        if (strA == null || strA.isEmpty()) {
            return;
        }
        String packageName = DeviceConfig.getPackageName(UMGlobalContext.getAppContext());
        if (packageName.isEmpty() || packageName.equalsIgnoreCase(strA)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> PI: internal path switch, or pkg is null. ignore it.");
            return;
        }
        o.b(System.currentTimeMillis());
        o.b(strA);
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>PI: p: " + strA + "; ts: " + o.u());
        String strA2 = o.a(this.a, activity, strA);
        synchronized (o.v()) {
            o.m(this.a).add(new o$b(this.a, o.w(), o.u(), strA2));
            o.b("");
            o.b(0L);
        }
        if (UMConfigure.getInitStatus()) {
            com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.u, com.umeng.ccg.d.a(), null, 0L);
        }
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "***>>> 触发 " + activity.getClass().getName() + " onStopped 事件");
        if (o.c(this.a) && !o.d(this.a)) {
            o.a(this.a, System.currentTimeMillis());
            o.b(this.a, true);
            o oVar = this.a;
            o$d o_d = new o$d(oVar, o.a(oVar), activity.getClass().getName(), o.e(this.a), 0L, -1);
            synchronized (o.r()) {
                o.f(this.a).add(o_d);
            }
            if (UMConfigure.getInitStatus()) {
                com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.A, com.umeng.ccg.d.a(), null, 0L);
            }
        }
        UMLog uMLog = UMConfigure.umDebugLog;
        MobclickAgent$PageMode mobclickAgent$PageMode = MobclickAgent$PageMode.AUTO;
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        o oVar2 = this.a;
        if (zIsChangingConfigurations) {
            o.g(oVar2);
            return;
        }
        o.h(oVar2);
        if (o.i(this.a) <= 0) {
            if (o.e == 0 && UMUtils.isMainProgress(activity)) {
                return;
            }
            int i = o.e;
            if (i == 1 || (i == 0 && !UMUtils.isMainProgress(activity))) {
                HashMap map = new HashMap();
                map.put("pairUUID", o.d);
                map.put("reason", "Normal");
                map.put("pid", Integer.valueOf(Process.myPid()));
                map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                map.put("activityName", activity.toString());
                com.umeng.analytics.b bVarA = com.umeng.analytics.b.a();
                if (bVarA != null) {
                    bVarA.a((Context) activity, "$$_onUMengEnterBackground", (Map<String, Object>) map);
                }
                if (o.d != null) {
                    o.d = null;
                }
            }
        }
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}

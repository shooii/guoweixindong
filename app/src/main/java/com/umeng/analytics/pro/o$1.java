package com.umeng.analytics.pro;

import android.app.Instrumentation$ActivityMonitor;
import android.app.Instrumentation$ActivityResult;
import android.content.ComponentName;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class o$1 extends Instrumentation$ActivityMonitor {
    final /* synthetic */ String a;
    final /* synthetic */ o b;

    public o$1(o oVar, String str) {
        this.b = oVar;
        this.a = str;
    }

    @Override // android.app.Instrumentation$ActivityMonitor
    public Instrumentation$ActivityResult onStartActivity(Intent intent) {
        if (intent == null) {
            return super.onStartActivity(null);
        }
        if (TextUtils.equals(intent.getPackage(), this.a)) {
            return super.onStartActivity(intent);
        }
        ComponentName component = intent.getComponent();
        if (component != null && TextUtils.equals(component.getPackageName(), this.a)) {
            return super.onStartActivity(intent);
        }
        if (o.l() == null) {
            return super.onStartActivity(intent);
        }
        try {
            ComponentName componentNameResolveActivity = intent.resolveActivity(o.l().getPackageManager());
            if (componentNameResolveActivity != null && !TextUtils.equals(componentNameResolveActivity.getPackageName(), this.a)) {
                o.a(System.currentTimeMillis());
                o.a(componentNameResolveActivity.getPackageName());
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>PO: p: " + o.m() + "; ts: " + o.n());
                String strA = o.a(this.b, intent);
                o.a(this.b, UUID.randomUUID().toString());
                o.a(this.b, true);
                o.b(this.b, false);
                o.c(this.b, false);
                o.a(this.b, 0L);
                synchronized (o.o()) {
                    o.b(this.b).add(new o$c(this.b, componentNameResolveActivity.getPackageName(), componentNameResolveActivity.getClassName(), o.p(), o.n(), Base64.encodeToString(ay.a(Log.getStackTraceString(new Throwable()).getBytes(), UMConfigure.sAppkey.getBytes()), 0), strA, o.a(this.b)));
                    o.a("");
                    o.a(0L);
                }
                if (UMConfigure.getInitStatus()) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "***>>> 触发PO 出端事件。");
                    com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), com.umeng.ccg.c.v, com.umeng.ccg.d.a(), null, 0L);
                }
            }
        } catch (Throwable unused) {
        }
        return super.onStartActivity(intent);
    }
}

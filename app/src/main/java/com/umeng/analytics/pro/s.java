package com.umeng.analytics.pro;

import com.umeng.analytics.AnalyticsConfig;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class s implements Thread$UncaughtExceptionHandler {
    private Thread$UncaughtExceptionHandler a;
    private w b;

    public s() {
        if (Thread.getDefaultUncaughtExceptionHandler() == this) {
            return;
        }
        this.a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    private void a(Throwable th) {
        boolean z = AnalyticsConfig.CATCH_EXCEPTION;
        w wVar = this.b;
        if (z) {
            wVar.a(th);
        } else {
            wVar.a(null);
        }
    }

    @Override // java.lang.Thread$UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        a(th);
        Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler = this.a;
        if (thread$UncaughtExceptionHandler == null || thread$UncaughtExceptionHandler == Thread.getDefaultUncaughtExceptionHandler()) {
            return;
        }
        this.a.uncaughtException(thread, th);
    }

    public void a(w wVar) {
        this.b = wVar;
    }
}

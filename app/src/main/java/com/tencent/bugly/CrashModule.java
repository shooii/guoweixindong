package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import com.tencent.bugly.proguard.aa;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.aq;
import com.tencent.bugly.proguard.at;
import com.tencent.bugly.proguard.au;
import com.tencent.bugly.proguard.o;
import com.tencent.bugly.proguard.u;
import com.tencent.bugly.proguard.z;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CrashModule extends o {
    public static final int MODULE_ID = 1004;
    private static int c;
    private static CrashModule e = new CrashModule();
    private long a;
    private BuglyStrategy$a b;
    private boolean d = false;

    private synchronized void a(Context context, BuglyStrategy buglyStrategy) {
        if (buglyStrategy == null) {
            return;
        }
        try {
            String libBuglySOFilePath = buglyStrategy.getLibBuglySOFilePath();
            if (!TextUtils.isEmpty(libBuglySOFilePath)) {
                aa.a(context).u = libBuglySOFilePath;
                al.a("setted libBugly.so file path :%s", libBuglySOFilePath);
            }
            if (buglyStrategy.getCrashHandleCallback() != null) {
                this.b = buglyStrategy.getCrashHandleCallback();
                al.a("setted CrashHanldeCallback", new Object[0]);
            }
            if (buglyStrategy.getAppReportDelay() > 0) {
                long appReportDelay = buglyStrategy.getAppReportDelay();
                this.a = appReportDelay;
                al.a("setted delay: %d", Long.valueOf(appReportDelay));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static CrashModule getInstance() {
        CrashModule crashModule = e;
        crashModule.id = 1004;
        return crashModule;
    }

    @Override // com.tencent.bugly.proguard.o
    public String[] getTables() {
        return new String[]{"t_cr"};
    }

    public synchronized boolean hasInitialized() {
        return this.d;
    }

    @Override // com.tencent.bugly.proguard.o
    public synchronized void init(Context context, boolean z, BuglyStrategy buglyStrategy) {
        if (context != null) {
            try {
                if (!this.d) {
                    al.a("Initializing crash module.", new Object[0]);
                    u uVarA = u.a();
                    int i = c + 1;
                    c = i;
                    uVarA.a(i);
                    this.d = true;
                    CrashReport.setContext(context);
                    a(context, buglyStrategy);
                    at atVarA = at.a(context, z, this.b);
                    atVarA.t.a();
                    if (buglyStrategy != null) {
                        atVarA.B = buglyStrategy.getCallBackType();
                        atVarA.C = buglyStrategy.getCloseErrorCallback();
                        at.o = buglyStrategy.isUploadSpotCrash();
                        aa.a(context).T = buglyStrategy.isEnableRecordAnrMainStack();
                        boolean zIsEnableCatchAnrTrace = buglyStrategy.isEnableCatchAnrTrace();
                        NativeCrashHandler nativeCrashHandler = atVarA.u;
                        if (zIsEnableCatchAnrTrace) {
                            nativeCrashHandler.enableCatchAnrTrace();
                        } else {
                            nativeCrashHandler.disableCatchAnrTrace();
                        }
                    } else {
                        atVarA.u.enableCatchAnrTrace();
                    }
                    if (aa.b().e.equals(z.a(atVarA.c))) {
                        atVarA.u.removeEmptyNativeRecordFiles();
                    }
                    if (buglyStrategy == null || buglyStrategy.isEnableNativeCrashMonitor()) {
                        atVarA.e();
                    } else {
                        al.a("[crash] Closed native crash monitor!", new Object[0]);
                        atVarA.d();
                    }
                    if (buglyStrategy == null || buglyStrategy.isEnableANRCrashMonitor()) {
                        atVarA.f();
                    } else {
                        al.a("[crash] Closed ANR monitor!", new Object[0]);
                        atVarA.g();
                    }
                    if (buglyStrategy != null) {
                        at.e = buglyStrategy.isMerged();
                    }
                    atVarA.a(buglyStrategy != null ? buglyStrategy.getAppReportDelay() : 0L);
                    atVarA.u.checkUploadRecordCrash();
                    au.a(context);
                    aq aqVarA = aq.a();
                    aqVarA.a("android.net.conn.CONNECTIVITY_CHANGE");
                    aqVarA.a(context);
                    u uVarA2 = u.a();
                    int i2 = c - 1;
                    c = i2;
                    uVarA2.a(i2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tencent.bugly.proguard.o
    public void onServerStrategyChanged(StrategyBean strategyBean) {
        at atVarA;
        if (strategyBean == null || (atVarA = at.a()) == null) {
            return;
        }
        atVarA.t.a(strategyBean);
        atVarA.u.onStrategyChanged(strategyBean);
        atVarA.x.b();
    }
}

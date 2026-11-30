package com.tencent.bugly.proguard;

import android.content.Context;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class au {
    private static au a;
    private ac b;
    private aa c;
    private as d;
    private Context e;

    private au(Context context) {
        at atVarA = at.a();
        if (atVarA == null) {
            return;
        }
        this.b = ac.a();
        this.c = aa.a(context);
        this.d = atVarA.s;
        this.e = context;
        ak.a().a(new au$1(this));
    }

    public static /* synthetic */ void a(au auVar, Thread thread, int i, String str, String str2, String str3, Map map) {
        String str4;
        String str5;
        Thread threadCurrentThread = thread == null ? Thread.currentThread() : thread;
        if (i == 4) {
            str4 = "Unity";
        } else if (i == 5 || i == 6) {
            str4 = "Cocos";
        } else {
            if (i != 8) {
                al.d("[ExtraCrashManager] Unknown extra crash type: %d", Integer.valueOf(i));
                return;
            }
            str4 = "H5";
        }
        al.e("[ExtraCrashManager] %s Crash Happen", str4);
        try {
            if (!auVar.b.b()) {
                al.d("[ExtraCrashManager] There is no remote strategy, but still store it.", new Object[0]);
            }
            StrategyBean strategyBeanC = auVar.b.c();
            if (!strategyBeanC.f && auVar.b.b()) {
                al.e("[ExtraCrashManager] Crash report was closed by remote. Will not upload to Bugly , print local for helpful!", new Object[0]);
                as.a(str4, ap.a(), auVar.c.e, threadCurrentThread.getName(), str + "\n" + str2 + "\n" + str3, null);
                al.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                return;
            }
            if (i == 5 || i == 6) {
                if (!strategyBeanC.k) {
                    al.e("[ExtraCrashManager] %s report is disabled.", str4);
                    al.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                    return;
                }
            } else if (i == 8 && !strategyBeanC.l) {
                al.e("[ExtraCrashManager] %s report is disabled.", str4);
                al.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                return;
            }
            int i2 = i != 8 ? i : 5;
            CrashDetailBean crashDetailBean = new CrashDetailBean();
            crashDetailBean.C = ab.j();
            crashDetailBean.D = ab.f();
            crashDetailBean.E = ab.l();
            crashDetailBean.F = auVar.c.n();
            crashDetailBean.G = auVar.c.m();
            crashDetailBean.H = auVar.c.o();
            crashDetailBean.I = ab.b(auVar.e);
            crashDetailBean.J = ab.g();
            crashDetailBean.K = ab.h();
            crashDetailBean.b = i2;
            crashDetailBean.e = auVar.c.j();
            aa aaVar = auVar.c;
            crashDetailBean.f = aaVar.p;
            crashDetailBean.g = aaVar.t();
            crashDetailBean.m = auVar.c.g();
            crashDetailBean.n = String.valueOf(str);
            crashDetailBean.o = String.valueOf(str2);
            String str6 = "";
            if (str3 != null) {
                String[] strArrSplit = str3.split("\n");
                str6 = strArrSplit.length > 0 ? strArrSplit[0] : "";
                str5 = str3;
            } else {
                str5 = "";
            }
            crashDetailBean.p = str6;
            crashDetailBean.q = str5;
            crashDetailBean.r = System.currentTimeMillis();
            crashDetailBean.u = ap.c(crashDetailBean.q.getBytes());
            crashDetailBean.z = ap.a(auVar.c.R, at.h);
            crashDetailBean.A = auVar.c.e;
            crashDetailBean.B = threadCurrentThread.getName() + "(" + threadCurrentThread.getId() + ")";
            crashDetailBean.L = auVar.c.v();
            crashDetailBean.h = auVar.c.s();
            aa aaVar2 = auVar.c;
            crashDetailBean.Q = aaVar2.b;
            crashDetailBean.R = aaVar2.a();
            crashDetailBean.U = auVar.c.C();
            aa aaVar3 = auVar.c;
            crashDetailBean.V = aaVar3.y;
            crashDetailBean.W = aaVar3.w();
            crashDetailBean.X = auVar.c.B();
            crashDetailBean.y = ao.a();
            Map linkedHashMap = crashDetailBean.S;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                crashDetailBean.S = linkedHashMap;
            }
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            as.a(str4, ap.a(), auVar.c.e, threadCurrentThread.getName(), str + "\n" + str2 + "\n" + str3, crashDetailBean);
            if (!auVar.d.a(crashDetailBean, !at.a().C)) {
                auVar.d.b(crashDetailBean, false);
            }
            al.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
        } catch (Throwable th) {
            try {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
                al.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
            } catch (Throwable th2) {
                al.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                throw th2;
            }
        }
    }

    public static au a(Context context) {
        au auVar = a;
        if (auVar != null) {
            return auVar;
        }
        au auVar2 = new au(context);
        a = auVar2;
        return auVar2;
    }

    public static void a(Thread thread, int i, String str, String str2, String str3, Map<String, String> map) {
        ak.a().a(new au$2(thread, i, str, str2, str3, map));
    }

    public static /* synthetic */ void a(au auVar) {
        al.c("[ExtraCrashManager] Trying to notify Bugly agents.", new Object[0]);
        try {
            Class<?> cls = Class.forName("com.tencent.bugly.agent.GameAgent");
            auVar.c.getClass();
            ap.a(cls, "sdkPackageName", "com.tencent.bugly");
            al.c("[ExtraCrashManager] Bugly game agent has been notified.", new Object[0]);
        } catch (Throwable unused) {
            al.a("[ExtraCrashManager] no game agent", new Object[0]);
        }
    }

    public static /* synthetic */ au a() {
        return a;
    }
}

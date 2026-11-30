package com.tencent.bugly.proguard;

import android.app.ActivityManager;
import android.app.ActivityManager$ProcessErrorStateInfo;
import android.content.Context;
import android.os.FileObserver;
import android.os.Looper;
import android.text.TextUtils;
import com.iflytek.sparkchain.utils.Encrypter;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.anr.TraceFileHelper;
import com.tencent.bugly.crashreport.crash.anr.TraceFileHelper$a;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import io.netty.channel.internal.ChannelUtils;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ay {
    public static ay f;
    public final ActivityManager b;
    final aa c;
    final ak d;
    String e;
    private final Context g;
    private final ac h;
    private final as i;
    private FileObserver k;
    private bg m;
    private int n;
    public final AtomicBoolean a = new AtomicBoolean(false);
    private final Object j = new Object();
    private boolean l = true;
    private long o = 0;

    public ay(Context context, ac acVar, aa aaVar, ak akVar, as asVar) {
        Context contextA = ap.a(context);
        this.g = contextA;
        this.b = (ActivityManager) contextA.getSystemService("activity");
        if (ap.b(NativeCrashHandler.getDumpFilePath())) {
            this.e = context.getDir("bugly", 0).getAbsolutePath();
        } else {
            this.e = NativeCrashHandler.getDumpFilePath();
        }
        this.c = aaVar;
        this.d = akVar;
        this.h = acVar;
        this.i = asVar;
    }

    private synchronized void c() {
        if (e()) {
            al.d("start when started!", new Object[0]);
            return;
        }
        ay$1 ay_1 = new ay$1(this, "/data/anr/");
        this.k = ay_1;
        try {
            ay_1.startWatching();
            al.a("start anr monitor!", new Object[0]);
            this.d.a(new ay$2(this));
        } catch (Throwable th) {
            this.k = null;
            al.d("start anr monitor failed!", new Object[0]);
            if (al.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private synchronized void d() {
        if (!e()) {
            al.d("close when closed!", new Object[0]);
            return;
        }
        try {
            this.k.stopWatching();
            this.k = null;
            al.d("close anr monitor!", new Object[0]);
        } catch (Throwable th) {
            al.d("stop anr monitor failed!", new Object[0]);
            if (al.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private synchronized boolean e() {
        return this.k != null;
    }

    private synchronized boolean f() {
        return this.l;
    }

    private synchronized void g() {
        if (e()) {
            al.d("start when started!", new Object[0]);
            return;
        }
        if (TextUtils.isEmpty(this.e)) {
            return;
        }
        synchronized (this.j) {
            try {
                bg bgVar = this.m;
                if (bgVar == null || !bgVar.isAlive()) {
                    bg bgVar2 = new bg();
                    this.m = bgVar2;
                    boolean z = this.c.T;
                    bgVar2.b = z;
                    al.c("set record stack trace enable:".concat(String.valueOf(z)), new Object[0]);
                    bg bgVar3 = this.m;
                    StringBuilder sb = new StringBuilder("Bugly-ThreadMonitor");
                    int i = this.n;
                    this.n = i + 1;
                    sb.append(i);
                    bgVar3.setName(sb.toString());
                    this.m.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ay$3 ay_3 = new ay$3(this, this.e);
        this.k = ay_3;
        try {
            ay_3.startWatching();
            al.a("startWatchingPrivateAnrDir! dumFilePath is %s", this.e);
            this.d.a(new ay$4(this));
        } catch (Throwable th2) {
            this.k = null;
            al.d("startWatchingPrivateAnrDir failed!", new Object[0]);
            if (al.a(th2)) {
                return;
            }
            th2.printStackTrace();
        }
    }

    private synchronized void h() {
        if (!e()) {
            al.d("close when closed!", new Object[0]);
            return;
        }
        synchronized (this.j) {
            try {
                bg bgVar = this.m;
                if (bgVar != null) {
                    bgVar.a();
                    this.m = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        al.a("stopWatchingPrivateAnrDir", new Object[0]);
        try {
            this.k.stopWatching();
            this.k = null;
            al.d("close anr monitor!", new Object[0]);
        } catch (Throwable th2) {
            al.d("stop anr monitor failed!", new Object[0]);
            if (al.a(th2)) {
                return;
            }
            th2.printStackTrace();
        }
    }

    public final void a(long j, String str) {
        ActivityManager$ProcessErrorStateInfo activityManager$ProcessErrorStateInfoA;
        List<ba> listC;
        try {
            al.c("anr time:%s", Long.valueOf(j));
            synchronized (this.j) {
                try {
                    if (this.m != null) {
                        al.c("Disable record main stack trace.", new Object[0]);
                        this.m.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            String strA = ap.a(Looper.getMainLooper().getThread());
            Map<String, String> mapA = ap.a(this.c.S, at.h);
            if (this.c.a()) {
                boolean z = ab.o() || ab.p();
                al.c("isAnrCrashDevice:%s", Boolean.valueOf(z));
                activityManager$ProcessErrorStateInfoA = z ? az.a(this.b, 0L) : az.a(this.b, 21000L);
            }
            if (activityManager$ProcessErrorStateInfoA == null) {
                al.c("proc state is invisible or not my proc!", new Object[0]);
                a(false);
                return;
            }
            ax axVar = new ax();
            axVar.c = j;
            axVar.a = activityManager$ProcessErrorStateInfoA.processName;
            axVar.f = activityManager$ProcessErrorStateInfoA.shortMsg;
            axVar.e = activityManager$ProcessErrorStateInfoA.longMsg;
            axVar.b = mapA;
            axVar.g = strA;
            if (TextUtils.isEmpty(strA)) {
                axVar.g = "main stack is null , some error may be encountered.";
            }
            Long lValueOf = Long.valueOf(axVar.c);
            String str2 = axVar.d;
            String str3 = axVar.a;
            String str4 = axVar.g;
            String str5 = axVar.f;
            String str6 = axVar.e;
            Map<String, String> map = axVar.b;
            al.c("anr time:%d\ntrace file:%s\nproc:%s\nmain stack:%s\nshort msg:%s\nlong msg:%s\n threads:%d", lValueOf, str2, str3, str4, str5, str6, Integer.valueOf(map == null ? 0 : map.size()));
            al.a("found visible anr , start to upload!", new Object[0]);
            al.c("trace file:%s", str);
            if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                al.c("trace file is null or not exists, just ignore", new Object[0]);
            } else {
                File file = new File(this.e, "bugly_trace_" + j + ".txt");
                al.c("trace file exists", new Object[0]);
                if (str.startsWith("/data/anr/")) {
                    al.a("backup trace isOK:%s", Boolean.valueOf(a(str, file.getAbsolutePath(), axVar.a)));
                } else {
                    al.a("trace file rename :%s", Boolean.valueOf(new File(str).renameTo(file)));
                }
                synchronized (this.j) {
                    try {
                        bg bgVar = this.m;
                        listC = bgVar != null ? bgVar.a.c() : null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (listC != null) {
                    String strA2 = a(listC, j);
                    al.c("save main stack trace", new Object[0]);
                    am.a(file, strA2, 2147483647L, true);
                }
                axVar.d = file.getAbsolutePath();
            }
            CrashDetailBean crashDetailBeanA = a(axVar);
            at.a().a(crashDetailBeanA);
            if (crashDetailBeanA.a >= 0) {
                al.a("backup anr record success!", new Object[0]);
            } else {
                al.d("backup anr record fail!", new Object[0]);
            }
            as.a("ANR", ap.a(j), axVar.a, "main", axVar.g, crashDetailBeanA);
            if (!this.i.a(crashDetailBeanA, !ab.r())) {
                this.i.b(crashDetailBeanA, true);
            }
            this.i.a(crashDetailBeanA);
            synchronized (this.j) {
                try {
                    if (this.m != null) {
                        al.c("Finish anr process.", new Object[0]);
                        this.m.d();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            a(false);
        } catch (Throwable th4) {
            try {
                al.b(th4);
            } finally {
                a(false);
            }
        }
    }

    public final void b(boolean z) {
        d(z);
        boolean zF = f();
        ac acVarA = ac.a();
        if (acVarA != null) {
            zF = zF && acVarA.c().f;
        }
        if (zF != e()) {
            al.a("anr changed to %b", Boolean.valueOf(zF));
            c(zF);
        }
    }

    public final synchronized void b() {
        al.d("customer decides whether to open or close.", new Object[0]);
    }

    private synchronized void d(boolean z) {
        if (this.l != z) {
            al.a("user change anr %b", Boolean.valueOf(z));
            this.l = z;
        }
    }

    private synchronized void c(boolean z) {
        try {
            if (z) {
                g();
            } else {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized ay a() {
        return f;
    }

    private CrashDetailBean a(ax axVar) {
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        try {
            crashDetailBean.C = ab.j();
            crashDetailBean.D = ab.f();
            crashDetailBean.E = ab.l();
            crashDetailBean.F = this.c.n();
            crashDetailBean.G = this.c.m();
            crashDetailBean.H = this.c.o();
            crashDetailBean.I = ab.b(this.g);
            crashDetailBean.J = ab.g();
            crashDetailBean.K = ab.h();
            crashDetailBean.b = 3;
            crashDetailBean.e = this.c.j();
            aa aaVar = this.c;
            crashDetailBean.f = aaVar.p;
            crashDetailBean.g = aaVar.t();
            crashDetailBean.m = this.c.g();
            crashDetailBean.n = "ANR_EXCEPTION";
            crashDetailBean.o = axVar.f;
            crashDetailBean.q = axVar.g;
            HashMap map = new HashMap();
            crashDetailBean.T = map;
            map.put("BUGLY_CR_01", axVar.e);
            String str = crashDetailBean.q;
            int iIndexOf = str != null ? str.indexOf("\n") : -1;
            crashDetailBean.p = iIndexOf > 0 ? crashDetailBean.q.substring(0, iIndexOf) : "GET_FAIL";
            crashDetailBean.r = axVar.c;
            String str2 = crashDetailBean.q;
            if (str2 != null) {
                crashDetailBean.u = ap.c(str2.getBytes());
            }
            crashDetailBean.z = axVar.b;
            crashDetailBean.A = axVar.a;
            crashDetailBean.B = "main(1)";
            crashDetailBean.L = this.c.v();
            crashDetailBean.h = this.c.s();
            crashDetailBean.i = this.c.D();
            crashDetailBean.v = axVar.d;
            aa aaVar2 = this.c;
            crashDetailBean.P = aaVar2.v;
            crashDetailBean.Q = aaVar2.b;
            crashDetailBean.R = aaVar2.a();
            crashDetailBean.U = this.c.C();
            aa aaVar3 = this.c;
            crashDetailBean.V = aaVar3.y;
            crashDetailBean.W = aaVar3.w();
            crashDetailBean.X = this.c.B();
            crashDetailBean.y = ao.a();
            return crashDetailBean;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return crashDetailBean;
        }
    }

    private static boolean a(String str, String str2, String str3) throws Throwable {
        Map<String, String[]> map;
        TraceFileHelper$a targetDumpInfo = TraceFileHelper.readTargetDumpInfo(str3, str, true);
        if (targetDumpInfo != null && (map = targetDumpInfo.d) != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder(Encrypter.BUFFER_SIZE);
            String[] strArr = targetDumpInfo.d.get("main");
            if (strArr != null && strArr.length >= 3) {
                sb.append("\"main\" tid=");
                sb.append(strArr[2]);
                sb.append(" :\n");
                sb.append(strArr[0]);
                sb.append("\n");
                sb.append(strArr[1]);
                sb.append("\n\n");
            }
            for (Map$Entry<String, String[]> map$Entry : targetDumpInfo.d.entrySet()) {
                if (!map$Entry.getKey().equals("main") && map$Entry.getValue() != null && map$Entry.getValue().length >= 3) {
                    sb.append("\"");
                    sb.append(map$Entry.getKey());
                    sb.append("\" tid=");
                    sb.append(map$Entry.getValue()[2]);
                    sb.append(" :\n");
                    sb.append(map$Entry.getValue()[0]);
                    sb.append("\n");
                    sb.append(map$Entry.getValue()[1]);
                    sb.append("\n\n");
                }
            }
            return am.a(str2, sb.toString(), sb.length() * 2);
        }
        al.e("not found trace dump for %s", str3);
        return false;
    }

    private static String a(List<ba> list, long j) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder(ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD);
            sb.append("\n>>>>> 以下为anr过程中主线程堆栈记录，可根据堆栈出现次数推测在该堆栈阻塞的时间，出现次数越多对anr贡献越大，越可能是造成anr的原因 >>>>>\n\n>>>>> Thread Stack Traces Records Start >>>>>\n");
            for (int i = 0; i < list.size(); i++) {
                ba baVar = list.get(i);
                sb.append("Thread name:");
                sb.append(baVar.a);
                sb.append("\n");
                long j2 = baVar.b - j;
                String str = j2 <= 0 ? "before " : "after ";
                sb.append("Got ");
                sb.append(str);
                sb.append("anr:");
                sb.append(Math.abs(j2));
                sb.append("ms\n");
                sb.append(baVar.c);
                sb.append("\n");
                if (sb.length() * 2 >= 101376) {
                    break;
                }
            }
            sb.append("\n<<<<< Thread Stack Traces Records End <<<<<\n");
            return sb.toString();
        }
        return "main thread stack not enable";
    }

    public final boolean a(boolean z) {
        boolean zCompareAndSet = this.a.compareAndSet(!z, z);
        al.c("tryChangeAnrState to %s, success:%s", Boolean.valueOf(z), Boolean.valueOf(zCompareAndSet));
        return zCompareAndSet;
    }

    public static /* synthetic */ void a(ay ayVar, long j, String str) {
        ayVar.a(j, str);
    }

    public final boolean a(long j) {
        if (Math.abs(j - this.o) < 10000) {
            al.d("should not process ANR too Fre in %dms", 10000);
            return true;
        }
        this.o = j;
        return false;
    }

    public static /* synthetic */ void a(ay ayVar) {
        long jCurrentTimeMillis = (at.j + System.currentTimeMillis()) - ap.b();
        am.a(ayVar.e, "bugly_trace_", ".txt", jCurrentTimeMillis);
        am.a(ayVar.e, "manual_bugly_trace_", ".txt", jCurrentTimeMillis);
        am.a(ayVar.e, "main_stack_record_", ".txt", jCurrentTimeMillis);
        am.a(ayVar.e, "main_stack_record_", ".txt.merged", jCurrentTimeMillis);
    }
}

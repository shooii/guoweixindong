package com.tencent.bugly.proguard;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo$CountryCodeSource;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bd implements NativeExceptionHandler {
    private final Context a;
    private final as b;
    private final aa c;
    private final ac d;

    public bd(Context context, aa aaVar, as asVar, ac acVar) {
        this.a = context;
        this.b = asVar;
        this.c = aaVar;
        this.d = acVar;
    }

    private static Map<String, String> a(String[] strArr) {
        HashMap map = new HashMap(strArr == null ? 1 : strArr.length);
        if (strArr == null) {
            al.c("not found extraMsg", new Object[0]);
            return map;
        }
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            if (str != null) {
                al.a("Extra message[%d]: %s", Integer.valueOf(i), str);
                String[] strArrSplit = str.split(ContainerUtils.KEY_VALUE_DELIMITER);
                if (strArrSplit.length == 2) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                } else {
                    al.d("bad extraMsg %s", str);
                }
            }
        }
        return map;
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final boolean getAndUpdateAnrState() {
        if (ay.a() == null) {
            return false;
        }
        ay ayVarA = ay.a();
        if (ayVarA.a.get()) {
            al.c("anr is processing, return", new Object[0]);
            return false;
        }
        ActivityManager activityManager = ayVarA.b;
        if (!aa.i()) {
            al.c("not allow collect anr process info, anr monitor is disabled", new Object[0]);
        } else if (!z.a(activityManager) && az.a(activityManager, 0L) != null) {
            if (ayVarA.a(System.currentTimeMillis())) {
                return false;
            }
            return ayVarA.a(true);
        }
        al.c("proc is not in anr, wait next check", new Object[0]);
        return false;
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final void handleNativeException(int i, int i2, long j, long j2, String str, String str2, String str3, String str4, int i3, String str5, int i4, int i5, int i6, String str6, String str7) {
        al.a("Native Crash Happen v1", new Object[0]);
        handleNativeException2(i, i2, j, j2, str, str2, str3, str4, i3, str5, i4, i5, i6, str6, str7, null);
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final void handleNativeException2(int i, int i2, long j, long j2, String str, String str2, String str3, String str4, int i3, String str5, int i4, int i5, int i6, String str6, String str7, String[] strArr) {
        String str8;
        String string;
        boolean z;
        String str9;
        al.a("Native Crash Happen v2", new Object[0]);
        if (i3 > 0) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("(");
                str8 = str5;
                sb.append(str8);
                sb.append(")");
                string = sb.toString();
            } catch (Throwable th) {
                if (al.a(th)) {
                    return;
                }
                th.printStackTrace();
                return;
            }
        } else {
            string = str;
            str8 = str5;
        }
        String strA = be.a(str3);
        Map<String, String> mapA = a(strArr);
        String str10 = mapA.get("HasPendingException");
        if (str10 == null || !str10.equals("true")) {
            z = false;
        } else {
            al.a("Native crash happened with a Java pending exception.", new Object[0]);
            z = true;
        }
        aa aaVar = this.c;
        String str11 = mapA.get("ExceptionProcessName");
        if (str11 == null || str11.length() == 0) {
            str11 = aaVar.e;
        } else {
            al.c("Name of crash process: %s", str11);
        }
        String str12 = mapA.get("ExceptionThreadName");
        al.c("crash thread name:%s tid:%s", str12, Integer.valueOf(i2));
        if (TextUtils.isEmpty(str12)) {
            str9 = Thread.currentThread().getName() + "(" + i2 + ")";
        } else {
            str9 = str12 + "(" + i2 + ")";
        }
        long j3 = (j * 1000) + (j2 / 1000);
        String str13 = mapA.get("SysLogPath");
        String str14 = mapA.get("JniLogPath");
        if (!this.d.b()) {
            al.d("no remote but still store!", new Object[0]);
        }
        if (!this.d.c().f && this.d.b()) {
            al.e("crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
            as.a("NATIVE_CRASH", ap.a(), str11, str9, string + "\n" + str2 + "\n" + strA, null);
            ap.c(str4);
            return;
        }
        if (i3 > 0) {
            str8 = "KERNEL";
        }
        String str15 = str8;
        String strA2 = GrsBaseInfo$CountryCodeSource.UNKNOWN;
        if (i3 <= 0) {
            if (i4 > 0) {
                strA2 = z.a(i4);
            }
            if (!strA2.equals(String.valueOf(i4))) {
                strA2 = strA2 + "(" + i4 + ")";
            }
        }
        String str16 = str9;
        String str17 = str11;
        CrashDetailBean crashDetailBeanPackageCrashDatas = packageCrashDatas(str17, str16, j3, string, str2, strA, str15, strA2, str4, str13, str14, str7, null, null, true, z);
        if (crashDetailBeanPackageCrashDatas == null) {
            al.e("pkg crash datas fail!", new Object[0]);
            return;
        }
        as.a("NATIVE_CRASH", ap.a(), str17, str16, string + "\n" + str2 + "\n" + strA, crashDetailBeanPackageCrashDatas);
        as asVar = this.b;
        if (asVar == null) {
            al.d("crashHandler is null. Won't upload native crash.", new Object[0]);
            return;
        }
        boolean zA = asVar.a(crashDetailBeanPackageCrashDatas, true);
        be.a(true, NativeCrashHandler.getInstance() != null ? NativeCrashHandler.getDumpFilePath() : null);
        if (!zA) {
            this.b.b(crashDetailBeanPackageCrashDatas, true);
        }
        this.b.a(crashDetailBeanPackageCrashDatas);
        at.a().t.b();
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final CrashDetailBean packageCrashDatas(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, byte[] bArr, Map<String, String> map, boolean z, boolean z2) {
        int i;
        String str12;
        int iIndexOf;
        boolean zI = at.a().i();
        if (zI) {
            al.e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!", new Object[0]);
        }
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        crashDetailBean.b = 1;
        crashDetailBean.e = this.c.j();
        aa aaVar = this.c;
        crashDetailBean.f = aaVar.p;
        crashDetailBean.g = aaVar.t();
        crashDetailBean.m = this.c.g();
        crashDetailBean.n = str3;
        crashDetailBean.o = zI ? " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]" : "";
        crashDetailBean.p = str4;
        String str13 = str5 != null ? str5 : "";
        crashDetailBean.q = str13;
        crashDetailBean.r = j;
        crashDetailBean.u = ap.c(str13.getBytes());
        crashDetailBean.A = str;
        crashDetailBean.B = str2;
        crashDetailBean.L = this.c.v();
        crashDetailBean.h = this.c.s();
        crashDetailBean.i = this.c.D();
        crashDetailBean.v = str8;
        String dumpFilePath = NativeCrashHandler.getInstance() != null ? NativeCrashHandler.getDumpFilePath() : null;
        String strA = be.a(dumpFilePath, str8);
        if (!ap.b(strA)) {
            crashDetailBean.Z = strA;
        }
        crashDetailBean.aa = be.b(dumpFilePath);
        crashDetailBean.w = be.a(str9, at.f, at.k, at.p);
        crashDetailBean.x = be.a(str10, at.f, null, true);
        crashDetailBean.N = str7;
        crashDetailBean.O = str6;
        crashDetailBean.P = str11;
        crashDetailBean.F = this.c.n();
        crashDetailBean.G = this.c.m();
        crashDetailBean.H = this.c.o();
        crashDetailBean.I = ab.b(this.a);
        crashDetailBean.J = ab.g();
        crashDetailBean.K = ab.h();
        if (!z) {
            crashDetailBean.C = -1L;
            crashDetailBean.D = -1L;
            crashDetailBean.E = -1L;
            if (crashDetailBean.w == null) {
                crashDetailBean.w = "This crash occurred at last process! Log is miss, when get an terrible ABRT Native Exception etc.";
            }
            crashDetailBean.Q = -1L;
            crashDetailBean.U = -1;
            crashDetailBean.V = -1;
            crashDetailBean.W = map;
            crashDetailBean.X = this.c.B();
            crashDetailBean.z = null;
            if (str == null) {
                crashDetailBean.A = "unknown(record)";
            }
            if (bArr != null) {
                crashDetailBean.y = bArr;
            }
            return crashDetailBean;
        }
        crashDetailBean.C = ab.j();
        crashDetailBean.D = ab.f();
        crashDetailBean.E = ab.l();
        crashDetailBean.y = ao.a();
        aa aaVar2 = this.c;
        crashDetailBean.Q = aaVar2.b;
        crashDetailBean.R = aaVar2.a();
        crashDetailBean.z = ap.a(this.c.R, at.h);
        int iIndexOf2 = crashDetailBean.q.indexOf("java:\n");
        if (iIndexOf2 > 0 && (i = iIndexOf2 + 6) < crashDetailBean.q.length()) {
            String str14 = crashDetailBean.q;
            String strSubstring = str14.substring(i, str14.length() - 1);
            if (strSubstring.length() > 0 && crashDetailBean.z.containsKey(crashDetailBean.B) && (iIndexOf = (str12 = crashDetailBean.z.get(crashDetailBean.B)).indexOf(strSubstring)) > 0) {
                String strSubstring2 = str12.substring(iIndexOf);
                crashDetailBean.z.put(crashDetailBean.B, strSubstring2);
                crashDetailBean.q = crashDetailBean.q.substring(0, i);
                crashDetailBean.q += strSubstring2;
            }
        }
        if (str == null) {
            crashDetailBean.A = this.c.e;
        }
        crashDetailBean.U = this.c.C();
        aa aaVar3 = this.c;
        crashDetailBean.V = aaVar3.y;
        crashDetailBean.W = aaVar3.w();
        crashDetailBean.X = this.c.B();
        return crashDetailBean;
    }
}

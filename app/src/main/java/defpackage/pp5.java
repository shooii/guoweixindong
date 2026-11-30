package defpackage;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pp5 {
    public static pp5 j = null;
    public static int k = 1;
    public static int l = 2;
    public Context g;
    public String h;
    public long a = 0;
    public boolean b = false;
    public ArrayList c = new ArrayList();
    public vo5 d = new vo5();
    public vo5 e = new vo5();
    public long f = 120000;
    public boolean i = false;

    public pp5(Context context) {
        this.g = context;
    }

    public static /* synthetic */ long a(pp5 pp5Var, long j2) {
        pp5Var.f = j2;
        return j2;
    }

    public static /* synthetic */ Context b(pp5 pp5Var) {
        return pp5Var.g;
    }

    public static /* synthetic */ vo5 c(pp5 pp5Var, int i) {
        return pp5Var.j(i);
    }

    public static synchronized pp5 d(Context context) {
        pp5 pp5Var;
        pp5Var = j;
        if (pp5Var == null) {
            pp5Var = new pp5(context);
            j = pp5Var;
        }
        return pp5Var;
    }

    public static /* synthetic */ boolean h(String[] strArr, String[] strArr2) {
        return m(strArr, strArr2);
    }

    public static /* synthetic */ String[] i(JSONArray jSONArray, int i) {
        return n(jSONArray, i);
    }

    public static /* synthetic */ void k(pp5 pp5Var, int i) {
        pp5Var.r(i);
    }

    public static boolean m(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0 || strArr2 == null || strArr2.length == 0 || strArr.length != strArr2.length) {
            return false;
        }
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (!strArr[i].equals(strArr2[i])) {
                return false;
            }
        }
        return true;
    }

    public static String[] n(JSONArray jSONArray, int i) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new String[0];
        }
        int length = jSONArray.length();
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String string = jSONArray.getString(i2);
            if (!TextUtils.isEmpty(string)) {
                if (i == l) {
                    string = "[" + string + "]";
                }
                strArr[i2] = string;
            }
        }
        return strArr;
    }

    public static String o(int i) {
        return i == l ? "last_ip_6" : "last_ip_4";
    }

    public final String e(sp5 sp5Var, int i) {
        try {
            if (wp5.H() && sp5Var != null) {
                String strJ = sp5Var.j();
                String host = new URL(strJ).getHost();
                if (!"http://abroad.apilocate.amap.com/mobile/binary".equals(strJ) && !"abroad.apilocate.amap.com".equals(host)) {
                    String str = "apilocate.amap.com".equalsIgnoreCase(host) ? "httpdns.apilocate.amap.com" : host;
                    if (!uq5.S(str)) {
                        return null;
                    }
                    String strQ = q(i);
                    if (!TextUtils.isEmpty(strQ)) {
                        sp5Var.c0(strJ.replace(host, strQ));
                        sp5Var.b().put("host", str);
                        sp5Var.d0(str);
                        sp5Var.i(i == l);
                        return strQ;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public final void f(int i) {
        if (j(i).j()) {
            p(i);
            return;
        }
        this.c.add(j(i).e());
        p(i);
        l(true, i);
    }

    public final void g(boolean z, int i) {
        j(i).g(z);
        if (z) {
            String strH = j(i).h();
            String strE = j(i).e();
            if (TextUtils.isEmpty(strE) || strE.equals(strH)) {
                return;
            }
            SharedPreferences$Editor sharedPreferences$EditorC = eq5.c(this.g, "cbG9jaXA");
            eq5.j(sharedPreferences$EditorC, o(i), strE);
            eq5.f(sharedPreferences$EditorC);
        }
    }

    public final vo5 j(int i) {
        return i == l ? this.e : this.d;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001a A[Catch: all -> 0x000f, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:12:0x0012, B:14:0x001a, B:23:0x0034, B:25:0x004e, B:26:0x0083), top: B:31:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0028 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:19:0x002a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0032 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:25:0x004e A[Catch: all -> 0x000f, LOOP:0: B:24:0x004c->B:25:0x004e, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:12:0x0012, B:14:0x001a, B:23:0x0034, B:25:0x004e, B:26:0x0083), top: B:31:0x0003 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x0028, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x0032, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x004e, please report this as an issue */
    public final synchronized void l(boolean z, int i) {
        StackTraceElement[] stackTrace;
        StringBuffer stringBuffer;
        int i2;
        long jCurrentTimeMillis;
        long j2;
        if (z) {
            if (this.a != 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
                j2 = this.a;
                if (jCurrentTimeMillis - j2 < this.f) {
                    return;
                }
                if (jCurrentTimeMillis - j2 < 60000) {
                    return;
                }
            }
            this.a = System.currentTimeMillis();
            this.i = true;
            stackTrace = Thread.currentThread().getStackTrace();
            stringBuffer = new StringBuffer();
            for (StackTraceElement stackTraceElement : stackTrace) {
                stringBuffer.append(stackTraceElement.getClassName() + "(" + stackTraceElement.getMethodName() + ":" + stackTraceElement.getLineNumber() + "),");
            }
            jm5.f().d(new pp5$a(this, i));
            return;
        }
        if (!wp5.G() && this.i) {
            return;
        }
        if (this.a != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
            j2 = this.a;
            if (jCurrentTimeMillis - j2 < this.f) {
                return;
            }
            if (jCurrentTimeMillis - j2 < 60000) {
                return;
            }
        }
        this.a = System.currentTimeMillis();
        this.i = true;
        stackTrace = Thread.currentThread().getStackTrace();
        stringBuffer = new StringBuffer();
        while (i2 < r1) {
            stringBuffer.append(stackTraceElement.getClassName() + "(" + stackTraceElement.getMethodName() + ":" + stackTraceElement.getLineNumber() + "),");
        }
        jm5.f().d(new pp5$a(this, i));
        return;
        throw th;
    }

    public final void p(int i) {
        if (j(i).i()) {
            SharedPreferences$Editor sharedPreferences$EditorC = eq5.c(this.g, "cbG9jaXA");
            eq5.g(sharedPreferences$EditorC, o(i));
            eq5.f(sharedPreferences$EditorC);
            j(i).b(false);
        }
    }

    public final String q(int i) {
        String str;
        int i2 = 0;
        l(false, i);
        String[] strArrD = j(i).d();
        if (strArrD == null || strArrD.length <= 0) {
            s(i);
            return j(i).e();
        }
        int length = strArrD.length;
        while (true) {
            if (i2 >= length) {
                str = null;
                break;
            }
            str = strArrD[i2];
            if (!this.c.contains(str)) {
                break;
            }
            i2++;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        j(i).a(str);
        return str;
    }

    public final void r(int i) {
        if (j(i).d() == null || j(i).d().length <= 0) {
            return;
        }
        String str = j(i).d()[0];
        if (str.equals(this.h) || this.c.contains(str)) {
            return;
        }
        this.h = str;
        SharedPreferences$Editor sharedPreferences$EditorC = eq5.c(this.g, "cbG9jaXA");
        eq5.j(sharedPreferences$EditorC, o(i), str);
        eq5.f(sharedPreferences$EditorC);
    }

    public final void s(int i) {
        String strE = eq5.e(this.g, "cbG9jaXA", o(i), null);
        if (TextUtils.isEmpty(strE) || this.c.contains(strE)) {
            return;
        }
        j(i).a(strE);
        j(i).f(strE);
        j(i).b(true);
    }
}

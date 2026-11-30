package cn.jiguang.al;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.ad.g;
import cn.jiguang.ad.h;
import cn.jiguang.ap.i;
import cn.jiguang.av.x;
import cn.jiguang.internal.JConstants;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.w.f;
import cn.jpush.android.service.WakedResultReceiver;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    public static long a = 314572800;
    public static long b = 7000;
    public static long c = 104857600;
    public static long d = 3000;
    public static String e = "sync_net_monitor";
    private JSONObject f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;
    private Context m;
    private Boolean n;
    private long o;
    private long p;
    private long q;

    private c() {
        this.p = 0L;
        this.q = 3000L;
        this.m = cn.jiguang.av.c.a();
        a(false);
    }

    private String c(String str) {
        if (str.contains("wi/cjc4sa")) {
            return WakedResultReceiver.CONTEXT_KEY;
        }
        if (str.contains("wi/d8n3hj")) {
            return WakedResultReceiver.WAKE_TYPE_KEY;
        }
        if (str.contains("v1/status")) {
            return "3";
        }
        if (str.contains("tsis")) {
            return "4";
        }
        if (str.contains("ali-stats")) {
            return "6";
        }
        if (str.contains("gd-stats")) {
            return "7";
        }
        if (str.contains("stats")) {
            return "5";
        }
        if (str.contains("v1/version-check")) {
            return "8";
        }
        if (str.contains("wi/plp8j0k")) {
            return "9";
        }
        if (str.contains("wi/spoml")) {
            return "10";
        }
        if (str.contains("qiniup")) {
            return "11";
        }
        if (str.contains("1/getEvent")) {
            return "12";
        }
        if (str.contains("1/setUserInfo")) {
            return "13";
        }
        if (str.contains("1/setChannel")) {
            return "14";
        }
        if (str.contains("1/updateUserProperties")) {
            return "15";
        }
        if (str.contains("1/switcUserProperties")) {
            return "16";
        }
        if (str.contains("v1/user")) {
            return "17";
        }
        if (str.contains("wi/qj18op")) {
            return "18";
        }
        if (str.contains("wi/op8jdu")) {
            return "19";
        }
        if (str.contains("v1/reqtime")) {
            return "20";
        }
        if (str.contains("appgwc/status")) {
            return "21";
        }
        if (str.contains("appawake/status")) {
            return "22";
        }
        if (str.contains("jx/6ae71c")) {
            return "23";
        }
        if (str.contains("wi/swelbv")) {
            return "24";
        }
        if (str.contains("wi/ysdiox")) {
            return "25";
        }
        return str.startsWith("http") ? "1000" : str;
    }

    private void d() {
        cn.jiguang.au.d.a("FUTURE_TASK", new c$1(this));
    }

    private JSONObject e() {
        try {
            JSONObject jSONObject = this.f;
            if (jSONObject != null) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(a(this.m, false));
            this.f = jSONObject2;
            return jSONObject2;
        } catch (Throwable unused) {
            return null;
        }
    }

    private JSONObject f() {
        try {
            return new JSONObject(a(this.m, true));
        } catch (Throwable unused) {
            return null;
        }
    }

    private void g() {
        if (this.i > b || this.h + this.g > a) {
            StringBuilder sb = new StringBuilder("check business count is more than COUNT= ");
            sb.append(this.i > b);
            f.i("NetDataMonitorManager", sb.toString());
            StringBuilder sb2 = new StringBuilder("check business data length is more than NET_LENGTH_THRESHOLD= ");
            sb2.append(this.h + this.g > a);
            f.i("NetDataMonitorManager", sb2.toString());
            c();
            h.a().a(this.m);
        }
        if (this.l > d || this.k + this.j > c) {
            StringBuilder sb3 = new StringBuilder("check conn count is more than CONN_COUNT= ");
            sb3.append(this.l > d);
            f.i("NetDataMonitorManager", sb3.toString());
            StringBuilder sb4 = new StringBuilder("check conn data length is more than NET_CONN_LENGTH_THRESHOLD= ");
            sb4.append(this.k + this.j > c);
            f.i("NetDataMonitorManager", sb4.toString());
            c();
            g.a().a(this.m, "tcp_a23", (Bundle) null);
        }
    }

    private synchronized void h() {
        long jLongValue = ((Long) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.C())).longValue();
        long j = this.o;
        if (j > 0) {
            jLongValue = j;
        }
        long jA = x.a();
        if (jLongValue == 0 || jLongValue != jA) {
            f.i("NetDataMonitorManager", "checkCurrentDayTime saveCurrentDayTime " + jLongValue);
            f.i("NetDataMonitorManager", "checkCurrentDayTime currentDayTime " + jA);
            f.i("NetDataMonitorManager", "recover all data");
            this.i = 0L;
            this.g = 0L;
            this.h = 0L;
            this.l = 0L;
            this.j = 0L;
            this.k = 0L;
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.C().a(Long.valueOf(jA))});
            this.o = jA;
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.x().a(Long.valueOf(this.i))});
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.y().a(Long.valueOf(this.h))});
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.w().a(Long.valueOf(this.g))});
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.A().a(Long.valueOf(this.l))});
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.B().a(Long.valueOf(this.k))});
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.z().a(Long.valueOf(this.j))});
            this.f = null;
            this.f = e();
        }
    }

    public void a(boolean z) {
        if (((Boolean) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.r())).booleanValue()) {
            if (z || this.n == null) {
                this.n = Boolean.TRUE;
                long jLongValue = ((Long) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.s())).longValue();
                if (jLongValue > 0) {
                    b = jLongValue;
                }
                long jLongValue2 = ((Long) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.t())).longValue();
                if (jLongValue2 > 0) {
                    a = jLongValue2;
                }
                long jLongValue3 = ((Long) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.u())).longValue();
                if (jLongValue3 > 0) {
                    d = jLongValue3;
                }
                long jLongValue4 = ((Long) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.v())).longValue();
                if (jLongValue4 > 0) {
                    c = jLongValue4;
                }
                f.c("NetDataMonitorManager", "use count=" + b + " net threshold=" + a);
                f.c("NetDataMonitorManager", "use conn count=" + d + " net conn threshold=" + c);
                this.i = ((Long) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.x())).longValue();
                this.g = ((Long) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.w())).longValue();
                this.h = ((Long) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.y())).longValue();
                this.l = ((Long) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.A())).longValue();
                this.j = ((Long) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.z())).longValue();
                this.k = ((Long) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.B())).longValue();
                f.c("NetDataMonitorManager", "init first mAllCount=" + this.i + " mAllReqLength=" + this.g + " mAllResLength=" + this.h);
                f.c("NetDataMonitorManager", "init first conn mAllCount=" + this.l + " mAllReqLength=" + this.j + " mAllResLength=" + this.k);
                h();
                c();
            }
        }
    }

    public void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            f.i("NetDataMonitorManager", "syncMessage json=" + jSONObject);
            long jOptLong = jSONObject.optLong("count");
            if (jOptLong > 0) {
                this.i = jOptLong;
            }
            long jOptLong2 = jSONObject.optLong("res_l");
            if (jOptLong2 > 0) {
                this.h = jOptLong2;
            }
            long jOptLong3 = jSONObject.optLong("req_l");
            if (jOptLong > 0) {
                this.g = jOptLong3;
            }
            long jOptLong4 = jSONObject.optLong("count_th");
            if (jOptLong4 > 0) {
                b = jOptLong4;
            }
            long jOptLong5 = jSONObject.optLong("l_th");
            if (jOptLong5 > 0) {
                a = jOptLong5;
            }
            long jOptLong6 = jSONObject.optLong("conn_count");
            if (jOptLong6 > 0) {
                this.l = jOptLong6;
            }
            long jOptLong7 = jSONObject.optLong("conn_res_l");
            if (jOptLong7 > 0) {
                this.k = jOptLong7;
            }
            long jOptLong8 = jSONObject.optLong("conn_req_l");
            if (jOptLong8 > 0) {
                this.j = jOptLong8;
            }
            long jOptLong9 = jSONObject.optLong("conn_count_th");
            if (jOptLong9 > 0) {
                d = jOptLong9;
            }
            long jOptLong10 = jSONObject.optLong("conn_length_th");
            if (jOptLong10 > 0) {
                c = jOptLong10;
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ JSONObject d(c cVar) {
        return cVar.f;
    }

    public /* synthetic */ c(c$1 c_1) {
        this();
    }

    public void b() {
        long jLongValue = ((Long) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.e())).longValue();
        if (0 == jLongValue) {
            jLongValue = System.currentTimeMillis();
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.e().a(Long.valueOf(jLongValue))});
        }
        f.c("NetDataMonitorManager", "lastReportTime " + jLongValue + " BuildConfig.INTERNAL_USE=false");
        long jCurrentTimeMillis = System.currentTimeMillis();
        f.c("NetDataMonitorManager", " currentTimestamp " + jCurrentTimeMillis);
        if (jCurrentTimeMillis - jLongValue < JConstants.DAY) {
            f.c("NetDataMonitorManager", "it not business time, interval: 86400000");
        } else {
            f.c("NetDataMonitorManager", "need to  report");
            d();
        }
    }

    public static /* synthetic */ Context b(c cVar) {
        return cVar.m;
    }

    public void b(String str, String str2, long j) {
        i iVar = new i(this.m);
        iVar.a(str);
        iVar.b(str2);
        iVar.b(j);
        iVar.c(1L);
        a(iVar);
    }

    public boolean b(Context context) {
        String str;
        int i;
        if (!((Boolean) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.r())).booleanValue()) {
            return true;
        }
        h();
        if (this.l > d) {
            str = "conn count is more than count: " + d + ",so sdk limit";
            f.i("NetDataMonitorManager", str);
            i = 1409;
        } else {
            if (this.k + this.j <= c) {
                return true;
            }
            str = "conn data length is more than data threshold: " + c + ",so sdk limit";
            f.i("NetDataMonitorManager", str);
            i = 1410;
        }
        cn.jiguang.ab.c$a.a(context, i, str);
        return false;
    }

    public static /* synthetic */ JSONObject c(c cVar) {
        return cVar.e();
    }

    public void c() {
        try {
            if (this.m.getPackageName().equals(cn.jiguang.av.a.a(this.m))) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("count", this.i);
            jSONObject.put("res_l", this.h);
            jSONObject.put("req_l", this.g);
            jSONObject.put("count_th", b);
            jSONObject.put("l_th", a);
            jSONObject.put("conn_count", this.l);
            jSONObject.put("conn_res_l", this.k);
            jSONObject.put("conn_req_l", this.j);
            jSONObject.put("conn_count_th", d);
            jSONObject.put("conn_length_th", c);
            f.i("NetDataMonitorManager", "sendMessageToMain json=" + jSONObject);
            cn.jiguang.av.a.b(this.m, e, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    public void c(String str, String str2, long j) {
        i iVar = new i(this.m);
        iVar.a(str);
        iVar.b(str2);
        iVar.a(j);
        a(iVar);
    }

    public static c a() {
        return c$a.a();
    }

    private String a(Context context, boolean z) {
        try {
            Calendar calendar = Calendar.getInstance();
            if (z) {
                calendar.add(5, -1);
            }
            String str = new SimpleDateFormat("yyyyMMdd").format(calendar.getTime());
            return cn.jiguang.av.i.c(new File(new File(context.getFilesDir() + "/nes"), str + ".l"));
        } catch (Throwable th) {
            f.i("NetDataMonitorManager", "read Throwable " + th);
            return "";
        }
    }

    public static /* synthetic */ JSONObject a(c cVar) {
        return cVar.f();
    }

    public static /* synthetic */ JSONObject a(c cVar, JSONObject jSONObject) {
        cVar.f = jSONObject;
        return jSONObject;
    }

    private void a(long j, long j2, long j3, String str) {
        StringBuilder sb;
        long j4;
        h();
        boolean z = System.currentTimeMillis() - this.p >= this.q;
        if (TextUtils.isEmpty(str) || !str.contains("conn")) {
            this.i += j3;
            this.h += j2;
            this.g += j;
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.x().a(Long.valueOf(this.i))});
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.y().a(Long.valueOf(this.h))});
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.w().a(Long.valueOf(this.g))});
            if (!z) {
                return;
            }
            f.i("NetDataMonitorManager", "current data mAllReqLength, " + this.g);
            f.i("NetDataMonitorManager", "current data mAllResLength, " + this.h);
            sb = new StringBuilder("current  mAllCount, ");
            j4 = this.i;
        } else {
            this.l += j3;
            this.j += j;
            this.k += j2;
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.A().a(Long.valueOf(this.l))});
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.B().a(Long.valueOf(this.k))});
            cn.jiguang.e.b.a(this.m, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.z().a(Long.valueOf(this.j))});
            if (!z) {
                return;
            }
            f.i("NetDataMonitorManager", "current conn data mAllReqLength, " + this.j);
            f.i("NetDataMonitorManager", "current conn data mAllResLength, " + this.k);
            sb = new StringBuilder("current conn mAllCount, ");
            j4 = this.l;
        }
        sb.append(j4);
        f.i("NetDataMonitorManager", sb.toString());
        this.p = System.currentTimeMillis();
        g();
    }

    private void a(Context context, JSONObject jSONObject) {
        try {
            File file = new File(context.getFilesDir() + "/nes");
            if (!file.exists()) {
                file.mkdirs();
            }
            String str = new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime());
            File file2 = new File(file, str + ".l");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            cn.jiguang.av.i.b(file2, jSONObject != null ? jSONObject.toString() : "");
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length <= 15) {
                return;
            }
            for (File file3 : fileArrListFiles) {
                if (a(str, file3.getName()) > 15) {
                    cn.jiguang.av.i.b(file3);
                }
            }
        } catch (IOException unused) {
        }
    }

    public void a(Bundle bundle) {
        try {
            String string = bundle.getString("url");
            long j = bundle.getLong("req");
            long j2 = bundle.getLong("res");
            String string2 = bundle.getString("type");
            i iVar = new i(this.m);
            iVar.a(c(string));
            iVar.b(string2);
            iVar.b(j);
            iVar.a(j2);
            iVar.c(1L);
            a(iVar);
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void a(c cVar, long j, long j2, long j3, String str) {
        cVar.a(j, j2, j3, str);
    }

    public static /* synthetic */ void a(c cVar, Context context, JSONObject jSONObject) {
        cVar.a(context, jSONObject);
    }

    private void a(cn.jiguang.am.a aVar) {
        try {
            Bundle bundle = new Bundle();
            JSONObject jSONObjectB = aVar.b();
            if (!cn.jiguang.av.a.b(this.m)) {
                a().a(jSONObjectB.toString());
            } else {
                bundle.putString("save_data", jSONObjectB.toString());
                cn.jiguang.a.a.a(this.m, "a12", bundle);
            }
        } catch (Throwable unused) {
        }
    }

    public void a(HttpRequest httpRequest, boolean z) {
        String url;
        long length;
        try {
            if (z) {
                url = httpRequest.getUrl();
                length = httpRequest.getParas().length;
            } else {
                String[] strArrSplit = httpRequest.getUrl().split(" \\?");
                String str = strArrSplit[0];
                long length2 = strArrSplit.length > 1 ? strArrSplit[1].getBytes().length : -1L;
                url = str;
                length = length2;
            }
            b(c(url), httpRequest.getType(), length);
        } catch (Throwable unused) {
        }
    }

    public void a(HttpRequest httpRequest, boolean z, HttpResponse httpResponse) {
        c(c(z ? httpRequest.getUrl() : httpRequest.getUrl().split(" \\?")[0]), httpRequest.getType(), !TextUtils.isEmpty(httpResponse.getResponseBody()) ? httpResponse.getResponseBody().getBytes().length : 0L);
    }

    public synchronized void a(String str) {
        if (((Boolean) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.r())).booleanValue()) {
            cn.jiguang.au.d.a("FUTURE_TASK", new c$2(this, str));
        }
    }

    public void a(String str, String str2, long j) {
        i iVar = new i(this.m);
        iVar.a(str);
        iVar.b(str2);
        iVar.a(j);
        iVar.c(1L);
        a(iVar);
    }

    private long a(String str, String str2) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(simpleDateFormat.parse(str));
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(simpleDateFormat.parse(str2));
            return (calendar.getTimeInMillis() - calendar2.getTimeInMillis()) / JConstants.DAY;
        } catch (Exception unused) {
            return Long.MAX_VALUE;
        }
    }

    public boolean a(Context context) {
        StringBuilder sb;
        long j;
        if (!((Boolean) cn.jiguang.e.b.a(this.m, cn.jiguang.e.a.r())).booleanValue()) {
            return true;
        }
        h();
        if (this.i > b) {
            sb = new StringBuilder("business count is more than count: ");
            j = b;
        } else {
            if (this.h + this.g <= a) {
                return true;
            }
            sb = new StringBuilder("business data length is more than data threshold: ");
            j = a;
        }
        sb.append(j);
        sb.append(",so sdk limit");
        f.i("NetDataMonitorManager", sb.toString());
        return false;
    }
}

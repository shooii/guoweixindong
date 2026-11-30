package cn.jiguang.aq;

import android.content.Context;
import cn.jiguang.av.i;
import cn.jiguang.av.l;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b extends cn.jiguang.am.a {
    private static final Map<Long, Long> g = new HashMap();
    private static long h = 0;
    protected String a;
    protected final Object b;
    private int c;
    private b$b d;
    private b$a e;
    private String f;

    public b(Context context, String str, String str2, long j) {
        super(context, str);
        this.b = new Object();
        if (j > 0) {
            this.a = j + "_" + str2;
        } else {
            this.a = str2;
        }
        this.f = "tcp_save_" + this.a + "_" + System.identityHashCode(this);
    }

    public static /* synthetic */ void k() {
        o();
    }

    public static /* synthetic */ Map l() {
        return g;
    }

    private static void m() {
        l lVarA = l.a();
        if (lVarA.b("tcp_start_time_map_cleanup")) {
            lVarA.a("tcp_start_time_map_cleanup");
        }
        lVarA.a("tcp_start_time_map_cleanup", new b$1(lVarA), 300000L);
        cn.jiguang.w.f.c("TCPBaseMoniter", "Started cleanup task for startTimeMap");
    }

    private static void n() {
        l lVarA = l.a();
        if (lVarA.b("tcp_start_time_map_cleanup")) {
            lVarA.a("tcp_start_time_map_cleanup");
            cn.jiguang.w.f.c("TCPBaseMoniter", "Stopped cleanup task for startTimeMap");
        }
    }

    private static void o() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<Long, Long> map = g;
        synchronized (map) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                Iterator<Map$Entry<Long, Long>> it = map.entrySet().iterator();
                int i = 0;
                while (it.hasNext()) {
                    Map$Entry<Long, Long> next = it.next();
                    long jLongValue = jCurrentTimeMillis - next.getValue().longValue();
                    if (jLongValue > 600000) {
                        it.remove();
                        i++;
                        cn.jiguang.w.f.c("TCPBaseMoniter", "Cleaned expired startTime entry: id=" + next.getKey() + ", elapsed=" + jLongValue + "ms");
                    }
                }
                if (i > 0) {
                    cn.jiguang.w.f.c("TCPBaseMoniter", "Cleaned " + i + " expired startTime entries");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // cn.jiguang.am.a
    public JSONObject a() {
        if (this.c <= 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("c", this.c);
            if (this.d != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("c", b$b.a(this.d));
                jSONObject2.put("n_avg", b$b.b(this.d));
                jSONObject2.put("n_min", b$b.c(this.d));
                jSONObject2.put("n_max", b$b.d(this.d));
                jSONObject.put("s", jSONObject2);
            }
            if (this.e != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("c", b$a.a(this.e));
                jSONObject3.put("n_avg", b$a.b(this.e));
                jSONObject3.put("n_min", b$a.c(this.e));
                jSONObject3.put("n_max", b$a.d(this.e));
                if (b$a.e(this.e) != null && !b$a.e(this.e).isEmpty()) {
                    jSONObject3.put("t", a(b$a.e(this.e)));
                }
                jSONObject.put("f", jSONObject3);
            }
            return jSONObject;
        } catch (JSONException e) {
            cn.jiguang.w.f.i("TCPBaseMoniter", "build getExtraJson data failed, " + e.getMessage());
            return null;
        }
    }

    public long b(long j) {
        Long lRemove;
        boolean zIsEmpty;
        if (j <= 0) {
            cn.jiguang.w.f.c("TCPBaseMoniter", "id is invalid, cannot end");
            return 0L;
        }
        Map<Long, Long> map = g;
        synchronized (map) {
            lRemove = map.remove(Long.valueOf(j));
            zIsEmpty = map.isEmpty();
        }
        if (zIsEmpty) {
            n();
        }
        if (lRemove == null) {
            cn.jiguang.w.f.i("TCPBaseMoniter", "start time not found for id: " + j);
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - lRemove.longValue();
        c(jCurrentTimeMillis);
        h();
        return jCurrentTimeMillis;
    }

    public void c(long j) {
        synchronized (this.b) {
            try {
                this.c++;
                b$b b_b = this.d;
                if (b_b == null) {
                    b_b = new b$b();
                    this.d = b_b;
                }
                int iA = b$b.a(b_b) + 1;
                b$b.a(this.d, iA);
                long jB = b$b.b(this.d);
                b$b.a(this.d, jB + ((j - jB) / ((long) iA)));
                if (iA == 1 || j < b$b.c(this.d)) {
                    b$b.b(this.d, j);
                }
                if (iA == 1 || j > b$b.d(this.d)) {
                    b$b.c(this.d, j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long d() {
        long j;
        Map<Long, Long> map = g;
        synchronized (map) {
            try {
                j = h + 1;
                h = j;
                map.put(Long.valueOf(j), Long.valueOf(System.currentTimeMillis()));
                if (map.size() == 1) {
                    m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j;
    }

    public int e() {
        return this.c;
    }

    public b$b f() {
        return this.d;
    }

    public b$a g() {
        return this.e;
    }

    public boolean h() {
        String str = this.a;
        if (str == null || str.isEmpty()) {
            cn.jiguang.w.f.i("TCPBaseMoniter", "fileName is null or empty, cannot save");
            return false;
        }
        l lVarA = l.a();
        if (lVarA.b(this.f)) {
            lVarA.a(this.f);
            cn.jiguang.w.f.c("TCPBaseMoniter", "Cancelled existing save task for: " + this.a);
        }
        lVarA.a(this.f, new b$2(this), 2000L);
        cn.jiguang.w.f.c("TCPBaseMoniter", "Scheduled save task for: " + this.a + " (delay 2s)");
        return true;
    }

    public boolean i() {
        String str = this.a;
        if (str == null || str.isEmpty()) {
            cn.jiguang.w.f.i("TCPBaseMoniter", "fileName is null or empty, cannot delete");
            return false;
        }
        try {
            boolean zD = i.d(this.a);
            if (zD) {
                cn.jiguang.w.f.c("TCPBaseMoniter", "Successfully deleted monitor data file: " + this.a);
                return zD;
            }
            cn.jiguang.w.f.i("TCPBaseMoniter", "Failed to delete monitor data file: " + this.a);
            return zD;
        } catch (Throwable th) {
            cn.jiguang.w.f.b("TCPBaseMoniter", "Exception while deleting monitor data file: " + th.getMessage(), th);
            return false;
        }
    }

    public boolean j() {
        String str = this.a;
        if (str == null || str.isEmpty()) {
            cn.jiguang.w.f.i("TCPBaseMoniter", "fileName is null or empty, cannot load");
            return false;
        }
        try {
            JSONObject jSONObjectA = i.a(this.a);
            if (jSONObjectA == null) {
                cn.jiguang.w.f.c("TCPBaseMoniter", "No data found in file: " + this.a);
                return false;
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject(JThirdPlatFormInterface.KEY_EXTRA);
            if (jSONObjectOptJSONObject == null) {
                cn.jiguang.w.f.i("TCPBaseMoniter", "No 'extra' field found in file: " + this.a);
                return false;
            }
            this.c = jSONObjectOptJSONObject.optInt("c", 0);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("s");
            if (jSONObjectOptJSONObject2 != null) {
                b$b b_b = new b$b();
                this.d = b_b;
                b$b.a(b_b, jSONObjectOptJSONObject2.optInt("c", 0));
                b$b.a(this.d, jSONObjectOptJSONObject2.optLong("n_avg", 0L));
                b$b.b(this.d, jSONObjectOptJSONObject2.optLong("n_min", 0L));
                b$b.c(this.d, jSONObjectOptJSONObject2.optLong("n_max", 0L));
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("f");
            if (jSONObjectOptJSONObject3 != null) {
                b$a b_a = new b$a();
                this.e = b_a;
                b$a.a(b_a, jSONObjectOptJSONObject3.optInt("c", 0));
                b$a.a(this.e, jSONObjectOptJSONObject3.optLong("n_avg", 0L));
                b$a.b(this.e, jSONObjectOptJSONObject3.optLong("n_min", 0L));
                b$a.c(this.e, jSONObjectOptJSONObject3.optLong("n_max", 0L));
                String strOptString = jSONObjectOptJSONObject3.optString("t", "");
                if (strOptString == null || strOptString.isEmpty()) {
                    b$a.a(this.e, new HashMap());
                } else {
                    b$a.a(this.e, a(strOptString));
                }
            }
            cn.jiguang.w.f.c("TCPBaseMoniter", "Successfully loaded monitor data from file: " + this.a);
            return true;
        } catch (Throwable th) {
            cn.jiguang.w.f.b("TCPBaseMoniter", "Exception while loading monitor data: " + th.getMessage(), th);
            return false;
        }
    }

    public long a(long j, int i, String str) {
        Long lRemove;
        boolean zIsEmpty;
        if (j <= 0) {
            cn.jiguang.w.f.c("TCPBaseMoniter", "id is invalid, cannot end");
            return 0L;
        }
        Map<Long, Long> map = g;
        synchronized (map) {
            lRemove = map.remove(Long.valueOf(j));
            zIsEmpty = map.isEmpty();
        }
        if (zIsEmpty) {
            n();
        }
        if (lRemove == null) {
            cn.jiguang.w.f.i("TCPBaseMoniter", "start time not found for id: " + j);
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - lRemove.longValue();
        a(jCurrentTimeMillis, i);
        h();
        return jCurrentTimeMillis;
    }

    public String a(Map<String, Integer> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Map$Entry<String, Integer> map$Entry : map.entrySet()) {
            if (!z) {
                sb.append("|");
            }
            sb.append(map$Entry.getKey());
            sb.append(":");
            sb.append(map$Entry.getValue());
            z = false;
        }
        return sb.toString();
    }

    public Map<String, Integer> a(String str) {
        HashMap map = new HashMap();
        if (str != null && !str.isEmpty()) {
            try {
                for (String str2 : str.split("\\|")) {
                    if (str2 != null && !str2.isEmpty()) {
                        String[] strArrSplit = str2.split(":");
                        if (strArrSplit.length == 2) {
                            String str3 = strArrSplit[0];
                            try {
                                map.put(str3, Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                            } catch (NumberFormatException unused) {
                                cn.jiguang.w.f.i("TCPBaseMoniter", "Failed to parse count for code: " + str3);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.w.f.b("TCPBaseMoniter", "Failed to parse types string: ".concat(str), th);
            }
        }
        return map;
    }

    public long a(long j) {
        cn.jiguang.w.f.i("TCPBaseMoniter", "start(long startTime) is not supported for this monitor type");
        return 0L;
    }

    public void a(int i) {
        this.c = i;
    }

    public void a(long j, int i) {
        synchronized (this.b) {
            try {
                this.c++;
                b$a b_a = this.e;
                if (b_a == null) {
                    b_a = new b$a();
                    this.e = b_a;
                }
                int iA = b$a.a(b_a) + 1;
                b$a.a(this.e, iA);
                long jB = b$a.b(this.e);
                b$a.a(this.e, jB + ((j - jB) / ((long) iA)));
                if (iA == 1 || j < b$a.c(this.e)) {
                    b$a.b(this.e, j);
                }
                if (iA == 1 || j > b$a.d(this.e)) {
                    b$a.c(this.e, j);
                }
                this.e.a(String.valueOf(i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(b$a b_a) {
        this.e = b_a;
    }

    public void a(b$b b_b) {
        this.d = b_b;
    }
}

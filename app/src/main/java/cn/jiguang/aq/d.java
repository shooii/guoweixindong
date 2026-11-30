package cn.jiguang.aq;

import android.content.Context;
import cn.jiguang.av.i;
import cn.jpush.android.api.JThirdPlatFormInterface;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d extends b {
    private boolean c;
    private boolean d;
    private long e;
    private long f;

    public d(Context context, long j) {
        super(context, "TCP_INIT_TIME", "t_init.catch.", j);
        this.c = false;
        this.d = false;
        this.e = 0L;
        this.f = 0L;
    }

    @Override // cn.jiguang.aq.b, cn.jiguang.am.a
    public JSONObject a() {
        if (e() <= 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("c", e());
            if (f() != null && (f() instanceof d$b)) {
                d$b d_b = (d$b) f();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("c", d_b.a());
                jSONObject2.put("avg", d_b.b());
                jSONObject2.put("min", d_b.c());
                jSONObject2.put("max", d_b.d());
                jSONObject2.put("n_n_avg", d_b.e());
                jSONObject2.put("n_n_min", d_b.f());
                jSONObject2.put("n_n_max", d_b.g());
                jSONObject.put("s", jSONObject2);
            }
            if (g() != null && (g() instanceof d$a)) {
                d$a d_a = (d$a) g();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("c", d_a.a());
                jSONObject3.put("avg", d_a.b());
                jSONObject3.put("min", d_a.c());
                jSONObject3.put("max", d_a.d());
                jSONObject3.put("n_n_avg", d_a.f());
                jSONObject3.put("n_n_min", d_a.g());
                jSONObject3.put("n_n_max", d_a.h());
                if (d_a.e() != null && !d_a.e().isEmpty()) {
                    jSONObject3.put("t", a(d_a.e()));
                }
                jSONObject.put("f", jSONObject3);
            }
            return jSONObject;
        } catch (Throwable th) {
            cn.jiguang.w.f.i("TCPInitMoniter", "build getExtraJson data failed, " + th.getMessage());
            return null;
        }
    }

    @Override // cn.jiguang.aq.b
    public long b(long j) {
        return a(j, true);
    }

    @Override // cn.jiguang.aq.b
    public void c(long j) {
        a(j, 0L);
    }

    public void d(long j) {
        synchronized (this) {
            try {
                if (!this.c || this.d) {
                    cn.jiguang.w.f.i("TCPInitMoniter", "Cannot add network time: not in active state");
                } else if (j < 0) {
                    cn.jiguang.w.f.i("TCPInitMoniter", "Network time cannot be negative: " + j);
                } else {
                    this.f += j;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // cn.jiguang.aq.b
    public boolean j() {
        String str;
        String str2 = ((b) this).a;
        if (str2 == null || str2.isEmpty()) {
            cn.jiguang.w.f.i("TCPInitMoniter", "fileName is null or empty, cannot load");
            return false;
        }
        try {
            JSONObject jSONObjectA = i.a(((b) this).a);
            if (jSONObjectA == null) {
                cn.jiguang.w.f.c("TCPInitMoniter", "No data found in file: " + ((b) this).a);
                return false;
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject(JThirdPlatFormInterface.KEY_EXTRA);
            if (jSONObjectOptJSONObject == null) {
                cn.jiguang.w.f.i("TCPInitMoniter", "No 'extra' field found in file: " + ((b) this).a);
                return false;
            }
            a(jSONObjectOptJSONObject.optInt("c", 0));
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("s");
            if (jSONObjectOptJSONObject2 != null) {
                d$b d_b = new d$b(null);
                d_b.a(jSONObjectOptJSONObject2.optInt("c", 0));
                d_b.a(jSONObjectOptJSONObject2.optLong("avg", 0L));
                d_b.b(jSONObjectOptJSONObject2.optLong("min", 0L));
                d_b.c(jSONObjectOptJSONObject2.optLong("max", 0L));
                d_b.d(jSONObjectOptJSONObject2.optLong("n_n_avg", 0L));
                str = "n_n_min";
                d_b.e(jSONObjectOptJSONObject2.optLong(str, 0L));
                d_b.f(jSONObjectOptJSONObject2.optLong("n_n_max", 0L));
                a(d_b);
            } else {
                str = "n_n_min";
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("f");
            if (jSONObjectOptJSONObject3 != null) {
                d$a d_a = new d$a(null);
                d_a.a(jSONObjectOptJSONObject3.optInt("c", 0));
                d_a.a(jSONObjectOptJSONObject3.optLong("avg", 0L));
                d_a.b(jSONObjectOptJSONObject3.optLong("min", 0L));
                d_a.c(jSONObjectOptJSONObject3.optLong("max", 0L));
                d_a.d(jSONObjectOptJSONObject3.optLong("n_n_avg", 0L));
                d_a.e(jSONObjectOptJSONObject3.optLong(str, 0L));
                d_a.f(jSONObjectOptJSONObject3.optLong("n_n_max", 0L));
                String strOptString = jSONObjectOptJSONObject3.optString("t", "");
                if (strOptString != null && !strOptString.isEmpty()) {
                    d_a.a(a(strOptString));
                }
                a(d_a);
            }
            cn.jiguang.w.f.c("TCPInitMoniter", "Successfully loaded monitor data from file: " + ((b) this).a);
            return true;
        } catch (Throwable th) {
            cn.jiguang.w.f.b("TCPInitMoniter", "Exception while loading monitor data: " + th.getMessage(), th);
            return false;
        }
    }

    @Override // cn.jiguang.aq.b
    public long d() {
        cn.jiguang.w.f.i("TCPInitMoniter", "TCPInitMoniter.start() requires startTime parameter, use start(long startTime) instead");
        return 0L;
    }

    @Override // cn.jiguang.aq.b
    public long a(long j, int i, String str) {
        return a(j, false, i);
    }

    private long a(long j, boolean z) {
        return a(j, z, 0);
    }

    private long a(long j, boolean z, int i) {
        String str;
        String str2;
        synchronized (this) {
            try {
                if (!this.c) {
                    str = "TCPInitMoniter";
                    str2 = "Cannot end: not started yet";
                } else {
                    if (!this.d) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
                        long j2 = jCurrentTimeMillis - this.f;
                        cn.jiguang.w.f.i("TCPInitMoniter", "endInit nonNetworkTime:" + j2);
                        if (z) {
                            a(jCurrentTimeMillis, j2);
                        } else {
                            a(jCurrentTimeMillis, i, j2);
                        }
                        this.d = true;
                        this.c = false;
                        this.e = 0L;
                        this.f = 0L;
                        h();
                        return jCurrentTimeMillis;
                    }
                    str = "TCPInitMoniter";
                    str2 = "Cannot end: already completed once";
                }
                cn.jiguang.w.f.i(str, str2);
                return 0L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // cn.jiguang.aq.b
    public long a(long j) {
        String str;
        String str2;
        synchronized (this) {
            try {
                if (this.d) {
                    str = "TCPInitMoniter";
                    str2 = "Already completed one pair, ignoring new start (only one pair per app lifecycle)";
                } else {
                    if (!this.c) {
                        this.e = j;
                        this.c = true;
                        this.f = 0L;
                        return 1L;
                    }
                    str = "TCPInitMoniter";
                    str2 = "Previous start not ended, ignoring new start";
                }
                cn.jiguang.w.f.i(str, str2);
                return 0L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // cn.jiguang.aq.b
    public void a(long j, int i) {
        a(j, i, 0L);
    }

    public void a(long j, int i, long j2) {
        synchronized (this.b) {
            try {
                a(e() + 1);
                d$a d_a = (d$a) g();
                if (d_a == null) {
                    d_a = new d$a(null);
                    a(d_a);
                }
                int iA = d_a.a() + 1;
                d_a.a(iA);
                long jB = d_a.b();
                long j3 = iA;
                d_a.a(jB + ((j - jB) / j3));
                if (iA == 1 || j < d_a.c()) {
                    d_a.b(j);
                }
                if (iA == 1 || j > d_a.d()) {
                    d_a.c(j);
                }
                d_a.a(String.valueOf(i));
                long jF = d_a.f();
                d_a.d(jF + ((j2 - jF) / j3));
                if (iA == 1 || j2 < d_a.g()) {
                    d_a.e(j2);
                }
                if (iA == 1 || j2 > d_a.h()) {
                    d_a.f(j2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(long j, long j2) {
        synchronized (this.b) {
            try {
                a(e() + 1);
                d$b d_b = (d$b) f();
                if (d_b == null) {
                    d_b = new d$b(null);
                    a(d_b);
                }
                int iA = d_b.a() + 1;
                d_b.a(iA);
                long jB = d_b.b();
                long j3 = iA;
                d_b.a(jB + ((j - jB) / j3));
                if (iA == 1 || j < d_b.c()) {
                    d_b.b(j);
                }
                if (iA == 1 || j > d_b.d()) {
                    d_b.c(j);
                }
                long jE = d_b.e();
                d_b.d(jE + ((j2 - jE) / j3));
                if (iA == 1 || j2 < d_b.f()) {
                    d_b.e(j2);
                }
                if (iA == 1 || j2 > d_b.g()) {
                    d_b.f(j2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

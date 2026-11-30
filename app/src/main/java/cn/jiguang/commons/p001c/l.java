package cn.jiguang.commons.p001c;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l {
    public String a;
    public String c;
    public String d;
    public String e;
    public int f;
    public String g;
    public long h;
    public long i;
    public long j;
    public long k;
    public int l;
    public String m;
    public String n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public int t;
    public int u;
    public int v;

    public JSONObject a(int i) {
        try {
            return new JSONObject().put("uid", this.a).put("pid", this.c).put("ppid", this.d).put("proc_name", a(this.e, i)).put("foreground", this.f).put("state", this.g).put("start_time", this.h).put("priority", this.i).put("num_threads", this.j).put("size", this.k).put("tpgid", this.l).put("cpuacct", this.m).put("cpu", this.n).put("utime", this.o).put("stime", this.p).put("cutime", this.q).put("cstime", this.r).put("rt_priority", this.s).put("oom_score", this.t).put("oom_adj", this.u).put("oom_score_adj", this.v);
        } catch (JSONException unused) {
            return null;
        }
    }

    private static CharSequence a(CharSequence charSequence, int i) {
        return (i < 0 || i >= charSequence.length()) ? charSequence : charSequence.subSequence(0, i);
    }
}

package cn.jiguang.commons.p001c;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i {
    private int a;
    private long c;
    private long d;
    private long e;
    private long f;
    private int g;
    private int h;
    private long i;
    private long j;
    private int k;

    public int a() {
        return this.g;
    }

    public long c() {
        return this.k;
    }

    public void d(int i) {
        this.e = i;
    }

    public void e(int i) {
        this.c = i;
    }

    public long f() {
        return this.j;
    }

    public int g() {
        return this.a;
    }

    public void h(int i) {
        this.d = i;
    }

    public void i(int i) {
        this.f = i;
    }

    public long j() {
        return this.f;
    }

    public JSONObject k() {
        try {
            return new JSONObject().put("ci", this.a).put("sc", this.c).put("sr", this.d).put("bc", this.e).put("br", this.f).put("bg", this.g).put("md", this.h).put("rp", this.i).put("de", this.j).put("scc", this.k);
        } catch (JSONException unused) {
            return null;
        }
    }

    public String toString() {
        return "JDataConfig{id=" + this.a + ", coolStartCollectDelay=" + this.c + ", reportDelay=" + this.d + ", collectInterval=" + this.e + ", reportInterval=" + this.f + ", backgroundState=" + this.g + ", methodFreq=" + this.h + ", registerProtectionTime=" + this.i + ", expiredTime=" + this.j + ", collectCount=" + this.k + '}';
    }

    public void a(int i) {
        this.g = i;
    }

    public void f(int i) {
        this.a = i;
    }

    public void g(int i) {
        this.h = i;
    }

    public void a(long j) {
        this.j = j;
    }

    public void c(int i) {
        this.k = i;
    }

    public long d() {
        return this.e;
    }

    public long e() {
        return this.c;
    }

    public int h() {
        return this.h;
    }

    public long i() {
        return this.i;
    }

    public void c(long j) {
        this.i = j;
    }
}

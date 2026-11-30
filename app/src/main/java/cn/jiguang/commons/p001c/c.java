package cn.jiguang.commons.p001c;

import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private Object a;
    public long c;
    public long d;
    public long e;
    public AtomicBoolean f = new AtomicBoolean(false);
    public int g;

    public c(Object obj, long j, long j2) {
        this.a = obj;
        this.c = j;
        this.d = j2;
    }

    public static c a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            c cVar = new c();
            cVar.a = jSONObject.optString("value", "");
            cVar.c = jSONObject.optLong("expiredTime", 0L);
            cVar.d = jSONObject.optLong("cacheTime", 0L);
            return cVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean c() {
        return this.c <= 0 || Math.abs(System.currentTimeMillis() - this.d) < this.c;
    }

    public String d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", "");
            jSONObject.put("expiredTime", this.c);
            jSONObject.put("cacheTime", this.d);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    public String e() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", a(this.a));
            jSONObject.put("expiredTime", this.c);
            jSONObject.put("cacheTime", this.d);
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public String toString() {
        return "CacheValue{value=" + this.a + ", expiredTime=" + this.c + ", cacheTime=" + this.d + '}';
    }

    public c() {
    }

    public Object a() {
        return this.a;
    }

    private Object a(Object obj) {
        if (obj == null) {
            return "";
        }
        return ((obj instanceof String) || (obj instanceof Number) || (obj instanceof Boolean)) ? obj : String.valueOf(obj);
    }

    public void a(Object obj, long j, long j2) {
        this.a = obj;
        this.c = j;
        this.d = j2;
    }
}

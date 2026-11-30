package cn.jiguang.commons.J;

import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f {
    private final AtomicInteger e = new AtomicInteger(0);
    private JSONArray a = new JSONArray();
    private JSONArray c = new JSONArray();
    public JSONArray d = new JSONArray();

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (this.a.length() > 0) {
            jSONObject.put("g", this.a);
        }
        if (this.c.length() > 0) {
            jSONObject.put("w", this.c);
        }
        if (this.d.length() > 0) {
            jSONObject.put("c", this.d);
        }
        return jSONObject;
    }

    public void c(String str) {
        if (str != null) {
            this.a.put(str);
        }
    }

    public void d(String str) {
        if (str != null) {
            this.c.put(str);
        }
    }

    public int a(int i) {
        return this.e.addAndGet(i);
    }

    public void a(String str) {
        if (str != null) {
            this.d.put(str);
        }
    }
}

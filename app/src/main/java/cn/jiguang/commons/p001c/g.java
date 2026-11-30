package cn.jiguang.commons.p001c;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g {
    public int a = -1;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public int f = -1;
    public boolean g = false;
    public boolean h = false;
    public int i = -1;

    public JSONObject a() {
        JSONObject jSONObjectC = c();
        try {
            jSONObjectC.put("plugged", this.i);
            jSONObjectC.put("isPlugged", this.h);
            jSONObjectC.put("isCharging", this.g);
        } catch (JSONException unused) {
        }
        return jSONObjectC;
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("level", this.a);
            jSONObject.put("scale", this.c);
            jSONObject.put("status", this.d);
            jSONObject.put("voltage", this.f);
            jSONObject.put("temperature", this.e);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String toString() {
        return "JBatteryInfo{level=" + this.a + ", scale=" + this.c + ", status=" + this.d + ", temperature=" + this.e + ", voltage=" + this.f + ", isCharging=" + this.g + ", isPlugged=" + this.h + ", plugged=" + this.i + '}';
    }
}

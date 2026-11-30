package cn.jiguang.ap;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i extends cn.jiguang.am.a {
    private String a;
    private long b;
    private long c;
    private long d;
    private String e;

    public i(Context context) {
        super(context, "NET_DATA");
    }

    @Override // cn.jiguang.am.a
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", this.e);
            jSONObject.put("res", this.c);
            jSONObject.put("req", this.b);
            jSONObject.put("type", this.a);
            jSONObject.put("count", this.d);
            return jSONObject;
        } catch (Throwable th) {
            cn.jiguang.w.f.i("NetDataLengthMonitor", "build getExtraJson data failed, " + th.getMessage());
            return jSONObject;
        }
    }

    public void b(long j) {
        this.b = j;
    }

    public void c(long j) {
        this.d = j;
    }

    public void b(String str) {
        this.a = str;
    }

    public void a(long j) {
        this.c = j;
    }

    public void a(String str) {
        this.e = str;
    }
}

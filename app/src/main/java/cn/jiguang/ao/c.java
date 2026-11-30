package cn.jiguang.ao;

import android.content.Context;
import cn.jiguang.w.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c extends cn.jiguang.am.a {
    private String a;

    public c(Context context, String str) {
        super(context, str);
    }

    @Override // cn.jiguang.am.a
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_type", this.a);
            jSONObject.put("count", 1);
            return jSONObject;
        } catch (Throwable th) {
            f.i("ExceptMonitor", "build getExtraJson data failed, " + th.getMessage());
            return jSONObject;
        }
    }

    @Override // cn.jiguang.am.a
    public JSONObject b() {
        return super.b();
    }

    @Override // cn.jiguang.am.a
    public String c() {
        return super.c();
    }

    public void a(String str) {
        this.a = str;
    }
}

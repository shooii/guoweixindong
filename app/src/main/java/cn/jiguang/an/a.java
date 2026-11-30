package cn.jiguang.an;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends cn.jiguang.am.a {
    private int a;

    public a(Context context) {
        super(context, "COLD_BOOT_APP");
    }

    @Override // cn.jiguang.am.a
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("count", this.a);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public void a(int i) {
        this.a = i;
    }
}

package cn.jiguang.ap;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b extends k {
    private int a;
    private String b;
    private String c;
    private int d;

    public b(Context context, String str) {
        super(context, str);
        this.b = "";
        this.c = "";
        this.a = !cn.jiguang.z.b.b.get() ? 1 : 0;
    }

    public void b(int i) {
        this.d = i;
    }

    public void c(String str) {
        this.c = str;
    }

    @Override // cn.jiguang.ap.k
    public JSONObject d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_foreground", this.a);
        jSONObject.put("tcp_id", this.b);
        jSONObject.put("host", this.c);
        jSONObject.put("port", this.d);
        return jSONObject;
    }

    public void b(String str) {
        this.b = str;
    }
}

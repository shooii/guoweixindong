package cn.jiguang.ap;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.av.n;
import cn.jiguang.av.w;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class k extends cn.jiguang.am.a {
    private String a;
    private String b;
    private int c;
    private long d;
    private int e;
    private int f;
    private long g;
    private long h;

    public k(Context context, String str) {
        super(context, str);
        this.a = "unkown";
        this.b = "unkown";
        this.a = n.a(context);
        String strA = w.a(context, false);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        this.b = strA;
    }

    @Override // cn.jiguang.am.a
    public JSONObject a() {
        try {
            this.d = this.h - this.g;
            JSONObject jSONObjectD = d();
            jSONObjectD.put("network_type", this.a);
            jSONObjectD.put("operate_type", this.b);
            jSONObjectD.put("signal_strength", this.c);
            jSONObjectD.put("cost_time", this.d);
            jSONObjectD.put("error_code", this.e);
            jSONObjectD.put("status_code", this.f);
            jSONObjectD.put("status_code", this.f);
            return jSONObjectD;
        } catch (JSONException e) {
            cn.jiguang.w.f.c("NetMoniter", "build netmoniter data error" + e.getMessage());
            return null;
        }
    }

    public void c(int i) {
        this.e = i;
    }

    public abstract JSONObject d();

    public void d(int i) {
        this.f = i;
    }

    public void e() {
        this.g = System.currentTimeMillis();
    }

    public void f() {
        this.h = System.currentTimeMillis();
    }
}

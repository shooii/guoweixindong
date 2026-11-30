package cn.jiguang.l;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.h.b;
import cn.jiguang.internal.JConstants;
import cn.jiguang.w.f;
import cn.jiguang.y.g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends cn.jiguang.h.a {
    private Context a;
    private Bundle b;
    private String c = "";
    private int d = 0;
    private int e = 0;
    private int f = 0;

    private static boolean a(Context context, String str, int i, int i2, int i3) {
        if (TextUtils.isEmpty(str) || i < 0 || i2 < 0) {
            return false;
        }
        int iL = b.l(context, str);
        f.c("JType", "[isTypeReportEnable],lastversion:" + iL + ",curversion:" + i3 + ",type:" + str);
        if (iL != i3) {
            return true;
        }
        if (Math.abs(System.currentTimeMillis() - b.f(context, "JType" + str)) > 15724800000L) {
            return true;
        }
        return !b.k(context, str).equals(i + "," + i2);
    }

    public static int d() {
        return !TextUtils.isEmpty(JConstants.SDK_NAME) ? 2 : 0;
    }

    @Override // cn.jiguang.h.a
    public String b(Context context) {
        this.a = context;
        return "JType";
    }

    @Override // cn.jiguang.h.a
    public boolean c() {
        Bundle bundle = this.b;
        if (bundle == null) {
            return false;
        }
        this.c = bundle.getString("name");
        this.d = this.b.getInt("custom", 0);
        this.e = this.b.getInt("dynamic", 0);
        this.f = this.b.getInt("sdk_v", 0);
        f.c("JType", "parseBundle type:" + this.c + ",custom:" + this.d + ",dynamic:" + this.e + ",sdkVersion:" + this.f);
        boolean zA = a(this.a, this.c, this.d, this.e, this.f);
        if (!zA) {
            f.c("JType", "type [" + this.c + "] data not change");
            return zA;
        }
        String str = this.d + "," + this.e;
        b.b(this.a, this.c, this.f);
        b.a(this.a, this.c, str);
        return zA;
    }

    @Override // cn.jiguang.h.a
    public void e(Context context, String str) {
        JSONObject jSONObjectA = a(this.c, this.d, this.e);
        if (jSONObjectA == null) {
            f.i("JType", "there are no data to report");
            return;
        }
        g.a(context, jSONObjectA);
        b.e(context, "JType" + this.c);
    }

    @Override // cn.jiguang.h.a
    public void d(Context context, String str) {
    }

    public static int e() {
        if (cn.jiguang.a.a.b()) {
            return 1;
        }
        return cn.jiguang.a.a.d != JConstants.SDK_VERSION_INT ? 2 : 0;
    }

    @Override // cn.jiguang.h.a
    public void a(String str, Bundle bundle) {
        this.b = bundle;
    }

    private JSONObject a(String str, int i, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONArray.put(i);
            jSONArray.put(i2);
            if (!"core".equals(str)) {
                if ("push".equals(str)) {
                    jSONArray.put(cn.jiguang.d.a.c());
                } else {
                    "JAD".equals(str);
                }
                jSONObject2.put(str, jSONArray);
                jSONObject.put("type", "sdk_type");
                jSONObject.put("itime", cn.jiguang.d.b.b(this.a));
                jSONObject.put("sdk", jSONObject2);
                return jSONObject;
            }
            jSONArray.put(JConstants.SDK_VERSION_INT);
            jSONArray.put(this.f);
            jSONObject2.put(str, jSONArray);
            jSONObject.put("type", "sdk_type");
            jSONObject.put("itime", cn.jiguang.d.b.b(this.a));
            jSONObject.put("sdk", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            f.i("JType", "package json exception: " + e.getMessage());
            return null;
        }
    }
}

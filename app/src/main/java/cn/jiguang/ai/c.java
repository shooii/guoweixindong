package cn.jiguang.ai;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.av.g;
import cn.jiguang.av.i;
import cn.jiguang.av.t;
import cn.jiguang.w.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private String a;
    private int b;
    private String c;
    private String d;
    private String e;
    private long f;
    private String g;

    public void a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceId", this.a);
            jSONObject.put("imei", this.c);
            jSONObject.put("androidId", this.d);
            jSONObject.put("uuid", this.e);
            jSONObject.put("genIdTimeStamp", this.f);
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.c().a(t.a(jSONObject.toString(), cn.jiguang.a.a.j))});
        } catch (Throwable unused) {
        }
    }

    public void b(Context context) {
        String str;
        try {
            String str2 = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.c());
            if (TextUtils.isEmpty(str2)) {
                str = "no sp cid info";
            } else {
                String str3 = cn.jiguang.a.a.j;
                String strB = t.b(str2, str3);
                a(g.a);
                JSONObject jSONObject = new JSONObject(strB);
                jSONObject.put("deviceIdFromType", this.b);
                jSONObject.put("newImei", this.g);
                String strA = t.a(jSONObject.toString(), str3);
                if (!TextUtils.isEmpty(strA)) {
                    i.a("r_key_info", strA);
                }
                str = "save reg key info: " + jSONObject;
            }
            f.c("RegKeyInfo", str);
        } catch (Throwable unused) {
        }
    }

    public String c(Context context) {
        String strE = i.e("r_key_info");
        if (TextUtils.isEmpty(strE)) {
            f.c("RegKeyInfo", "no reg info in cache");
            return "";
        }
        String strB = t.b(strE, cn.jiguang.a.a.j);
        f.c("RegKeyInfo", "get reg key info: " + strB);
        return !TextUtils.isEmpty(strB) ? strB : "";
    }

    public c d(String str) {
        this.e = str;
        return this;
    }

    public c e(String str) {
        this.g = str;
        return this;
    }

    public String toString() {
        return "RegKeyInfo{deviceId='" + this.a + "', deviceIdFromType=" + this.b + ", imei='" + this.c + "', androidId='" + this.d + "', uuid='" + this.e + "', genIdTimeStamp=" + this.f + ", newImei='" + this.g + "'}";
    }

    public c c(String str) {
        this.d = str;
        return this;
    }

    public c a(long j) {
        this.f = j;
        return this;
    }

    public c a(String str) {
        this.a = str;
        return this;
    }

    public c a(int i) {
        this.b = i;
        return this;
    }

    public c b(String str) {
        this.c = str;
        return this;
    }
}

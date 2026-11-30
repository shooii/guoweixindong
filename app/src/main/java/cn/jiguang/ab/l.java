package cn.jiguang.ab;

import android.text.TextUtils;
import java.util.LinkedHashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l {
    LinkedHashSet<g> a;
    LinkedHashSet<g> b;
    LinkedHashSet<g> c;
    LinkedHashSet<g> d;
    LinkedHashSet<g> e;
    JSONObject f;
    transient g g;
    boolean h;
    int i;

    public l(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.a = a(jSONObject, "ips");
            this.b = a(jSONObject, "ssl_ips");
            this.c = a(jSONObject, "http_report");
            this.d = a(jSONObject, "https_report");
            this.e = a(jSONObject, "sis_ips");
            this.h = jSONObject.optBoolean("data_report");
            this.f = jSONObject.optJSONObject("tcp_report");
            this.i = jSONObject.optInt("cert_ver", 0);
            cn.jiguang.w.f.c("sis", "get sis=" + jSONObject.toString(2));
        } catch (Throwable unused) {
        }
    }

    private LinkedHashSet<g> a(JSONObject jSONObject, String str) {
        LinkedHashSet<g> linkedHashSet = new LinkedHashSet<>();
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    g gVarA = g.a(jSONArrayOptJSONArray.optString(i, null));
                    if (gVarA != null && gVarA.a()) {
                        linkedHashSet.add(gVarA);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return linkedHashSet;
    }

    public boolean a() {
        LinkedHashSet<g> linkedHashSet = this.a;
        if (linkedHashSet != null && !linkedHashSet.isEmpty()) {
            return false;
        }
        LinkedHashSet<g> linkedHashSet2 = this.b;
        return linkedHashSet2 == null || linkedHashSet2.isEmpty();
    }
}

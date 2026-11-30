package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.amap.api.fence.GeoFence;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b1 implements o1 {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.b = jSONObject.optString(GeoFence.BUNDLE_KEY_FENCESTATUS);
        this.c = n.a(jSONObject.optString("properties"), o0.d().a());
        this.a = jSONObject.optString(com.umeng.analytics.pro.g.y);
        this.d = jSONObject.optString("eventtime");
        this.e = jSONObject.optString("event_session_name");
        this.f = jSONObject.optString("first_session_event");
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public JSONObject d() throws JSONException {
        JSONObject jSONObjectA = a();
        jSONObjectA.put("properties", n.b(this.c, o0.d().a()));
        return jSONObjectA;
    }

    public void e(String str) {
        this.f = str;
    }

    public void f(String str) {
        this.e = str;
    }

    public void b(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.a = str;
    }

    public void a(String str) {
        this.c = str;
    }

    @Override // com.huawei.hms.hatool.o1
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(com.umeng.analytics.pro.g.y, this.a);
        jSONObject.put("eventtime", this.d);
        jSONObject.put(GeoFence.BUNDLE_KEY_FENCESTATUS, this.b);
        jSONObject.put("event_session_name", this.e);
        jSONObject.put("first_session_event", this.f);
        if (TextUtils.isEmpty(this.c)) {
            return null;
        }
        jSONObject.put("properties", new JSONObject(this.c));
        return jSONObject;
    }
}

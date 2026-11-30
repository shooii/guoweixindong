package com.amap.api.col.s;

import android.os.Message;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class s$1$1 implements bs$a {
    final /* synthetic */ s$1 a;

    public s$1$1(s$1 s_1) {
        this.a = s_1;
    }

    @Override // com.amap.api.col.s.bs$a
    public final void a(bs$b bs_b) {
        s$a s_aA;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject2;
        Message message = new Message();
        if (bs_b != null) {
            try {
                bs$b$a bs_b_a = bs_b.g;
                if (bs_b_a != null) {
                    message.obj = new t(bs_b_a.b, bs_b_a.a);
                }
            } catch (Throwable th) {
                try {
                    j.a(th, "ManifestConfig", "run");
                    if (s_aA == null) {
                        return;
                    }
                } finally {
                    message.what = 3;
                    if (s.a(this.a.a) != null) {
                        s.a(this.a.a).sendMessage(message);
                    }
                }
            }
        }
        if (bs_b != null && (jSONObject2 = bs_b.f) != null && (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("184")) != null) {
            s.a(jSONObjectOptJSONObject2);
            ar.a(s.a(), "amap_search", "cache_control", jSONObjectOptJSONObject2.toString());
        }
        if (bs_b != null && (jSONObject = bs_b.f) != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("185")) != null) {
            s.b(jSONObjectOptJSONObject);
            ar.a(s.a(), "amap_search", "parm_control", jSONObjectOptJSONObject.toString());
        }
        message.what = 3;
        if (s.a(this.a.a) == null) {
        }
    }
}

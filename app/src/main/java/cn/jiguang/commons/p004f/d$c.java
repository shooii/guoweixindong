package cn.jiguang.commons.p004f;

import android.text.TextUtils;
import cn.jiguang.commons.L.m;
import cn.jiguang.commons.L.z;
import cn.jiguang.commons.w.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$c implements Runnable {
    private void a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("af", "");
        d.c(jSONObject.optString("sign", ""));
        d.c(jSONObject.optInt("al_idx", 0));
        d.d(jSONObject.optLong("req_gap", 43200L));
        d.a(jSONObject.optLong("t_interval", 172800L));
        d.a();
        if (TextUtils.isEmpty(strOptString) || "null".equalsIgnoreCase(strOptString)) {
            return;
        }
        m.a(d.a(d.f()), "al", z.c(strOptString, cn.jiguang.commons.p000a.d$c.d));
        d.a("al", true);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!d.d()) {
                a.a("ActiveConfigManager", "Cannot request config");
                return;
            }
            String strE = d.e();
            d.c(System.currentTimeMillis());
            if (TextUtils.isEmpty(strE)) {
                return;
            }
            cn.jiguang.commons.y.a.c("ActiveConfigManager");
            JSONObject jSONObjectA = d.a(strE);
            if (jSONObjectA != null) {
                a(jSONObjectA);
            }
        } catch (Throwable unused) {
        }
    }
}

package cn.jiguang.f;

import android.os.Bundle;
import cn.jiguang.commons.p008j.c;
import cn.jiguang.w.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a implements c {
    private void a(Bundle bundle) {
        f.c("CommonCallback", "callback: " + bundle);
        if (bundle == null) {
            return;
        }
        try {
            String string = bundle.getString("action");
            if (string != null && !string.isEmpty()) {
                if ("s_c".equals(string)) {
                    cn.jiguang.i.a.a(cn.jiguang.av.c.a(), 86);
                    return;
                }
                if ("ser_done".equals(string)) {
                    boolean zB = b$a.a(cn.jiguang.av.c.a()).b();
                    f.c("CommonCallback", "ser_done:" + zB);
                    b$a.a(cn.jiguang.av.c.a()).a();
                    if (zB) {
                        return;
                    }
                    cn.jiguang.ai.a.b(cn.jiguang.av.c.a());
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // cn.jiguang.commons.p008j.c
    public void c(Bundle bundle) {
        a(bundle);
    }

    @Override // cn.jiguang.commons.p008j.c
    public void r(JSONObject jSONObject) {
        a(jSONObject);
    }

    private void a(JSONObject jSONObject) {
        try {
            cn.jiguang.z.b.a(cn.jiguang.av.c.a(), jSONObject);
        } catch (Throwable unused) {
        }
    }
}

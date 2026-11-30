package cn.jiguang.commons.H;

import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import com.amap.api.services.core.AMapException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends cn.jiguang.commons.p000a.c {
    private a() {
    }

    public static a c() {
        return a$b.a();
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        try {
            cn.jiguang.commons.p001c.g gVar = (cn.jiguang.commons.p001c.g) n.a().a(cn.jiguang.commons.p001c.g.class, AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS, z);
            if (gVar == null) {
                cn.jiguang.commons.w.a.a("JBattery", "battery info null, skip report");
                return;
            }
            JSONObject jSONObjectC = gVar.c();
            cn.jiguang.commons.w.a.a("JBattery", "battery info collected");
            p.e().a(jSONObjectC, "battery");
            super.d("JBattery");
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JBattery", "battery err:" + th.getMessage());
        }
    }

    public /* synthetic */ a(a$a a_a) {
        this();
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JBattery";
    }
}

package cn.jiguang.commons.H;

import android.text.TextUtils;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d extends cn.jiguang.commons.p000a.c {
    private d() {
    }

    public static d c() {
        return d$b.a();
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            String strD = n.a().d(1030, z);
            String strD2 = n.a().d(1031, z);
            if (TextUtils.isEmpty(strD) && TextUtils.isEmpty(strD2)) {
                cn.jiguang.commons.w.a.a("JDeviceIdMap", "no device id map data to report");
                return;
            }
            jSONObject.put("boot_id", strD);
            jSONObject.put("media_drm_id", strD2);
            cn.jiguang.commons.w.a.a("JDeviceIdMap", "report id map data success");
            p.e().a(jSONObject, "device_id_map");
            super.d("JDeviceIdMap");
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JDeviceIdMap", "id map err:" + th.getMessage());
        }
    }

    public /* synthetic */ d(d$a d_a) {
        this();
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JDeviceIdMap";
    }
}

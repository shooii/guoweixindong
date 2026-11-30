package cn.jiguang.commons.G;

import cn.jiguang.commons.bean.BleInfo;
import cn.jiguang.commons.p005g.p;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h$a implements d {
    final /* synthetic */ h a;

    public h$a(h hVar) {
        this.a = hVar;
    }

    @Override // cn.jiguang.commons.G.d
    public void a(BleInfo bleInfo) {
        String str;
        try {
            if (bleInfo == null) {
                cn.jiguang.commons.w.a.f("JBluetooth", "ble info null");
                return;
            }
            JSONObject jSONObjectA = bleInfo.a();
            if (jSONObjectA != null) {
                if (jSONObjectA.length() <= 0 || !jSONObjectA.has("pls") || jSONObjectA.getJSONArray("pls").length() <= 0) {
                    str = "ble no devices";
                } else {
                    p.e().a(jSONObjectA, "ble_info");
                    h.a(this.a, "JBluetooth");
                    str = "ble cl success";
                }
                cn.jiguang.commons.w.a.a("JBluetooth", str);
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JBluetooth", "ble report err: " + e.getMessage());
        }
    }

    @Override // cn.jiguang.commons.G.d
    public void a(String str) {
        cn.jiguang.commons.w.a.f("JBluetooth", "ble scan err: " + str);
    }
}

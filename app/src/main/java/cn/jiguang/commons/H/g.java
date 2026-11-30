package cn.jiguang.commons.H;

import android.text.TextUtils;
import cn.jiguang.commons.p001c.k;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g extends cn.jiguang.commons.p000a.c {
    private static String a;
    private static String c;

    private g() {
    }

    public static g c() {
        return g$b.a();
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        k kVar;
        String str;
        StringBuilder sb;
        try {
            String strD = n.a().d(1010, z);
            cn.jiguang.commons.w.a.a("JDeviceMac", "mac: " + strD);
            if (!TextUtils.equals(strD, a)) {
                a = strD;
                List listC = cn.jiguang.commons.I.d.c(z);
                if (listC != null && !listC.isEmpty()) {
                    Iterator it = listC.iterator();
                    k kVar2 = null;
                    k kVar3 = null;
                    while (true) {
                        if (!it.hasNext()) {
                            kVar = null;
                            break;
                        }
                        kVar = (k) it.next();
                        if (TextUtils.equals(kVar.d, "connect")) {
                            cn.jiguang.commons.w.a.a("JDeviceMac", "connect wifi: " + kVar.toString());
                            break;
                        }
                        if (TextUtils.equals(kVar.d, "strongest")) {
                            cn.jiguang.commons.w.a.a("JDeviceMac", "strongest wifi: " + kVar.toString());
                            kVar3 = kVar;
                        }
                    }
                    if (kVar != null && !TextUtils.isEmpty(kVar.c) && !TextUtils.equals(kVar.c, "<unknown ssid>") && !TextUtils.equals(kVar.c, "unknownssid")) {
                        cn.jiguang.commons.w.a.d("JDeviceMac", "use connect wifi, ssid: " + kVar.c);
                        kVar2 = kVar;
                    } else if (kVar3 != null && !TextUtils.isEmpty(kVar3.c) && !TextUtils.equals(kVar3.c, "<unknown ssid>") && !TextUtils.equals(kVar3.c, "unknownssid")) {
                        cn.jiguang.commons.w.a.d("JDeviceMac", "use strongest wifi, ssid: " + kVar3.c);
                        kVar2 = kVar3;
                    }
                    if (kVar2 == null) {
                        str = "exact wifi info null, cannot report ssid mac";
                    } else if (TextUtils.isEmpty(c) || !TextUtils.equals(c, kVar2.c)) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("tag", kVar2.d);
                            jSONObject.put("l_mac_address", strD);
                            jSONObject.put("ssid", kVar2.c);
                            cn.jiguang.commons.w.a.a("JDeviceMac", "report ssid data success");
                            p.e().a(jSONObject, "ssid_mac_info");
                            c = kVar2.c;
                            super.d("JDeviceMac");
                            return;
                        } catch (Throwable th) {
                            str = "ssid mac report err: " + th.getMessage();
                        }
                    } else {
                        sb = new StringBuilder();
                        sb.append("ssid unchanged, skip report: ");
                        sb.append(kVar2.c);
                    }
                    cn.jiguang.commons.w.a.f("JDeviceMac", str);
                    return;
                }
                cn.jiguang.commons.w.a.f("JDeviceMac", "wifi info list empty");
                return;
            }
            sb = new StringBuilder("mac unchanged, skip report: ");
            sb.append(strD);
            cn.jiguang.commons.w.a.a("JDeviceMac", sb.toString());
        } catch (Throwable th2) {
            cn.jiguang.commons.w.a.f("JDeviceMac", "ssid mac err:" + th2.getMessage());
        }
    }

    public /* synthetic */ g(g$a g_a) {
        this();
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JDeviceMac";
    }
}

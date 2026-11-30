package cn.jiguang.commons.F;

import android.text.TextUtils;
import cn.jiguang.commons.L.ah;
import cn.jiguang.commons.p001c.f;
import cn.jiguang.commons.p005g.l;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.services.core.AMapException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends cn.jiguang.commons.p000a.c {
    public static int a = 1;

    private List c(boolean z) {
        cn.jiguang.commons.w.a.a("JArp", "collectArpInfo called: isCmd=" + z);
        try {
            cn.jiguang.commons.w.a.a("JArp", "trying to get arp from proc file");
            List listA = a(1614, z);
            a = 1;
            StringBuilder sb = new StringBuilder("arp from proc: ");
            sb.append(listA != null ? listA.size() : 0);
            cn.jiguang.commons.w.a.a("JArp", sb.toString());
            if (listA != null && !listA.isEmpty()) {
                return listA;
            }
            cn.jiguang.commons.w.a.a("JArp", "proc file failed, trying neigh command");
            List listA2 = a(1613, z);
            a = 2;
            StringBuilder sb2 = new StringBuilder("arp from neigh: ");
            sb2.append(listA2 != null ? listA2.size() : 0);
            cn.jiguang.commons.w.a.a("JArp", sb2.toString());
            return listA2;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JArp", "collectArpInfo failed: " + e.getMessage());
            return null;
        }
    }

    private JSONObject d(boolean z) throws Exception {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ssid", d(1608, z));
            jSONObject.put("bssid", d(1601, z));
            jSONObject.put("local_mac", d(1010, z));
            jSONObject.put("netmask", d(1607, z));
            jSONObject.put("gateway", d(1604, z));
            jSONObject.put("dhcp", d(1609, z));
            jSONObject.put("dns", c(1603, z));
            return jSONObject;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JArp", "collectNetworkInfo failed: " + e.getMessage());
            throw e;
        }
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        cn.jiguang.commons.A.a aVarF;
        int i;
        try {
            JSONObject jSONObjectD = d(z);
            int iA = n.a().a(1605, z, 0);
            jSONObjectD.put("local_ip", ah.a(iA));
            if (l.a().a(1612)) {
                a(jSONObjectD, iA);
            }
            cn.jiguang.commons.w.a.a("JArp", "network scan completed: " + jSONObjectD.toString());
            List listC = c(z);
            if (listC == null || listC.isEmpty()) {
                cn.jiguang.commons.w.a.f("JArp", "no arp info collected");
                aVarF = cn.jiguang.commons.A.a.f();
                i = 3001;
            } else {
                cn.jiguang.commons.w.a.a("JArp", "arp info collected: " + listC.size() + " entries");
                a(jSONObjectD, listC);
                if (jSONObjectD.length() > 0) {
                    cn.jiguang.commons.w.a.a("JArp", "arp data reported success");
                    p.e().a(jSONObjectD, "mac_list");
                    cn.jiguang.commons.A.a.f().e(Integer.valueOf(AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE));
                    super.d("JArp");
                    return;
                }
                cn.jiguang.commons.w.a.f("JArp", "no valid arp info to report");
                aVarF = cn.jiguang.commons.A.a.f();
                i = 3030;
            }
            aVarF.e(i);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JArp", "arp err:" + th.getMessage());
            cn.jiguang.commons.A.a.f().e((Object) 3002);
        }
    }

    private String d(int i, boolean z) {
        return n.a().d(i, z);
    }

    public static a c() {
        return a$a.a();
    }

    private JSONArray c(int i, boolean z) {
        return (JSONArray) n.a().a(JSONArray.class, i, z);
    }

    private List a(int i, boolean z) {
        return n.a().c(i, z);
    }

    private void a(JSONObject jSONObject, int i) {
        try {
            c.a(jSONObject.optString("dhcp"), c.a(i));
            c.a(i);
            Thread.sleep(3000L);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JArp", "performNetworkScan failed: " + e.getMessage());
        }
    }

    private void a(JSONObject jSONObject, List list) {
        try {
            JSONArray jSONArray = new JSONArray();
            int i = a;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f fVar = (f) it.next();
                if (a(fVar)) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("ip", fVar.a);
                    String str = fVar.c;
                    if (str == null) {
                        str = "";
                    }
                    jSONObject2.put("mac", str);
                    jSONArray.put(jSONObject2);
                }
            }
            if (jSONArray.length() > 0) {
                if (list == a(1613, false)) {
                    i = 2;
                }
                jSONObject.put("source", i);
                jSONObject.put(JThirdPlatFormInterface.KEY_DATA, jSONArray);
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JArp", "addArpInfoToJson failed: " + e.getMessage());
        }
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JArp";
    }

    private boolean a(f fVar) {
        return (fVar == null || TextUtils.isEmpty(fVar.a)) ? false : true;
    }
}

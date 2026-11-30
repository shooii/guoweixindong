package cn.jiguang.commons.I;

import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.p001c.h;
import cn.jiguang.commons.p001c.j;
import cn.jiguang.commons.p001c.k;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.GeocodeSearch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends cn.jiguang.commons.p000a.c {
    private boolean a;
    private boolean c;
    private boolean d;

    private a() {
        this.a = false;
        this.c = false;
        this.d = false;
    }

    private boolean c(List list, List list2, j jVar, boolean z) {
        try {
            JSONObject jSONObjectA = a(list, list2, jVar, z);
            if (jSONObjectA != null && jSONObjectA.length() != 0) {
                if (jSONObjectA.has("wifi")) {
                    ArrayList arrayListA = ad.a(jSONObjectA.getJSONArray("wifi"));
                    cn.jiguang.commons.w.a.a("JLocation", "wifi split: " + arrayListA.size());
                    if (arrayListA.size() <= 1) {
                        a(jSONObjectA);
                    } else {
                        a(jSONObjectA, arrayListA, list.size());
                    }
                } else {
                    a(jSONObjectA);
                }
                super.d("JLocation");
                return true;
            }
            StringBuilder sb = new StringBuilder("no valid loc data - wifi:");
            sb.append(list != null ? list.size() : 0);
            sb.append(" cell:");
            sb.append(list2 != null ? list2.size() : 0);
            sb.append(" gps:");
            sb.append(jVar != null ? "ok" : "null");
            cn.jiguang.commons.w.a.f("JLocation", sb.toString());
            return false;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JLocation", "processAndReportLocationData err: " + e.getMessage());
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a9 A[Catch: Exception -> 0x0031, all -> 0x00f0, TryCatch #2 {Exception -> 0x0031, blocks: (B:4:0x0020, B:6:0x0025, B:10:0x0035, B:12:0x0039, B:14:0x004c, B:16:0x0057, B:18:0x005c, B:20:0x0060, B:21:0x0064, B:27:0x009d, B:28:0x00a1, B:30:0x00a9, B:32:0x00af, B:36:0x00c0, B:38:0x00ce, B:39:0x00d2, B:41:0x00e2, B:43:0x00ec, B:42:0x00e8, B:15:0x0052, B:22:0x006c, B:24:0x008a, B:26:0x0095, B:25:0x0090), top: B:49:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce A[Catch: Exception -> 0x0031, all -> 0x00f0, TryCatch #2 {Exception -> 0x0031, blocks: (B:4:0x0020, B:6:0x0025, B:10:0x0035, B:12:0x0039, B:14:0x004c, B:16:0x0057, B:18:0x005c, B:20:0x0060, B:21:0x0064, B:27:0x009d, B:28:0x00a1, B:30:0x00a9, B:32:0x00af, B:36:0x00c0, B:38:0x00ce, B:39:0x00d2, B:41:0x00e2, B:43:0x00ec, B:42:0x00e8, B:15:0x0052, B:22:0x006c, B:24:0x008a, B:26:0x0095, B:25:0x0090), top: B:49:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2 A[Catch: Exception -> 0x0031, all -> 0x00f0, TryCatch #2 {Exception -> 0x0031, blocks: (B:4:0x0020, B:6:0x0025, B:10:0x0035, B:12:0x0039, B:14:0x004c, B:16:0x0057, B:18:0x005c, B:20:0x0060, B:21:0x0064, B:27:0x009d, B:28:0x00a1, B:30:0x00a9, B:32:0x00af, B:36:0x00c0, B:38:0x00ce, B:39:0x00d2, B:41:0x00e2, B:43:0x00ec, B:42:0x00e8, B:15:0x0052, B:22:0x006c, B:24:0x008a, B:26:0x0095, B:25:0x0090), top: B:49:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e8 A[Catch: Exception -> 0x0031, all -> 0x00f0, TryCatch #2 {Exception -> 0x0031, blocks: (B:4:0x0020, B:6:0x0025, B:10:0x0035, B:12:0x0039, B:14:0x004c, B:16:0x0057, B:18:0x005c, B:20:0x0060, B:21:0x0064, B:27:0x009d, B:28:0x00a1, B:30:0x00a9, B:32:0x00af, B:36:0x00c0, B:38:0x00ce, B:39:0x00d2, B:41:0x00e2, B:43:0x00ec, B:42:0x00e8, B:15:0x0052, B:22:0x006c, B:24:0x008a, B:26:0x0095, B:25:0x0090), top: B:49:0x001e }] */
    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        List listC;
        j jVar;
        cn.jiguang.commons.A.a aVarF;
        Integer num;
        cn.jiguang.commons.A.a aVarF2;
        List listA;
        int size;
        String str;
        cn.jiguang.commons.A.a aVarF3;
        cn.jiguang.commons.A.a aVarF4;
        Integer num2;
        Integer num3 = 3001;
        Integer numValueOf = Integer.valueOf(AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE);
        try {
            if (z) {
                listA = null;
                if (this.d) {
                    cn.jiguang.commons.A.a.f().n(3003);
                    listC = d.c(z);
                } else {
                    listC = null;
                }
                if (this.a) {
                    cn.jiguang.commons.A.a.f().h((Object) 3003);
                    jVar = (j) n.a().a(j.class, 1502, z);
                    if (jVar != null) {
                        aVarF4 = cn.jiguang.commons.A.a.f();
                        num2 = numValueOf;
                    } else {
                        aVarF4 = cn.jiguang.commons.A.a.f();
                        num2 = num3;
                    }
                    aVarF4.h(num2);
                } else {
                    jVar = null;
                }
                if (this.c) {
                    aVarF2 = cn.jiguang.commons.A.a.f();
                }
                StringBuilder sb = new StringBuilder("wifi: ");
                if (listC != null) {
                    size = listC.size();
                } else {
                    size = 0;
                }
                sb.append(size);
                cn.jiguang.commons.w.a.a("JLocation", sb.toString());
                if (jVar != null) {
                    str = "ok";
                } else {
                    str = "null";
                }
                cn.jiguang.commons.w.a.a("JLocation", "gps: ".concat(str));
                StringBuilder sb2 = new StringBuilder("cell: ");
                sb2.append(listA != null ? listA.size() : 0);
                cn.jiguang.commons.w.a.a("JLocation", sb2.toString());
                if (c(listC, listA, jVar, z)) {
                    aVarF3 = cn.jiguang.commons.A.a.f();
                    num3 = numValueOf;
                } else {
                    aVarF3 = cn.jiguang.commons.A.a.f();
                }
                aVarF3.j(num3);
            }
            cn.jiguang.commons.A.a.f().n(3003);
            listC = d.c(z);
            cn.jiguang.commons.A.a.f().h((Object) 3003);
            jVar = (j) n.a().a(j.class, 1502, z);
            if (jVar != null) {
                aVarF = cn.jiguang.commons.A.a.f();
                num = numValueOf;
            } else {
                aVarF = cn.jiguang.commons.A.a.f();
                num = num3;
            }
            aVarF.h(num);
            aVarF2 = cn.jiguang.commons.A.a.f();
            aVarF2.f((Object) 3003);
            listA = c.a().a(z);
            StringBuilder sb3 = new StringBuilder("wifi: ");
            if (listC != null) {
                size = listC.size();
            } else {
                size = 0;
            }
            sb3.append(size);
            cn.jiguang.commons.w.a.a("JLocation", sb3.toString());
            if (jVar != null) {
                str = "ok";
            } else {
                str = "null";
            }
            cn.jiguang.commons.w.a.a("JLocation", "gps: ".concat(str));
            StringBuilder sb4 = new StringBuilder("cell: ");
            sb4.append(listA != null ? listA.size() : 0);
            cn.jiguang.commons.w.a.a("JLocation", sb4.toString());
            if (c(listC, listA, jVar, z)) {
                aVarF3 = cn.jiguang.commons.A.a.f();
                num3 = numValueOf;
            } else {
                aVarF3 = cn.jiguang.commons.A.a.f();
            }
            aVarF3.j(num3);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JLocation", "loc err: " + e.getMessage());
            cn.jiguang.commons.A.a.f().j(3002);
        }
    }

    public /* synthetic */ a(a$a a_a) {
        this();
    }

    private JSONArray c(List list) {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                if (kVar != null) {
                    JSONObject jSONObject = new JSONObject();
                    a(jSONObject, "itime", Long.valueOf(kVar.a));
                    a(jSONObject, "tag", kVar.d);
                    String str = kVar.c;
                    if (str == null) {
                        str = "<unknown ssid>";
                    }
                    a(jSONObject, "ssid", str);
                    a(jSONObject, "mac_address", kVar.f);
                    a(jSONObject, "signal_strength", Integer.valueOf(kVar.e));
                    a(jSONObject, "age", (Object) 0);
                    jSONArray.put(jSONObject);
                }
            }
            return jSONArray;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JLocation", "buildWifiJsonArray err: " + e.getMessage());
            return jSONArray;
        }
    }

    public static a c() {
        return a$b.a();
    }

    private JSONArray a(j jVar) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            a(jSONObject, "itime", Long.valueOf(jVar.a));
            a(jSONObject, "tag", jVar.d);
            a(jSONObject, "lat", Double.valueOf(jVar.e));
            a(jSONObject, "lng", Double.valueOf(jVar.f));
            a(jSONObject, "alt", Double.valueOf(jVar.g));
            a(jSONObject, "bear", Double.valueOf(jVar.h));
            a(jSONObject, "acc", Double.valueOf(jVar.i));
            jSONArray.put(jSONObject);
            return jSONArray;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JLocation", "buildGpsJsonArray err: " + e.getMessage());
            return jSONArray;
        }
    }

    private JSONArray a(List list) {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if (hVar != null) {
                    JSONObject jSONObject = new JSONObject();
                    a(jSONObject, "itime", Long.valueOf(p.e().k()));
                    a(jSONObject, "radio_type", hVar.i);
                    a(jSONObject, "generation", hVar.h);
                    a(jSONObject, "carrier", hVar.g);
                    a(jSONObject, "mobile_country_code", Integer.valueOf(hVar.d));
                    a(jSONObject, "mobile_network_code", Integer.valueOf(hVar.e));
                    a(jSONObject, "signal_strength", Integer.valueOf(hVar.j));
                    a(jSONObject, "cell_id", Long.valueOf(hVar.a));
                    a(jSONObject, "location_area_code", Integer.valueOf(hVar.c));
                    jSONArray.put(jSONObject);
                }
            }
            return jSONArray;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JLocation", "buildCellJsonArray err: " + e.getMessage());
            return jSONArray;
        }
    }

    private JSONObject a(List list, List list2, j jVar, boolean z) {
        JSONObject jSONObject = new JSONObject();
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    JSONArray jSONArrayC = c(list);
                    if (jSONArrayC.length() > 0) {
                        jSONObject.put("wifi", jSONArrayC);
                    }
                }
            } catch (Exception e) {
                cn.jiguang.commons.w.a.f("JLocation", "buildCompleteLocationData err: " + e.getMessage());
                return jSONObject;
            }
        }
        if (list2 != null) {
            JSONArray jSONArrayA = a(list2);
            if (jSONArrayA.length() > 0) {
                jSONObject.put("cell", jSONArrayA);
            }
        }
        if (jVar != null) {
            JSONArray jSONArrayA2 = a(jVar);
            if (jSONArrayA2.length() > 0) {
                jSONObject.put(GeocodeSearch.GPS, jSONArrayA2);
            }
        }
        if (jSONObject.length() > 0) {
            a(jSONObject, z);
        }
        return jSONObject;
    }

    private void a(JSONObject jSONObject) {
        try {
            cn.jiguang.commons.w.a.a("JLocation", "report loc data success");
            p.e().a(jSONObject, "loc_info");
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JLocation", "reportLocationData err: " + e.getMessage());
        }
    }

    private void a(JSONObject jSONObject, String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        try {
            jSONObject.put(str, obj);
        } catch (Exception unused) {
        }
    }

    private void a(JSONObject jSONObject, ArrayList arrayList, int i) {
        int i2 = 0;
        while (i2 < arrayList.size()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                a(jSONObject, jSONObject2);
                jSONObject2.put("wifi", arrayList.get(i2));
                int i3 = i2 + 1;
                jSONObject2.put("wifi_slice_index", i3);
                jSONObject2.put("wifi_slice_count", arrayList.size());
                jSONObject2.put("wifi_total_count", i);
                a(jSONObject2);
                cn.jiguang.commons.w.a.a("JLocation", String.format("wifi slice: %d/%d, count: %d", Integer.valueOf(i3), Integer.valueOf(arrayList.size()), Integer.valueOf(((JSONArray) arrayList.get(i2)).length())));
                i2 = i3;
            } catch (Exception e) {
                cn.jiguang.commons.w.a.f("JLocation", "wifi split err: " + e.getMessage());
                return;
            }
        }
    }

    private void a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!"wifi".equals(next)) {
                    jSONObject2.put(next, jSONObject.get(next));
                }
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JLocation", "copyNonWifiData err: " + e.getMessage());
        }
    }

    private void a(JSONObject jSONObject, boolean z) {
        try {
            n nVarA = n.a();
            a(jSONObject, "network_type", nVarA.d(1504, z));
            a(jSONObject, "local_dns", nVarA.d(1503, z));
            a(jSONObject, "ipv6", nVarA.d(2800, z));
            a(jSONObject, "ip2", nVarA.d(2801, z));
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JLocation", "addNetworkInfo err: " + e.getMessage());
        }
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JLocation";
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z, JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
            int iOptInt = jSONObject.optInt("cmd");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            if (iOptInt == 5) {
                int iOptInt2 = jSONObjectOptJSONObject.optInt("en_config", 0);
                this.a = (iOptInt2 & 1) != 0;
                this.c = (iOptInt2 & 2) != 0;
                this.d = (iOptInt2 & 4) != 0;
                cn.jiguang.commons.w.a.a("JLocation", "gps: " + this.a + " cell: " + this.c + " wifi: " + this.d);
            }
            a(z);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JLocation", "doBusiness with command err: " + th.getMessage());
        }
    }
}

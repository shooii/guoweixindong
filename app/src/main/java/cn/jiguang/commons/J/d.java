package cn.jiguang.commons.J;

import android.net.wifi.ScanResult;
import android.telephony.CellInfo;
import android.telephony.NeighboringCellInfo;
import android.text.TextUtils;
import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.L.ae;
import cn.jiguang.commons.p000a.c;
import cn.jiguang.commons.p001c.h;
import cn.jiguang.commons.p001c.m;
import cn.jiguang.commons.p005g.l;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d extends c {
    private d() {
    }

    private void a(m mVar, boolean z, f fVar) throws Throwable {
        int i;
        cn.jiguang.commons.A.a aVarF;
        h hVarA;
        cn.jiguang.commons.A.a aVarF2;
        int i2;
        int iValueOf = 3001;
        cn.jiguang.commons.A.a.f().g((Object) 3003);
        int i3 = 4;
        if (mVar.d("cell_enabled")) {
            try {
                if (a("last_cell_collection_time", mVar, "cell_interval")) {
                    try {
                        List<CellInfo> listC = n.a().c(1501, z);
                        if (listC != null && !listC.isEmpty()) {
                            String strD = n.a().d(1506, z);
                            cn.jiguang.commons.w.a.a("JLocationv2", "network operator:" + strD);
                            String strD2 = n.a().d(1507, z);
                            List<NeighboringCellInfo> listH = ae.h();
                            StringBuilder sb = new StringBuilder();
                            if (listH != null) {
                                try {
                                    if (!listH.isEmpty()) {
                                        for (NeighboringCellInfo neighboringCellInfo : listH) {
                                            if (neighboringCellInfo != null) {
                                                if (sb.length() > 0) {
                                                    sb.append(",");
                                                }
                                                sb.append(neighboringCellInfo.getCid());
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    i = i3;
                                }
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            for (CellInfo cellInfo : listC) {
                                if (cellInfo != null && (hVarA = cn.jiguang.commons.L.f.a(cellInfo)) != null) {
                                    if (TextUtils.equals(hVarA.f, strD)) {
                                        hVarA.g = strD2;
                                    }
                                    Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                                    Integer numValueOf = Integer.valueOf(hVarA.d);
                                    Integer numValueOf2 = Integer.valueOf(hVarA.c);
                                    Integer numValueOf3 = Integer.valueOf(hVarA.e);
                                    String str = strD2;
                                    String str2 = strD;
                                    Long lValueOf2 = Long.valueOf(hVarA.a);
                                    String str3 = hVarA.i;
                                    String lowerCase = str3 != null ? str3.toLowerCase() : "";
                                    String str4 = hVarA.h;
                                    String lowerCase2 = str4 != null ? str4.toLowerCase() : "";
                                    String str5 = hVarA.g;
                                    fVar.a(String.format("%d|%d|%d|%d|%d|%s|%s|%s|%s", lValueOf, numValueOf, numValueOf2, numValueOf3, lValueOf2, lowerCase, lowerCase2, str5 != null ? str5 : "", sb.toString()));
                                    cn.jiguang.commons.w.a.a("JLocationv2", "cell data formatted");
                                    strD = str2;
                                    strD2 = str;
                                    i3 = 4;
                                }
                            }
                            JSONArray jSONArray = fVar.d;
                            if (jSONArray == null || jSONArray.length() <= 0) {
                                aVarF = cn.jiguang.commons.A.a.f();
                            } else {
                                aVarF = cn.jiguang.commons.A.a.f();
                                iValueOf = Integer.valueOf(AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE);
                            }
                            aVarF.g(iValueOf);
                            a(4, z, fVar);
                            return;
                        }
                        cn.jiguang.commons.w.a.a("JLocationv2", "no cell info");
                        cn.jiguang.commons.A.a.f().g((Object) 3001);
                        a(4, z, fVar);
                        return;
                    } catch (Exception e) {
                        cn.jiguang.commons.w.a.c("JLocationv2", "cell err:" + e.getMessage());
                        cn.jiguang.commons.A.a.f().g((Object) 3002);
                        a(4, z, fVar);
                        return;
                    }
                }
                cn.jiguang.commons.w.a.a("JLocationv2", "cell skip by interval");
                aVarF2 = cn.jiguang.commons.A.a.f();
                i2 = 3037;
            } catch (Throwable th2) {
                th = th2;
                i = 4;
            }
            a(i, z, fVar);
            throw th;
        }
        cn.jiguang.commons.w.a.a("JLocationv2", "cell disabled by config");
        aVarF2 = cn.jiguang.commons.A.a.f();
        i2 = 3036;
        aVarF2.g(Integer.valueOf(i2));
        a(4, z, fVar);
    }

    private List c(m mVar, List list) {
        String str;
        String str2;
        String str3 = "";
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    int iC = mVar.c("wifi_min_level");
                    if (iC >= 0) {
                        cn.jiguang.commons.w.a.f("JLocationv2", "wifi:srv_cfg_err:level=" + iC + " (expect<0),fallback=-90");
                        iC = -90;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ScanResult scanResult = (ScanResult) it.next();
                        if (scanResult != null && scanResult.level >= iC) {
                            arrayList2.add(scanResult);
                        }
                    }
                    cn.jiguang.commons.w.a.a("JLocationv2", "wifi:flt=" + arrayList2.size());
                    if (arrayList2.isEmpty()) {
                        cn.jiguang.commons.w.a.f("JLocationv2", "wifi:all_weak");
                        cn.jiguang.commons.A.a.f().o(3040);
                        return arrayList;
                    }
                    Collections.sort(arrayList2, new d$e(this, null));
                    StringBuilder sb = new StringBuilder();
                    int iC2 = mVar.c("wifi_count");
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        ScanResult scanResult2 = (ScanResult) obj;
                        if (i >= iC2) {
                            break;
                        }
                        try {
                            long j = Long.parseLong(scanResult2.BSSID.replace(":", str3), 16);
                            if (j == 0) {
                                str2 = str3;
                            } else {
                                arrayList3.add(Long.valueOf(j));
                                str2 = str3;
                                String str4 = String.format("%s#%s#%d#%s#%d%s", scanResult2.SSID, scanResult2.BSSID, Integer.valueOf(scanResult2.level), scanResult2.capabilities, Long.valueOf(System.currentTimeMillis()), i == 0 ? "#strongest" : str2);
                                if (sb.length() > 0) {
                                    sb.append(",");
                                }
                                sb.append(str4);
                                i++;
                            }
                        } catch (NumberFormatException unused) {
                            str2 = str3;
                            cn.jiguang.commons.w.a.f("JLocationv2", "wifi:bad_bssid:" + scanResult2.BSSID);
                        }
                        str3 = str2;
                    }
                    cn.jiguang.commons.w.a.a("JLocationv2", "wifi:valid=" + arrayList3.size());
                    if (arrayList3.isEmpty()) {
                        str = "wifi:no_valid_bssid";
                    } else {
                        Collections.sort(arrayList3, new d$d(this, null));
                        List listA = mVar.a();
                        if (listA != null && !listA.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList4.retainAll(listA);
                            int size2 = 100 - ((arrayList4.size() * 100) / arrayList3.size());
                            int iC3 = mVar.c("new_wifi_percent");
                            cn.jiguang.commons.w.a.a("JLocationv2", "wifi:chg=" + size2 + "%,thresh=" + iC3 + "%,new=" + arrayList3.size() + ",cache=" + listA.size() + ",inter=" + arrayList4.size());
                            if (size2 < iC3) {
                                cn.jiguang.commons.w.a.a("JLocationv2", "wifi:skip:chg_low");
                                cn.jiguang.commons.A.a.f().o(3041);
                            }
                            return arrayList;
                        }
                        mVar.a(arrayList3);
                        if (sb.length() > 0) {
                            arrayList.add(sb.toString());
                            str = "wifi:add:ok";
                        } else {
                            str = "wifi:builder_empty";
                        }
                    }
                    cn.jiguang.commons.w.a.a("JLocationv2", str);
                    return arrayList;
                }
            } catch (Exception e) {
                cn.jiguang.commons.w.a.c("JLocationv2", "wifi:err:" + e.getMessage());
            }
        }
        cn.jiguang.commons.w.a.a("JLocationv2", "wifi:empty");
        return arrayList;
    }

    private void d(m mVar, boolean z, f fVar) {
        cn.jiguang.commons.A.a aVarF;
        cn.jiguang.commons.A.a aVarF2;
        int i;
        int iValueOf = 3001;
        cn.jiguang.commons.A.a.f().o(3003);
        if (!mVar.d("wifi_enabled")) {
            cn.jiguang.commons.w.a.a("JLocationv2", "wifi disabled by config");
            aVarF2 = cn.jiguang.commons.A.a.f();
            i = 3036;
        } else {
            if (a("last_wifi_collection_time", mVar, "wifi_interval")) {
                try {
                    List listC = n.a().c(1505, z);
                    StringBuilder sb = new StringBuilder("wifi scan results:");
                    sb.append(listC != null ? listC.size() : 0);
                    cn.jiguang.commons.w.a.a("JLocationv2", sb.toString());
                    if (listC != null && !listC.isEmpty()) {
                        List listC2 = c(mVar, listC);
                        if (listC2 == null || listC2.isEmpty()) {
                            cn.jiguang.commons.w.a.a("JLocationv2", "wifi:no_data_to_add");
                            aVarF = cn.jiguang.commons.A.a.f();
                        } else {
                            Iterator it = listC2.iterator();
                            while (it.hasNext()) {
                                fVar.d((String) it.next());
                            }
                            cn.jiguang.commons.w.a.a("JLocationv2", "wifi data collected:" + listC2.size() + " entries");
                            aVarF = cn.jiguang.commons.A.a.f();
                            iValueOf = Integer.valueOf(AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE);
                        }
                        aVarF.o(iValueOf);
                        a(1, z, fVar);
                        return;
                    }
                    cn.jiguang.commons.w.a.a("JLocationv2", "wifi scan empty");
                    cn.jiguang.commons.A.a.f().o(3001);
                    a(1, z, fVar);
                    return;
                } catch (Throwable th) {
                    try {
                        cn.jiguang.commons.w.a.c("JLocationv2", "wifi err:" + th.getMessage());
                        cn.jiguang.commons.A.a.f().o(3002);
                        return;
                    } finally {
                        a(1, z, fVar);
                    }
                }
            }
            cn.jiguang.commons.w.a.a("JLocationv2", "wifi skip by interval");
            aVarF2 = cn.jiguang.commons.A.a.f();
            i = 3037;
        }
        aVarF2.o(Integer.valueOf(i));
        a(1, z, fVar);
    }

    public /* synthetic */ d(d$a d_a) {
        this();
    }

    public static /* synthetic */ void d(d dVar, m mVar, boolean z, f fVar) throws Throwable {
        dVar.a(mVar, z, fVar);
    }

    private void a(int i, boolean z, f fVar) {
        try {
            int iA = fVar.a(i);
            cn.jiguang.commons.w.a.a("JLocationv2", "data collected - type:" + i + ", status:" + iA + "/7");
            if (iA == 7) {
                try {
                    JSONObject jSONObjectA = fVar.a();
                    if (jSONObjectA.length() <= 0) {
                        cn.jiguang.commons.w.a.a("JLocationv2", "no v2 data to report");
                        cn.jiguang.commons.A.a.f().k(3001);
                        return;
                    }
                    try {
                        String strD = n.a().d(2800, z);
                        String strD2 = n.a().d(2801, z);
                        if (!TextUtils.isEmpty(strD)) {
                            jSONObjectA.put("ipv6", strD);
                        }
                        if (!TextUtils.isEmpty(strD2)) {
                            jSONObjectA.put("ip2", strD2);
                        }
                    } catch (Throwable unused) {
                    }
                    cn.jiguang.commons.w.a.a("JLocationv2", "all data collected");
                    cn.jiguang.commons.A.a.f().k(Integer.valueOf(AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE));
                    p.e().a(jSONObjectA, "loc_info_v2");
                    super.d("JLocationv2");
                } catch (Exception e) {
                    cn.jiguang.commons.w.a.c("JLocationv2", "output final data err:" + e.getMessage());
                    cn.jiguang.commons.A.a.f().k(3002);
                }
            }
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.c("JLocationv2", "on data collected err - type:" + i + ", err:" + th.getMessage());
            cn.jiguang.commons.A.a.f().k(3002);
        }
    }

    public static /* synthetic */ void a(d dVar, int i, boolean z, f fVar) {
        dVar.a(i, z, fVar);
    }

    public static /* synthetic */ void a(d dVar, m mVar, boolean z, f fVar) {
        dVar.d(mVar, z, fVar);
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JLocationv2";
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        try {
            e.i().c(new d$b(this, z));
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JLocationv2", "v2 doBusiness err:" + th.getMessage());
            cn.jiguang.commons.A.a.f().k(3002);
        }
    }

    public static /* synthetic */ boolean a(d dVar, m mVar, List list) {
        return dVar.a(mVar, list);
    }

    private boolean a(m mVar, List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                cn.jiguang.commons.p001c.e eVar = (cn.jiguang.commons.p001c.e) it.next();
                if (eVar != null) {
                    if (mVar.e(eVar.c)) {
                        return true;
                    }
                    String[] strArr = eVar.n;
                    if (strArr != null) {
                        for (String str : strArr) {
                            if (mVar.f(str)) {
                                return true;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }

    private boolean a(String str, m mVar, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jA = ac.a().a(str, 0L);
        long jA2 = mVar.a(str2);
        if (jA != 0 && Math.abs(jCurrentTimeMillis - jA) < jA2) {
            cn.jiguang.commons.w.a.a("JLocationv2", "skip collection - key:" + str + ", type:" + str2);
            return false;
        }
        ac.a().c(str, jCurrentTimeMillis);
        cn.jiguang.commons.w.a.a("JLocationv2", "interval reached - key:" + str + ", type:" + str2);
        return true;
    }

    public static d c() {
        return d$c.a();
    }

    public static /* synthetic */ void c(d dVar, m mVar, boolean z, f fVar) {
        dVar.c(mVar, z, fVar);
    }

    private void c(m mVar, boolean z, f fVar) {
        cn.jiguang.commons.A.a.f().i(3003);
        if (!mVar.d("gps_enabled")) {
            cn.jiguang.commons.w.a.a("JLocationv2", "gps disabled by config");
            cn.jiguang.commons.A.a.f().i(3036);
            a(2, z, fVar);
        } else if (!a("last_gps_collection_time", mVar, "gps_interval")) {
            cn.jiguang.commons.w.a.a("JLocationv2", "gps skip by interval");
            cn.jiguang.commons.A.a.f().i(3037);
            a(2, z, fVar);
        } else if (l.a().a(1502)) {
            a.e().c(mVar, new d$a(this, fVar, z));
        } else {
            cn.jiguang.commons.w.a.a("JLocationv2", "gps disabled by controller");
            a(2, z, fVar);
        }
    }
}

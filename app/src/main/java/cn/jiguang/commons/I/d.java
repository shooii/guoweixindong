package cn.jiguang.commons.I;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.text.TextUtils;
import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.p001c.k;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class d {
    private static List a = new ArrayList();

    private static void a(boolean z, String str, String str2) {
        String str3;
        try {
            cn.jiguang.commons.w.a.a("JLocationWifi", "get current wifi");
            if (str == null) {
                try {
                    str = n.a().d(1608, z);
                } catch (Exception e) {
                    cn.jiguang.commons.w.a.f("JLocationWifi", "ssid err: " + e.getMessage());
                }
            }
            cn.jiguang.commons.w.a.a("JLocationWifi", "ssid: ".concat(str != null ? "ok" : "null"));
            if (str2 == null) {
                try {
                    str2 = n.a().d(1601, z);
                } catch (Exception e2) {
                    cn.jiguang.commons.w.a.f("JLocationWifi", "bssid err: " + e2.getMessage());
                }
            }
            cn.jiguang.commons.w.a.a("JLocationWifi", "bssid: ".concat(str2 != null ? "ok" : "null"));
            int i = -1;
            try {
                int iA = n.a().a(1610, z, -1);
                cn.jiguang.commons.w.a.a("JLocationWifi", "signal: " + iA);
                i = iA;
            } catch (Exception e3) {
                cn.jiguang.commons.w.a.f("JLocationWifi", "signal err: " + e3.getMessage());
            }
            if (TextUtils.isEmpty(str) || "<unknown ssid>".equals(str) || "unknownssid".equals(str)) {
                cn.jiguang.commons.w.a.a("JLocationWifi", "ssid empty, try config");
                str = a(z);
            }
            if (TextUtils.isEmpty(str) || "<unknown ssid>".equals(str) || "unknownssid".equals(str)) {
                str3 = "ssid still empty";
            } else {
                if (!TextUtils.isEmpty(str2)) {
                    k kVar = new k();
                    kVar.a = p.e().k();
                    kVar.c = str;
                    kVar.f = str2;
                    kVar.e = i;
                    kVar.d = "strongest";
                    a.add(kVar);
                    cn.jiguang.commons.w.a.d("JLocationWifi", "wifi added: " + str + " " + str2 + " " + i);
                    return;
                }
                str3 = "bssid empty";
            }
            cn.jiguang.commons.w.a.f("JLocationWifi", str3);
        } catch (Exception e4) {
            cn.jiguang.commons.w.a.c("JLocationWifi", "current wifi err: " + e4.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00f0  */
    public static List c(boolean z) {
        List list;
        cn.jiguang.commons.A.a aVarF;
        int i;
        String strD;
        String strD2;
        String str;
        a.clear();
        try {
            List listC = n.a().c(1505, z);
            try {
                strD = n.a().d(1608, z);
                try {
                    cn.jiguang.commons.w.a.a("JLocationWifi", "ssid: ".concat(strD != null ? "ok" : "null"));
                } catch (Exception e) {
                    e = e;
                    cn.jiguang.commons.w.a.f("JLocationWifi", "ssid err: " + e.getMessage());
                }
            } catch (Exception e2) {
                e = e2;
                strD = null;
            }
            try {
                strD2 = n.a().d(1601, z);
                try {
                    cn.jiguang.commons.w.a.a("JLocationWifi", "bssid: ".concat(strD2 != null ? "ok" : "null"));
                } catch (Exception e3) {
                    e = e3;
                    cn.jiguang.commons.w.a.f("JLocationWifi", "bssid err: " + e.getMessage());
                }
            } catch (Exception e4) {
                e = e4;
                strD2 = null;
            }
            if (listC != null && !listC.isEmpty()) {
                int iA = a(listC, strD, strD2);
                cn.jiguang.commons.w.a.a("JLocationWifi", "wifi scan: " + listC.size() + ", processed: " + iA);
                if (iA <= 0) {
                    str = "wifi scan all filtered, try current wifi";
                }
                list = a;
                if (list != null || list.size() <= 0) {
                    aVarF = cn.jiguang.commons.A.a.f();
                    i = 3001;
                } else {
                    aVarF = cn.jiguang.commons.A.a.f();
                    i = AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE;
                }
                aVarF.n(Integer.valueOf(i));
                return a;
            }
            str = "wifi scan empty";
            cn.jiguang.commons.w.a.a("JLocationWifi", str);
            a(z, strD, strD2);
        } catch (Exception e5) {
            cn.jiguang.commons.w.a.c("JLocationWifi", "wifi list err: " + e5.getMessage());
            cn.jiguang.commons.A.a.f().n(3002);
            a(z, (String) null, (String) null);
        }
        list = a;
        if (list != null) {
            aVarF = cn.jiguang.commons.A.a.f();
            i = 3001;
        } else {
            aVarF = cn.jiguang.commons.A.a.f();
            i = 3001;
        }
        aVarF.n(Integer.valueOf(i));
        return a;
    }

    private static String a(boolean z) {
        try {
            try {
                List<WifiConfiguration> listC = n.a().c(1508, z);
                if (listC == null || listC.isEmpty()) {
                    cn.jiguang.commons.w.a.f("JLocationWifi", "no wifi config");
                    return null;
                }
                try {
                    int iA = n.a().a(1611, z, -1);
                    if (iA == -1) {
                        cn.jiguang.commons.w.a.f("JLocationWifi", "invalid net id: " + iA);
                        return null;
                    }
                    cn.jiguang.commons.w.a.a("JLocationWifi", "search net id " + iA + " in " + listC.size());
                    for (WifiConfiguration wifiConfiguration : listC) {
                        if (wifiConfiguration != null && wifiConfiguration.networkId == iA) {
                            String str = wifiConfiguration.SSID;
                            if (!TextUtils.isEmpty(str)) {
                                cn.jiguang.commons.w.a.a("JLocationWifi", "found wifi config: " + str);
                                return ad.c(str);
                            }
                        }
                    }
                    cn.jiguang.commons.w.a.f("JLocationWifi", "no match net id: " + iA);
                    return null;
                } catch (Exception e) {
                    cn.jiguang.commons.w.a.f("JLocationWifi", "net id err: " + e.getMessage());
                    return null;
                }
            } catch (Exception e2) {
                cn.jiguang.commons.w.a.f("JLocationWifi", "wifi config err: " + e2.getMessage());
                return null;
            }
        } catch (Exception e3) {
            cn.jiguang.commons.w.a.c("JLocationWifi", "wifi config ssid err: " + e3.getMessage());
            return null;
        }
    }

    private static int a(List list, String str, String str2) {
        String str3;
        Collections.sort(list, new d$a());
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            ScanResult scanResult = (ScanResult) list.get(i2);
            if (scanResult != null) {
                try {
                    String strC = ad.c(scanResult.SSID);
                    if (TextUtils.isEmpty(strC) || "<unknown ssid>".equals(strC) || "unknownssid".equals(strC)) {
                        str3 = "skip invalid ssid: " + strC;
                    } else {
                        k kVar = new k();
                        kVar.a = p.e().k();
                        kVar.c = strC;
                        String str4 = "connect";
                        if (i2 != 0) {
                            if (!TextUtils.equals(strC, str) || !TextUtils.equals(scanResult.BSSID, str2)) {
                                kVar.d = null;
                            }
                            kVar.e = scanResult.level;
                            kVar.f = scanResult.BSSID;
                            a.add(kVar);
                            i++;
                            str3 = "added wifi: " + strC + " " + scanResult.BSSID + " " + scanResult.level;
                        } else if (!TextUtils.equals(strC, str) || !TextUtils.equals(scanResult.BSSID, str2)) {
                            str4 = "strongest";
                        }
                        kVar.d = str4;
                        kVar.e = scanResult.level;
                        kVar.f = scanResult.BSSID;
                        a.add(kVar);
                        i++;
                        str3 = "added wifi: " + strC + " " + scanResult.BSSID + " " + scanResult.level;
                    }
                    cn.jiguang.commons.w.a.a("JLocationWifi", str3);
                } catch (Exception e) {
                    cn.jiguang.commons.w.a.f("JLocationWifi", "scan err " + i2 + ": " + e.getMessage());
                }
            }
        }
        return i;
    }
}

package cn.jiguang.commons.L;

import android.net.DhcpInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build$VERSION;
import android.text.TextUtils;
import com.bluetrum.utils.BluetoothUtils;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ah {
    private static WifiManager a;

    private static List a(List list) {
        String str;
        String str2;
        String str3;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ScanResult scanResult = (ScanResult) it.next();
            if (scanResult != null && (str = scanResult.SSID) != null && !TextUtils.isEmpty(str) && !scanResult.SSID.equals("<unknown ssid>") && (str2 = scanResult.BSSID) != null && !TextUtils.isEmpty(str2)) {
                if (hashSet.contains(scanResult.BSSID)) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ScanResult scanResult2 = (ScanResult) arrayList.get(i);
                        if (scanResult.BSSID.equals(scanResult2.BSSID)) {
                            if (scanResult.level <= scanResult2.level) {
                                break;
                            }
                            arrayList.set(i, scanResult);
                            break;
                        }
                    }
                } else {
                    int i2 = scanResult.level;
                    if (i2 < -100 || i2 > 0) {
                        str3 = "scan:filter:invalid_signal";
                        cn.jiguang.commons.w.a.a("WifiUtils", str3);
                    } else if (scanResult.frequency <= 0) {
                        str3 = "scan:filter:invalid_freq";
                        cn.jiguang.commons.w.a.a("WifiUtils", str3);
                    } else {
                        arrayList.add(scanResult);
                        hashSet.add(scanResult.BSSID);
                    }
                }
            }
        }
        return arrayList;
    }

    public static DhcpInfo c() {
        if (u() == null) {
            return null;
        }
        try {
            return (DhcpInfo) cn.jiguang.commons.p005g.n.a().a(DhcpInfo.class, 1602);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "dhcp:err:" + e.getMessage());
            return null;
        }
    }

    public static String d() {
        DhcpInfo dhcpInfoC = c();
        if (dhcpInfoC != null) {
            return a(dhcpInfoC.dns1);
        }
        return null;
    }

    public static String e() {
        DhcpInfo dhcpInfoC = c();
        if (dhcpInfoC != null) {
            return a(dhcpInfoC.dns2);
        }
        return null;
    }

    public static String f() {
        DhcpInfo dhcpInfoC = c();
        if (dhcpInfoC != null) {
            return a(dhcpInfoC.gateway);
        }
        return null;
    }

    public static int g() {
        DhcpInfo dhcpInfoC = c();
        if (dhcpInfoC != null) {
            return dhcpInfoC.ipAddress;
        }
        return -1;
    }

    public static String h() {
        try {
            boolean zE = g.e();
            boolean zG = g.g();
            if (!zE && !zG) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList list = Collections.list(NetworkInterface.getNetworkInterfaces());
            int size = list.size();
            int i = 0;
            while (i < size) {
                Object obj = list.get(i);
                i++;
                NetworkInterface networkInterface = (NetworkInterface) obj;
                String lowerCase = networkInterface.getName().toLowerCase();
                if ((zE && (lowerCase.contains("rmnet") || lowerCase.contains("ccmni"))) || (zG && lowerCase.contains("wlan0"))) {
                    List<InterfaceAddress> interfaceAddresses = networkInterface.getInterfaceAddresses();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<InterfaceAddress> it = interfaceAddresses.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        InetAddress address = it.next().getAddress();
                        if (!address.isLoopbackAddress()) {
                            if (address instanceof Inet6Address) {
                                arrayList3.add(address.getHostAddress());
                            } else if (address instanceof Inet4Address) {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        if (zE) {
                            arrayList.addAll(arrayList3);
                        }
                        if (zG) {
                            arrayList2.addAll(arrayList3);
                        }
                    }
                }
            }
            if (zE && !arrayList.isEmpty()) {
                return String.join("&", arrayList);
            }
            if (!zG || arrayList2.isEmpty()) {
                return null;
            }
            return String.join("&", arrayList2);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("WifiUtils", "ipv6:err:" + th.getMessage());
            return null;
        }
    }

    public static String i() {
        String strK = k();
        if (TextUtils.isEmpty(strK)) {
            strK = j();
        }
        return !ad.g(strK) ? "" : strK;
    }

    public static String j() {
        try {
            List<NetworkInterface> listL = l();
            if (listL != null && !listL.isEmpty()) {
                for (NetworkInterface networkInterface : listL) {
                    if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                        byte[] hardwareAddress = networkInterface.getHardwareAddress();
                        if (hardwareAddress == null) {
                            return null;
                        }
                        StringBuilder sb = new StringBuilder();
                        for (byte b : hardwareAddress) {
                            sb.append(String.format("%02X:", Byte.valueOf(b)));
                        }
                        if (sb.length() > 0) {
                            sb.deleteCharAt(sb.length() - 1);
                        }
                        return sb.toString();
                    }
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "mac:err:" + e.getMessage());
        }
    }

    public static String k() {
        return null;
    }

    public static List l() {
        try {
            return Collections.list(NetworkInterface.getNetworkInterfaces());
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "net:err:interfaces:" + e.getMessage());
            return Collections.EMPTY_LIST;
        }
    }

    public static String m() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return "";
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "ip:err:" + e.getMessage());
            return "";
        }
    }

    public static List n() {
        try {
            WifiManager wifiManagerU = u();
            if (wifiManagerU == null) {
                cn.jiguang.commons.w.a.f("WifiUtils", "scan:err:no_manager");
                cn.jiguang.commons.A.a.f().n(3022);
                return null;
            }
            if (!y()) {
                cn.jiguang.commons.w.a.f("WifiUtils", "scan:err:wifi_disabled");
                cn.jiguang.commons.A.a.f().n(3023);
                return null;
            }
            if (!z()) {
                cn.jiguang.commons.A.a.f().n(3018);
                return null;
            }
            if (!q.g().i()) {
                cn.jiguang.commons.w.a.f("WifiUtils", "scan:err:loc_disabled");
                cn.jiguang.commons.A.a.f().n(3024);
                return null;
            }
            List<ScanResult> scanResults = wifiManagerU.getScanResults();
            if (scanResults == null) {
                cn.jiguang.commons.w.a.f("WifiUtils", "scan:err:null_results");
                return null;
            }
            if (scanResults.isEmpty()) {
                cn.jiguang.commons.w.a.a("WifiUtils", "scan:empty");
                return scanResults;
            }
            List listA = a(scanResults);
            if (!listA.isEmpty()) {
                c(listA);
            }
            return listA;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "scan:err:" + e.getMessage());
            cn.jiguang.commons.A.a.f().n(3002);
            return null;
        }
    }

    public static String o() {
        DhcpInfo dhcpInfoC = c();
        if (dhcpInfoC != null) {
            return a(dhcpInfoC.serverAddress);
        }
        return null;
    }

    public static String p() {
        DhcpInfo dhcpInfoC = c();
        if (dhcpInfoC != null) {
            return a(dhcpInfoC.netmask);
        }
        return null;
    }

    public static String q() {
        WifiInfo wifiInfoT = t();
        if (wifiInfoT == null) {
            return null;
        }
        try {
            return wifiInfoT.getBSSID();
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "wifi:err:bssid:" + e.getMessage());
            return null;
        }
    }

    public static List r() {
        cn.jiguang.commons.w.a.f("WifiUtils", "wifi:cfg:deprecated:api29+");
        return Collections.EMPTY_LIST;
    }

    public static WifiInfo s() {
        WifiManager wifiManagerU = u();
        if (wifiManagerU == null) {
            cn.jiguang.commons.w.a.f("WifiUtils", "wifi:null:manager");
            return null;
        }
        if (!g.g()) {
            cn.jiguang.commons.w.a.a("WifiUtils", "wifi:not_connected");
            return null;
        }
        try {
            return wifiManagerU.getConnectionInfo();
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "wifi:err:info:" + e.getMessage());
            return null;
        }
    }

    public static WifiInfo t() {
        try {
            return (WifiInfo) cn.jiguang.commons.p005g.n.a().a(WifiInfo.class, 1615);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "wifi:err:info:" + e.getMessage());
            return null;
        }
    }

    private static WifiManager u() {
        try {
            if (!u.d()) {
                cn.jiguang.commons.w.a.f("WifiUtils", "perm:denied:wifi_state");
                cn.jiguang.commons.A.a.f().n(3017);
                return null;
            }
            WifiManager wifiManager = a;
            if (wifiManager != null) {
                return wifiManager;
            }
            WifiManager wifiManager2 = (WifiManager) h.a().getApplicationContext().getSystemService("wifi");
            a = wifiManager2;
            return wifiManager2;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "wifi:err:manager:" + e.getMessage());
            return null;
        }
    }

    public static int v() {
        WifiInfo wifiInfoT = t();
        if (wifiInfoT == null) {
            return -1;
        }
        try {
            return wifiInfoT.getNetworkId();
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "wifi:err:netid:" + e.getMessage());
            return -1;
        }
    }

    public static String w() {
        WifiInfo wifiInfoT = t();
        if (wifiInfoT == null) {
            return null;
        }
        try {
            return ad.c(wifiInfoT.getSSID());
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "wifi:err:ssid:" + e.getMessage());
            return null;
        }
    }

    public static int x() {
        WifiInfo wifiInfoT = t();
        if (wifiInfoT == null) {
            return -1;
        }
        try {
            return WifiManager.calculateSignalLevel(wifiInfoT.getRssi(), 5);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "wifi:err:signal:" + e.getMessage());
            return -1;
        }
    }

    public static boolean y() {
        String str;
        WifiManager wifiManagerU = u();
        if (wifiManagerU == null) {
            str = "wifi:null:manager";
        } else {
            try {
                return wifiManagerU.isWifiEnabled();
            } catch (Exception e) {
                str = "wifi:err:state:" + e.getMessage();
            }
        }
        cn.jiguang.commons.w.a.f("WifiUtils", str);
        return false;
    }

    private static boolean z() {
        boolean zC = u.c();
        boolean zA = u.a();
        if (!zC && !zA) {
            cn.jiguang.commons.w.a.f("WifiUtils", "perm:denied:location");
            return false;
        }
        if (Build$VERSION.SDK_INT < 30 || zC) {
            return true;
        }
        cn.jiguang.commons.w.a.f("WifiUtils", "perm:recommend:fine_location");
        return true;
    }

    private static void c(List list) {
        try {
            Collections.sort(list, new ah$a());
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "scan:err:sort:" + e.getMessage());
        }
    }

    public static String a(int i) {
        StringBuilder sb = new StringBuilder(15);
        sb.append(i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        sb.append('.');
        sb.append((i >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        sb.append('.');
        sb.append((i >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        sb.append('.');
        sb.append((i >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        String string = sb.toString();
        return TextUtils.equals(string, "0.0.0.0") ? "" : string;
    }

    public static DhcpInfo a() {
        WifiManager wifiManagerU = u();
        if (wifiManagerU == null) {
            return null;
        }
        try {
            return wifiManagerU.getDhcpInfo();
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("WifiUtils", "dhcp:err:" + e.getMessage());
            return null;
        }
    }
}

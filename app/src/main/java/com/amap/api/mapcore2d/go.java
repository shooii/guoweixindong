package com.amap.api.mapcore2d;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class go {
    static long c;
    static long d;
    static long e;
    static long f;
    static long g;
    public static HashMap<String, Long> q = new HashMap<>(36);
    public static long r = 0;
    static int s = 0;
    WifiManager a;
    Context h;
    ArrayList<ScanResult> b = new ArrayList<>();
    boolean i = false;
    StringBuilder j = null;
    boolean k = true;
    boolean l = true;
    boolean m = true;
    private volatile WifiInfo v = null;
    String n = null;
    TreeMap<Integer, ScanResult> o = null;
    public boolean p = true;
    ConnectivityManager t = null;
    private long w = 30000;
    volatile boolean u = false;

    public go(Context context, WifiManager wifiManager) {
        this.a = wifiManager;
        this.h = context;
    }

    public static String i() {
        return String.valueOf(gy.b() - f);
    }

    private List<ScanResult> j() {
        WifiManager wifiManager = this.a;
        if (wifiManager != null) {
            try {
                List<ScanResult> scanResults = wifiManager.getScanResults();
                HashMap<String, Long> map = new HashMap<>(36);
                for (ScanResult scanResult : scanResults) {
                    map.put(scanResult.BSSID, Long.valueOf(scanResult.timestamp));
                }
                if (q.isEmpty() || !q.equals(map)) {
                    q = map;
                    r = gy.b();
                }
                this.n = null;
                return scanResults;
            } catch (SecurityException e2) {
                this.n = e2.getMessage();
            } catch (Throwable th) {
                this.n = null;
                gu.a(th, "WifiManagerWrapper", "getScanResults");
            }
        }
        return null;
    }

    private WifiInfo k() {
        try {
            WifiManager wifiManager = this.a;
            if (wifiManager != null) {
                return wifiManager.getConnectionInfo();
            }
            return null;
        } catch (Throwable th) {
            gu.a(th, "WifiManagerWrapper", "getConnectionInfo");
            return null;
        }
    }

    private int l() {
        WifiManager wifiManager = this.a;
        if (wifiManager != null) {
            return wifiManager.getWifiState();
        }
        return 4;
    }

    private boolean m() {
        long jB = gy.b() - c;
        if (jB < 4900) {
            return false;
        }
        if (n() && jB < 9900) {
            return false;
        }
        if (s > 1) {
            long jB2 = this.w;
            if (jB2 == 30000) {
                jB2 = gt.b() != -1 ? gt.b() : 30000L;
            }
            if (jB < jB2) {
                return false;
            }
        }
        if (this.a == null) {
            return false;
        }
        c = gy.b();
        int i = s;
        if (i < 2) {
            s = i + 1;
        }
        return this.a.startScan();
    }

    private boolean n() {
        ConnectivityManager connectivityManager = this.t;
        if (connectivityManager == null) {
            connectivityManager = (ConnectivityManager) gy.a(this.h, "connectivity");
            this.t = connectivityManager;
        }
        return a(connectivityManager);
    }

    private boolean o() {
        if (this.a == null) {
            return false;
        }
        return gy.c(this.h);
    }

    private void p() {
        ArrayList<ScanResult> arrayList;
        String strValueOf;
        ArrayList<ScanResult> arrayList2 = this.b;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        if (gy.b() - f > JConstants.HOUR) {
            b();
        }
        TreeMap<Integer, ScanResult> treeMap = this.o;
        if (treeMap == null) {
            treeMap = new TreeMap<>((Comparator<? super Integer>) Collections.reverseOrder());
            this.o = treeMap;
        }
        treeMap.clear();
        int size = this.b.size();
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= size) {
                break;
            }
            ScanResult scanResult = arrayList.get(i);
            if (gy.a(scanResult != null ? scanResult.BSSID : "") && (size <= 20 || a(scanResult.level))) {
                if (!TextUtils.isEmpty(scanResult.SSID)) {
                    strValueOf = "<unknown ssid>".equals(scanResult.SSID) ? "unkwn" : String.valueOf(i);
                    this.o.put(Integer.valueOf((scanResult.level * 25) + i), scanResult);
                }
                scanResult.SSID = strValueOf;
                this.o.put(Integer.valueOf((scanResult.level * 25) + i), scanResult);
            }
            i++;
        }
        arrayList.clear();
        Iterator<ScanResult> it = this.o.values().iterator();
        while (it.hasNext()) {
            this.b.add(it.next());
        }
        this.o.clear();
    }

    private void q() {
        if (t()) {
            long jB = gy.b();
            if (jB - d >= 10000) {
                this.b.clear();
                g = f;
            }
            r();
            if (jB - d >= 10000) {
                for (int i = 20; i > 0 && f == g; i--) {
                    try {
                        Thread.sleep(150L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    private void r() {
        if (t()) {
            try {
                if (m()) {
                    e = gy.b();
                }
            } catch (Throwable th) {
                gu.a(th, "WifiManager", "wifiScan");
            }
        }
    }

    private void s() {
        List<ScanResult> listJ;
        if (g != f) {
            try {
                listJ = j();
            } catch (Throwable th) {
                gu.a(th, "WifiManager", "updateScanResult");
                listJ = null;
            }
            g = f;
            this.b.clear();
            if (listJ != null) {
                this.b.addAll(listJ);
            }
        }
    }

    private boolean t() {
        boolean zO = o();
        this.p = zO;
        if (!zO || !this.k) {
            return false;
        }
        if (e == 0) {
            return true;
        }
        if (gy.b() - e < 4900 || gy.b() - f < 1500) {
            return false;
        }
        gy.b();
        return true;
    }

    public final void a(boolean z) {
        Context context = this.h;
        if (!gt.a() || !this.m || this.a == null || context == null || !z || gy.c() <= 17) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if (((Integer) gw.a("android.provider.Settings$Global", "getInt", new Object[]{contentResolver, "wifi_scan_always_enabled"}, (Class<?>[]) new Class[]{ContentResolver.class, String.class})).intValue() == 0) {
                gw.a("android.provider.Settings$Global", "putInt", new Object[]{contentResolver, "wifi_scan_always_enabled", 1}, (Class<?>[]) new Class[]{ContentResolver.class, String.class, Integer.TYPE});
            }
        } catch (Throwable th) {
            gu.a(th, "WifiManagerWrapper", "enableWifiAlwaysScan");
        }
    }

    public final void b(boolean z) {
        if (z) {
            q();
        } else {
            r();
        }
        if (this.u) {
            this.u = false;
            b();
        }
        s();
        if (gy.b() - f > 20000) {
            this.b.clear();
        }
        d = gy.b();
        if (this.b.isEmpty()) {
            f = gy.b();
            List<ScanResult> listJ = j();
            if (listJ != null) {
                this.b.addAll(listJ);
            }
        }
        p();
    }

    public final void c() {
        if (this.a != null && gy.b() - f > 4900) {
            f = gy.b();
        }
    }

    public final void d() {
        int iL;
        if (this.a == null) {
            return;
        }
        try {
            iL = l();
        } catch (Throwable th) {
            gu.a(th, "Aps", "onReceive part");
            iL = 4;
        }
        if (this.b == null) {
            this.b = new ArrayList<>();
        }
        if (iL == 0 || iL == 1 || iL == 4) {
            this.u = true;
        }
    }

    public final boolean e() {
        return this.p;
    }

    public final WifiInfo f() {
        this.v = k();
        return this.v;
    }

    public final boolean g() {
        return this.i;
    }

    public final void h() {
        b();
        this.b.clear();
    }

    public final void c(boolean z) {
        d(z);
    }

    private void d(boolean z) {
        this.k = z;
        this.l = true;
        this.m = true;
        this.w = 30000L;
    }

    public final void b() {
        this.v = null;
        this.b.clear();
    }

    public final ArrayList<ScanResult> a() {
        if (this.b == null) {
            return null;
        }
        ArrayList<ScanResult> arrayList = new ArrayList<>();
        if (!this.b.isEmpty()) {
            arrayList.addAll(this.b);
        }
        return arrayList;
    }

    private static boolean a(int i) {
        int iCalculateSignalLevel = 20;
        try {
            iCalculateSignalLevel = WifiManager.calculateSignalLevel(i, 20);
        } catch (ArithmeticException e2) {
            gu.a(e2, "Aps", "wifiSigFine");
        }
        return iCalculateSignalLevel > 0;
    }

    public final boolean a(ConnectivityManager connectivityManager) {
        WifiManager wifiManager = this.a;
        if (wifiManager == null) {
            return false;
        }
        try {
            return gy.a(connectivityManager.getActiveNetworkInfo()) == 1 && a(wifiManager.getConnectionInfo());
        } catch (Throwable th) {
            gu.a(th, "WifiManagerWrapper", "wifiAccess");
            return false;
        }
    }

    public static boolean a(WifiInfo wifiInfo) {
        return (wifiInfo == null || TextUtils.isEmpty(wifiInfo.getSSID()) || !gy.a(wifiInfo.getBSSID())) ? false : true;
    }
}

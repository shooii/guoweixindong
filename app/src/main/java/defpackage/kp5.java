package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.umeng.analytics.pro.bv;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class kp5 {
    public static long A;
    public static HashMap B = new HashMap(36);
    public static long C = 0;
    public static int D = 0;
    public static long E = 0;
    public static long w;
    public static long x;
    public static long y;
    public static long z;
    public WifiManager a;
    public Context d;
    public ip5 p;
    public uo5 u;
    public ArrayList b = new ArrayList();
    public ArrayList c = new ArrayList();
    public boolean e = false;
    public StringBuilder f = null;
    public boolean g = true;
    public boolean h = true;
    public boolean i = true;
    public volatile jp5 j = null;
    public String k = null;
    public TreeMap l = null;
    public boolean m = true;
    public boolean n = true;
    public boolean o = false;
    public String q = "";
    public long r = 0;
    public ConnectivityManager s = null;
    public long t = 30000;
    public volatile boolean v = false;

    public kp5(Context context, WifiManager wifiManager, Handler handler) {
        this.a = wifiManager;
        this.d = context;
        ip5 ip5Var = new ip5(context, "wifiAgee", handler);
        this.p = ip5Var;
        ip5Var.c();
    }

    public static String C() {
        return String.valueOf(gq5.B() - z);
    }

    public static boolean h(int i) {
        int iCalculateSignalLevel = 20;
        try {
            iCalculateSignalLevel = WifiManager.calculateSignalLevel(i, 20);
        } catch (ArithmeticException e) {
            xp5.h(e, "Aps", "wifiSigFine");
        }
        return iCalculateSignalLevel > 0;
    }

    public static boolean j(jp5 jp5Var) {
        if (jp5Var == null) {
            return false;
        }
        return jp5Var.d();
    }

    public static long k() {
        return ((gq5.B() - C) / 1000) + 1;
    }

    public final boolean A() {
        return this.e;
    }

    public final String B() {
        ArrayList arrayList;
        String str;
        StringBuilder sb = this.f;
        int i = 0;
        if (sb == null) {
            this.f = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        this.e = false;
        int size = this.b.size();
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            arrayList = this.b;
            boolean z4 = true;
            if (i >= size) {
                break;
            }
            String strC = ho5.c(((ho5) arrayList.get(i)).a);
            if (!this.h && !"<unknown ssid>".equals(((ho5) this.b.get(i)).b)) {
                z2 = true;
            }
            if (TextUtils.isEmpty(this.q) || !this.q.equals(strC)) {
                z4 = z3;
                str = "nb";
            } else {
                str = bv.Q;
            }
            this.f.append(String.format(Locale.US, "#%s,%s", strC, str));
            i++;
            z3 = z4;
        }
        if (arrayList.size() == 0) {
            z2 = true;
        }
        if (!this.h && !z2) {
            this.e = true;
        }
        if (!z3 && !TextUtils.isEmpty(this.q)) {
            StringBuilder sb2 = this.f;
            sb2.append("#");
            sb2.append(this.q);
            this.f.append(",access");
        }
        return this.f.toString();
    }

    public final long D() {
        return this.r;
    }

    public final List E() {
        List<ScanResult> scanResults;
        if (this.a != null) {
            try {
                if (gq5.N(this.d, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                    scanResults = this.a.getScanResults();
                } else {
                    xp5.h(new Exception("gst_n_aws"), "OPENSDK_WMW", "gsr_n_aws");
                    scanResults = null;
                }
                HashMap map = new HashMap(36);
                if (scanResults != null) {
                    for (ScanResult scanResult : scanResults) {
                        map.put(scanResult.BSSID, Long.valueOf(scanResult.timestamp));
                    }
                }
                if (B.isEmpty() || !B.equals(map)) {
                    B = map;
                    C = gq5.B();
                }
                this.k = null;
                ArrayList arrayList = new ArrayList();
                this.q = "";
                this.j = z();
                if (j(this.j)) {
                    this.q = this.j.a();
                }
                if (scanResults != null && scanResults.size() > 0) {
                    int size = scanResults.size();
                    for (int i = 0; i < size; i++) {
                        ScanResult scanResult2 = scanResults.get(i);
                        ho5 ho5Var = new ho5(!TextUtils.isEmpty(this.q) && this.q.equals(scanResult2.BSSID));
                        ho5Var.b = scanResult2.SSID;
                        ho5Var.d = scanResult2.frequency;
                        ho5Var.e = scanResult2.timestamp;
                        ho5Var.a = ho5.a(scanResult2.BSSID);
                        ho5Var.c = (short) scanResult2.level;
                        short sElapsedRealtime = (short) ((SystemClock.elapsedRealtime() - (scanResult2.timestamp / 1000)) / 1000);
                        ho5Var.g = sElapsedRealtime;
                        if (sElapsedRealtime < 0) {
                            ho5Var.g = (short) 0;
                        }
                        ho5Var.f = gq5.B();
                        arrayList.add(ho5Var);
                    }
                }
                this.p.f(arrayList);
                return arrayList;
            } catch (SecurityException e) {
                this.k = e.getMessage();
            } catch (Throwable th) {
                this.k = null;
                xp5.h(th, "WifiManagerWrapper", "getScanResults");
            }
        }
        return null;
    }

    public final int F() {
        WifiManager wifiManager = this.a;
        if (wifiManager != null) {
            return wifiManager.getWifiState();
        }
        return 4;
    }

    public final boolean G() {
        long jB = gq5.B() - w;
        if (jB < 4900) {
            return false;
        }
        if (H() && jB < 9900) {
            return false;
        }
        if (D > 1) {
            long jF = this.t;
            if (jF == 30000) {
                jF = wp5.F() != -1 ? wp5.F() : 30000L;
            }
            if (jB < jF) {
                return false;
            }
        }
        if (this.a != null) {
            w = gq5.B();
            int i = D;
            if (i < 2) {
                D = i + 1;
            }
            if (gq5.N(this.d, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF")) {
                return this.a.startScan();
            }
            xp5.h(new Exception("n_cws"), "OPENSDK_WMW", "wfs_n_cws");
        }
        return false;
    }

    public final boolean H() {
        ConnectivityManager connectivityManager = this.s;
        if (connectivityManager == null) {
            connectivityManager = (ConnectivityManager) gq5.h(this.d, "connectivity");
            this.s = connectivityManager;
        }
        return i(connectivityManager);
    }

    public final boolean I() {
        if (this.a == null) {
            return false;
        }
        return gq5.Y(this.d);
    }

    public final void J() {
        if (c()) {
            long jB = gq5.B();
            if (jB - x >= 10000) {
                this.b.clear();
                A = z;
            }
            K();
            if (jB - x >= 10000) {
                for (int i = 20; i > 0 && z == A; i--) {
                    try {
                        Thread.sleep(150L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public final void K() {
        if (c()) {
            try {
                if (G()) {
                    y = gq5.B();
                }
            } catch (Throwable th) {
                xp5.h(th, "WifiManager", "wifiScan");
            }
        }
    }

    public final void L() {
        List listE;
        if (A != z) {
            try {
                listE = E();
            } catch (Throwable th) {
                xp5.h(th, "WifiManager", "updateScanResult");
                listE = null;
            }
            A = z;
            this.b.clear();
            if (listE != null) {
                this.b.addAll(listE);
            }
        }
    }

    public final void a() {
        int iF;
        try {
            if (this.a == null) {
                return;
            }
            try {
                iF = F();
            } catch (Throwable th) {
                xp5.h(th, "OPENSDK_WMW", "cwsc");
                iF = 4;
            }
            if (this.b == null) {
                this.b = new ArrayList();
            }
            if (iF == 0 || iF == 1 || iF == 4) {
                s();
            }
        } catch (Throwable unused) {
        }
    }

    public final void b() {
        try {
            if (gq5.N(this.d, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                this.n = this.a.isWifiEnabled();
            }
        } catch (Throwable unused) {
            zp5.c();
        }
    }

    public final boolean c() {
        this.m = I();
        b();
        if (!this.m || !this.g) {
            return false;
        }
        if (y == 0) {
            return true;
        }
        if (gq5.B() - y < 4900 || gq5.B() - z < 1500) {
            return false;
        }
        gq5.B();
        return true;
    }

    public final ArrayList d() {
        if (!this.o) {
            return this.c;
        }
        l(true);
        return this.c;
    }

    public final void e(uo5 uo5Var) {
        this.u = uo5Var;
    }

    public final void f(boolean z2) {
        Context context = this.d;
        if (!wp5.E() || !this.i || this.a == null || context == null || !z2 || gq5.K() <= 17) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if (((Integer) bq5.e("android.provider.Settings$Global", "getInt", new Object[]{contentResolver, "wifi_scan_always_enabled"}, new Class[]{ContentResolver.class, String.class})).intValue() == 0) {
                bq5.e("android.provider.Settings$Global", "putInt", new Object[]{contentResolver, "wifi_scan_always_enabled", 1}, new Class[]{ContentResolver.class, String.class, Integer.TYPE});
            }
        } catch (Throwable th) {
            xp5.h(th, "WifiManagerWrapper", "enableWifiAlwaysScan");
        }
    }

    public final void g(boolean z2, boolean z3, boolean z4, long j) {
        this.g = z2;
        this.h = z3;
        this.i = z4;
        if (j < 10000) {
            this.t = 10000L;
        } else {
            this.t = j;
        }
    }

    public final boolean i(ConnectivityManager connectivityManager) {
        try {
            return gq5.f(connectivityManager.getActiveNetworkInfo()) == 1 && j(z());
        } catch (Throwable th) {
            xp5.h(th, "WifiManagerWrapper", "wifiAccess");
            return false;
        }
    }

    public final void l(boolean z2) {
        if (z2) {
            J();
        } else {
            K();
        }
        boolean z3 = false;
        if (this.v) {
            this.v = false;
            a();
        }
        L();
        if (gq5.B() - z > 20000) {
            this.b.clear();
        }
        x = gq5.B();
        if (this.b.isEmpty()) {
            z = gq5.B();
            List listE = E();
            if (listE != null) {
                this.b.addAll(listE);
                z3 = true;
            }
        }
        p(z3);
    }

    public final WifiInfo m() {
        try {
            if (this.a == null) {
                return null;
            }
            if (gq5.N(this.d, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                return this.a.getConnectionInfo();
            }
            xp5.h(new Exception("gci_n_aws"), "OPENSDK_WMW", "gci_n_aws");
            return null;
        } catch (Throwable th) {
            xp5.h(th, "WifiManagerWrapper", "getConnectionInfo");
            return null;
        }
    }

    public final void n(boolean z2) {
        s();
        this.b.clear();
        this.p.g(z2);
    }

    public final String o() {
        return this.k;
    }

    public final void p(boolean z2) {
        ArrayList arrayList;
        String strValueOf;
        ArrayList arrayList2 = this.b;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        if (gq5.B() - z > 3600000) {
            s();
        }
        TreeMap treeMap = this.l;
        if (treeMap == null) {
            treeMap = new TreeMap(Collections.reverseOrder());
            this.l = treeMap;
        }
        treeMap.clear();
        if (this.o && z2) {
            try {
                this.c.clear();
            } catch (Throwable unused) {
            }
        }
        int size = this.b.size();
        this.r = 0L;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= size) {
                break;
            }
            ho5 ho5Var = (ho5) arrayList.get(i);
            if (ho5Var.h) {
                this.r = ho5Var.f;
            }
            if (gq5.s(ho5.c(ho5Var.a)) && (size <= 20 || h(ho5Var.c))) {
                if (this.o && z2) {
                    this.c.add(ho5Var);
                }
                if (!TextUtils.isEmpty(ho5Var.b)) {
                    strValueOf = "<unknown ssid>".equals(ho5Var.b) ? "unkwn" : String.valueOf(i);
                    this.l.put(Integer.valueOf((ho5Var.c * 25) + i), ho5Var);
                }
                ho5Var.b = strValueOf;
                this.l.put(Integer.valueOf((ho5Var.c * 25) + i), ho5Var);
            }
            i++;
        }
        arrayList.clear();
        Iterator it = this.l.values().iterator();
        while (it.hasNext()) {
            this.b.add((ho5) it.next());
        }
        this.l.clear();
    }

    public final ArrayList q() {
        if (this.b == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!this.b.isEmpty()) {
            arrayList.addAll(this.b);
        }
        return arrayList;
    }

    public final void r() {
        try {
            this.o = true;
            List listE = E();
            if (listE != null) {
                this.b.clear();
                this.b.addAll(listE);
            }
            p(true);
        } catch (Throwable unused) {
        }
    }

    public final void s() {
        this.j = null;
        this.b.clear();
    }

    public final void t() {
        this.j = null;
    }

    public final void u() {
        E = System.currentTimeMillis();
        uo5 uo5Var = this.u;
        if (uo5Var != null) {
            uo5Var.m();
        }
    }

    public final void v() {
        if (this.a != null && gq5.B() - z > 4900) {
            z = gq5.B();
        }
    }

    public final void w() {
        if (this.a == null) {
            return;
        }
        this.v = true;
    }

    public final boolean x() {
        return this.m;
    }

    public final boolean y() {
        return this.n;
    }

    public final jp5 z() {
        b();
        if (!y()) {
            return null;
        }
        if (this.j == null) {
            this.j = new jp5(m());
        }
        return this.j;
    }
}

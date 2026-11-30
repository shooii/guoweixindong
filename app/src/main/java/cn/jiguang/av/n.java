package cn.jiguang.av;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class n {
    private static boolean a(int i) {
        int i2;
        ConnectivityManager connectivityManagerB = b();
        Network activeNetwork = connectivityManagerB.getActiveNetwork();
        if (activeNetwork == null) {
            return a(connectivityManagerB, i);
        }
        NetworkCapabilities networkCapabilities = connectivityManagerB.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            return a(connectivityManagerB, i);
        }
        boolean zHasCapability = networkCapabilities.hasCapability(12);
        boolean zHasCapability2 = networkCapabilities.hasCapability(16);
        if (!zHasCapability || !zHasCapability2) {
            return a(connectivityManagerB, i);
        }
        if (i == 0) {
            i2 = 0;
        } else {
            if (i != 1) {
                return true;
            }
            i2 = 1;
        }
        return networkCapabilities.hasTransport(i2) || a(connectivityManagerB, i);
    }

    public static ConnectivityManager b() {
        Context contextA = c.a();
        if (contextA != null && p.a(contextA, "android.permission.ACCESS_NETWORK_STATE")) {
            return (ConnectivityManager) contextA.getSystemService("connectivity");
        }
        return null;
    }

    public static String c() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManagerB = b();
        if (connectivityManagerB == null || (activeNetwork = connectivityManagerB.getActiveNetwork()) == null || (networkCapabilities = connectivityManagerB.getNetworkCapabilities(activeNetwork)) == null) {
            return null;
        }
        boolean zHasTransport = networkCapabilities.hasTransport(3);
        boolean zHasTransport2 = networkCapabilities.hasTransport(1);
        boolean zHasTransport3 = networkCapabilities.hasTransport(0);
        if (zHasTransport) {
            return "ethernet";
        }
        if (zHasTransport2) {
            return "wifi";
        }
        if (zHasTransport3) {
            return "cellular";
        }
        return null;
    }

    public static int b(Context context) {
        return a(a(context));
    }

    private static boolean b(int i) {
        return i == 0 || i == 4 || i == 5 || i == 2 || i == 6 || i == 3;
    }

    public static String c(Context context) {
        return cn.jiguang.f.b.f("unknown");
    }

    public static String a(Context context) {
        return cn.jiguang.f.b.f("unknown");
    }

    public static boolean a() {
        return a(10000);
    }

    private static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if ("wifi".equalsIgnoreCase(str)) {
            return 1;
        }
        if ("2g".equals(str)) {
            return 2;
        }
        if ("3g".equals(str)) {
            return 3;
        }
        if ("4g".equals(str)) {
            return 4;
        }
        return "5g".equals(str) ? 5 : 0;
    }

    private static boolean a(ConnectivityManager connectivityManager, int i) {
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            if (10000 == i) {
                return true;
            }
            int type = activeNetworkInfo.getType();
            if (i == 0) {
                return b(type);
            }
            if (type == i) {
                return true;
            }
        }
        return false;
    }
}

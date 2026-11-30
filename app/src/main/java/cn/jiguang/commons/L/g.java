package cn.jiguang.commons.L;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import java.net.Inet6Address;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class g {
    private static String a(ConnectivityManager connectivityManager) {
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type == 1) {
                    return "WiFi";
                }
                if (c(type)) {
                    return ae.g();
                }
                if (type == 9) {
                    return "Ethernet";
                }
                if (type == 17) {
                    return "VPN";
                }
                if (type == 7) {
                    return "Bluetooth";
                }
                cn.jiguang.commons.w.a.f("NetworkUtils", "Unknown network type: " + type);
                return "Unknown";
            }
            cn.jiguang.commons.w.a.f("NetworkUtils", "No active network connection");
            return "";
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("NetworkUtils", "Error in network info fallback: " + e.getMessage());
            return "";
        }
    }

    public static String c() {
        String str;
        try {
            ConnectivityManager connectivityManagerA = a();
            if (connectivityManagerA == null) {
                cn.jiguang.commons.w.a.f("NetworkUtils", "ConnectivityManager null");
                return "";
            }
            Network activeNetwork = connectivityManagerA.getActiveNetwork();
            if (activeNetwork == null) {
                str = "No active network";
            } else {
                NetworkCapabilities networkCapabilities = connectivityManagerA.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities == null) {
                    str = "Network capabilities null";
                } else {
                    boolean zHasCapability = networkCapabilities.hasCapability(12);
                    boolean zHasCapability2 = networkCapabilities.hasCapability(16);
                    if (!zHasCapability || !zHasCapability2) {
                        str = "Network not connected";
                    } else {
                        if (networkCapabilities.hasTransport(1)) {
                            return "WiFi";
                        }
                        if (networkCapabilities.hasTransport(0)) {
                            return ae.g();
                        }
                        if (networkCapabilities.hasTransport(3)) {
                            return "Ethernet";
                        }
                        if (networkCapabilities.hasTransport(4)) {
                            return "VPN";
                        }
                        if (networkCapabilities.hasTransport(2)) {
                            return "Bluetooth";
                        }
                        str = "Unknown network transport";
                    }
                }
            }
            cn.jiguang.commons.w.a.f("NetworkUtils", str);
            return a(connectivityManagerA);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("NetworkUtils", "Error getting current network type: " + e.getMessage());
            return "";
        }
    }

    public static boolean d() {
        return a(10000);
    }

    public static boolean e() {
        return a(0);
    }

    public static boolean f() {
        LinkProperties linkProperties;
        try {
            ConnectivityManager connectivityManagerA = a();
            if (connectivityManagerA == null || (linkProperties = connectivityManagerA.getLinkProperties(connectivityManagerA.getActiveNetwork())) == null) {
                return false;
            }
            Iterator<LinkAddress> it = linkProperties.getLinkAddresses().iterator();
            while (it.hasNext()) {
                if (it.next().getAddress() instanceof Inet6Address) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean g() {
        return a(1);
    }

    public static ConnectivityManager a() {
        Context contextA = h.a();
        if (contextA != null && u.a("android.permission.ACCESS_NETWORK_STATE")) {
            return (ConnectivityManager) contextA.getSystemService("connectivity");
        }
        return null;
    }

    private static boolean a(int i) {
        NetworkCapabilities networkCapabilities;
        int i2;
        ConnectivityManager connectivityManagerA = a();
        if (connectivityManagerA == null) {
            return false;
        }
        Network activeNetwork = connectivityManagerA.getActiveNetwork();
        if (activeNetwork != null && (networkCapabilities = connectivityManagerA.getNetworkCapabilities(activeNetwork)) != null) {
            boolean zHasCapability = networkCapabilities.hasCapability(12);
            boolean zHasCapability2 = networkCapabilities.hasCapability(16);
            if (!zHasCapability || !zHasCapability2) {
                return a(connectivityManagerA, i);
            }
            if (i == 0) {
                i2 = 0;
            } else {
                if (i != 1) {
                    return true;
                }
                i2 = 1;
            }
            return networkCapabilities.hasTransport(i2) || a(connectivityManagerA, i);
        }
        return a(connectivityManagerA, i);
    }

    private static boolean a(ConnectivityManager connectivityManager, int i) {
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            if (10000 == i) {
                return true;
            }
            int type = activeNetworkInfo.getType();
            if (i == 0) {
                return c(type);
            }
            if (type == i) {
                return true;
            }
        }
        return false;
    }

    private static boolean c(int i) {
        return i == 0 || i == 4 || i == 5 || i == 2 || i == 6 || i == 3;
    }
}

package com.umeng.ccg;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b {
    private static volatile boolean a = true;
    private static volatile boolean b = true;
    private static volatile boolean c = true;
    private static volatile boolean d = true;
    private static volatile boolean e = true;
    private static volatile boolean f = true;
    private static Map<String, Boolean> h = new HashMap();
    private static Object g = new Object();

    public static boolean a(String str) {
        boolean zBooleanValue;
        synchronized (g) {
            try {
                zBooleanValue = h.containsKey(str) ? h.get(str).booleanValue() : true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public static void b(boolean z) {
        synchronized (g) {
            e = z;
            h.put(a.i, Boolean.valueOf(z));
        }
    }

    public static void c(boolean z) {
        synchronized (g) {
            f = z;
            h.put(a.n, Boolean.valueOf(z));
        }
    }

    public static boolean d() {
        boolean z;
        synchronized (g) {
            z = d;
        }
        return z;
    }

    public static boolean e() {
        boolean z;
        synchronized (g) {
            z = f;
        }
        return z;
    }

    public static boolean b() {
        boolean z;
        synchronized (g) {
            z = b;
        }
        return z;
    }

    public static boolean c() {
        boolean z;
        synchronized (g) {
            z = c;
        }
        return z;
    }

    public static void a(boolean z) {
        synchronized (g) {
            d = z;
            h.put(a.e, Boolean.valueOf(z));
        }
    }

    public static boolean a() {
        boolean z;
        synchronized (g) {
            z = a;
        }
        return z;
    }
}

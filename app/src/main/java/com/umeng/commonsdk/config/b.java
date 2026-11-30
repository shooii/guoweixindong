package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b implements f {
    private static Map<String, Boolean> a = new HashMap();
    private static Object b = new Object();

    public /* synthetic */ b(b$1 b_1) {
        this();
    }

    public static boolean a(String str) {
        if (!d.a(str)) {
            return false;
        }
        synchronized (b) {
            try {
                if (!a.containsKey(str)) {
                    return true;
                }
                return a.get(str).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static b b() {
        return b$a.a();
    }

    private b() {
    }

    public void a() {
        synchronized (b) {
            a.clear();
        }
    }

    @Override // com.umeng.commonsdk.config.f
    public void a(String str, Boolean bool) {
        if (d.a(str)) {
            synchronized (b) {
                try {
                    Map<String, Boolean> map = a;
                    if (map != null) {
                        map.put(str, bool);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}

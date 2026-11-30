package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
class c {
    private static c a;
    private ConcurrentHashMap<String, c$a> b = new ConcurrentHashMap<>();
    private Context c;

    private c() {
    }

    public static c a(Context context) {
        c cVar = a;
        if (cVar == null) {
            synchronized (c.class) {
                try {
                    cVar = a;
                    if (cVar == null) {
                        cVar = new c();
                        a = cVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        cVar.c = context;
        return cVar;
    }

    private c$a c(String str) {
        if (this.b.get(str) != null) {
            return this.b.get(str);
        }
        c$a c_aA = c$a.a(this.c, str);
        this.b.put(str, c_aA);
        return c_aA;
    }

    public synchronized void b(String str) {
        c(str).b();
    }

    public synchronized SQLiteDatabase a(String str) {
        return c(str).a();
    }
}

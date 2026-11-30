package com.amap.api.col.s;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ce {
    private static ce a;
    private final Context b;
    private final String c = cl.a(cd.c("RYW1hcF9kZXZpY2VfYWRpdQ"));

    private ce(Context context) {
        this.b = context.getApplicationContext();
    }

    public static ce a(Context context) {
        ce ceVar;
        ce ceVar2 = a;
        if (ceVar2 != null) {
            return ceVar2;
        }
        synchronized (ce.class) {
            try {
                ceVar = a;
                if (ceVar == null) {
                    ceVar = new ce(context);
                    a = ceVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ceVar;
    }

    public final synchronized void a() {
        try {
            if (bv.c() == null) {
                bv.a(ci.a());
            }
        } catch (Throwable unused) {
        }
    }

    public final void a(String str) {
        cf.a(this.b).a(this.c);
        cf.a(this.b).b(str);
    }
}

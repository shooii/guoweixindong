package com.bumptech.glide.load.data;

import defpackage.cw3;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    public static final a$a b = new b$a();
    public final Map a = new HashMap();

    public synchronized a a(Object obj) {
        a$a a_a;
        try {
            cw3.d(obj);
            a_a = (a$a) this.a.get(obj.getClass());
            if (a_a == null) {
                for (a$a a_a2 : this.a.values()) {
                    if (a_a2.a().isAssignableFrom(obj.getClass())) {
                        a_a = a_a2;
                        break;
                    }
                }
            }
            if (a_a == null) {
                a_a = b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return a_a.b(obj);
    }

    public synchronized void b(a$a a_a) {
        this.a.put(a_a.a(), a_a);
    }
}

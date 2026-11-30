package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rp2 {
    public final Map a = new LinkedHashMap(100, 0.75f, true);
    public final long b;
    public long c;
    public long d;

    public rp2(long j) {
        this.b = j;
        this.c = j;
    }

    public void b() {
        m(0L);
    }

    public final void f() {
        m(this.c);
    }

    public synchronized Object g(Object obj) {
        rp2$a rp2_a;
        rp2_a = (rp2$a) this.a.get(obj);
        return rp2_a != null ? rp2_a.a : null;
    }

    public synchronized long h() {
        return this.c;
    }

    public int i(Object obj) {
        return 1;
    }

    public synchronized Object k(Object obj, Object obj2) {
        int i = i(obj2);
        long j = i;
        if (j >= this.c) {
            j(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.d += j;
        }
        rp2$a rp2_a = (rp2$a) this.a.put(obj, obj2 == null ? null : new rp2$a(obj2, i));
        if (rp2_a != null) {
            this.d -= (long) rp2_a.b;
            if (!rp2_a.a.equals(obj2)) {
                j(obj, rp2_a.a);
            }
        }
        f();
        return rp2_a != null ? rp2_a.a : null;
    }

    public synchronized Object l(Object obj) {
        rp2$a rp2_a = (rp2$a) this.a.remove(obj);
        if (rp2_a == null) {
            return null;
        }
        this.d -= (long) rp2_a.b;
        return rp2_a.a;
    }

    public synchronized void m(long j) {
        while (this.d > j) {
            Iterator it = this.a.entrySet().iterator();
            Map$Entry map$Entry = (Map$Entry) it.next();
            rp2$a rp2_a = (rp2$a) map$Entry.getValue();
            this.d -= (long) rp2_a.b;
            Object key = map$Entry.getKey();
            it.remove();
            j(key, rp2_a.a);
        }
    }

    public void j(Object obj, Object obj2) {
    }
}

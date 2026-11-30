package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ib5 {
    public final zu4 a = new zu4();
    public final Map b = new LinkedHashMap();
    public final Set c = new LinkedHashSet();
    public volatile boolean d;

    public static final /* synthetic */ void a(ib5 ib5Var, AutoCloseable autoCloseable) {
        ib5Var.g(autoCloseable);
    }

    public static final /* synthetic */ Set b(ib5 ib5Var) {
        return ib5Var.c;
    }

    public static final /* synthetic */ Map c(ib5 ib5Var) {
        return ib5Var.b;
    }

    public final void d(AutoCloseable autoCloseable) {
        autoCloseable.getClass();
        if (this.d) {
            g(autoCloseable);
            return;
        }
        synchronized (this.a) {
            b(this).add(autoCloseable);
            y55 y55Var = y55.a;
        }
    }

    public final void e(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        str.getClass();
        autoCloseable.getClass();
        if (this.d) {
            g(autoCloseable);
            return;
        }
        synchronized (this.a) {
            autoCloseable2 = (AutoCloseable) c(this).put(str, autoCloseable);
        }
        g(autoCloseable2);
    }

    public final void f() {
        if (this.d) {
            return;
        }
        this.d = true;
        synchronized (this.a) {
            try {
                Iterator it = c(this).values().iterator();
                while (it.hasNext()) {
                    a(this, (AutoCloseable) it.next());
                }
                Iterator it2 = b(this).iterator();
                while (it2.hasNext()) {
                    a(this, (AutoCloseable) it2.next());
                }
                b(this).clear();
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                ai1.a(autoCloseable);
            } catch (Exception e) {
                t42.a(e);
            }
        }
    }

    public final AutoCloseable h(String str) {
        AutoCloseable autoCloseable;
        str.getClass();
        synchronized (this.a) {
            autoCloseable = (AutoCloseable) c(this).get(str);
        }
        return autoCloseable;
    }
}

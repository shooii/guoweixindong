package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fa {
    public static final ThreadLocal g = new ThreadLocal();
    public fa$c d;
    public final sh4 a = new sh4();
    public final ArrayList b = new ArrayList();
    public final fa$a c = new fa$a(this);
    public long e = 0;
    public boolean f = false;

    public static fa d() {
        ThreadLocal threadLocal = g;
        if (threadLocal.get() == null) {
            threadLocal.set(new fa());
        }
        return (fa) threadLocal.get();
    }

    public void a(fa$b fa_b, long j) {
        if (this.b.size() == 0) {
            e().a();
        }
        if (!this.b.contains(fa_b)) {
            this.b.add(fa_b);
        }
        if (j > 0) {
            this.a.put(fa_b, Long.valueOf(SystemClock.uptimeMillis() + j));
        }
    }

    public final void b() {
        if (this.f) {
            for (int size = this.b.size() - 1; size >= 0; size--) {
                if (this.b.get(size) == null) {
                    this.b.remove(size);
                }
            }
            this.f = false;
        }
    }

    public void c(long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < this.b.size(); i++) {
            fa$b fa_b = (fa$b) this.b.get(i);
            if (fa_b != null && f(fa_b, jUptimeMillis)) {
                fa_b.a(j);
            }
        }
        b();
    }

    public fa$c e() {
        fa$c fa_c = this.d;
        if (fa_c != null) {
            return fa_c;
        }
        fa$d fa_d = new fa$d(this.c);
        this.d = fa_d;
        return fa_d;
    }

    public final boolean f(fa$b fa_b, long j) {
        Long l = (Long) this.a.get(fa_b);
        if (l == null) {
            return true;
        }
        if (l.longValue() >= j) {
            return false;
        }
        this.a.remove(fa_b);
        return true;
    }

    public void g(fa$b fa_b) {
        this.a.remove(fa_b);
        int iIndexOf = this.b.indexOf(fa_b);
        if (iIndexOf >= 0) {
            this.b.set(iIndexOf, null);
            this.f = true;
        }
    }
}

package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class km2 implements gi3 {
    public final f33 a = new f33();
    public final Map b = new HashMap();

    public static /* synthetic */ Object d(km2 km2Var, iy$a iy_a) {
        km2Var.getClass();
        b70.c().execute(new im2(km2Var, iy_a));
        return km2Var + " [fetch@" + SystemClock.uptimeMillis() + "]";
    }

    public static /* synthetic */ void e(km2 km2Var, km2$a km2_a) {
        km2Var.a.m(km2_a);
    }

    public static /* synthetic */ void f(km2 km2Var, iy$a iy_a) {
        km2$b km2_b = (km2$b) km2Var.a.e();
        if (km2_b == null) {
            iy_a.f(new IllegalStateException("Observable has not yet been initialized with a value."));
        } else if (km2_b.a()) {
            iy_a.c(km2_b.d());
        } else {
            hw3.g(km2_b.c());
            iy_a.f(km2_b.c());
        }
    }

    public static /* synthetic */ void g(km2 km2Var, km2$a km2_a, km2$a km2_a2) {
        if (km2_a != null) {
            km2Var.a.m(km2_a);
        }
        km2Var.a.i(km2_a2);
    }

    @Override // defpackage.gi3
    public yl2 a() {
        return iy.a(new hm2(this));
    }

    @Override // defpackage.gi3
    public void b(gi3$a gi3_a) {
        synchronized (this.b) {
            try {
                km2$a km2_a = (km2$a) this.b.remove(gi3_a);
                if (km2_a != null) {
                    km2_a.b();
                    b70.c().execute(new fm2(this, km2_a));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.gi3
    public void c(Executor executor, gi3$a gi3_a) {
        synchronized (this.b) {
            try {
                km2$a km2_a = (km2$a) this.b.get(gi3_a);
                if (km2_a != null) {
                    km2_a.b();
                }
                km2$a km2_a2 = new km2$a(executor, gi3_a);
                this.b.put(gi3_a, km2_a2);
                b70.c().execute(new gm2(this, km2_a, km2_a2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(Object obj) {
        this.a.l(km2$b.b(obj));
    }
}

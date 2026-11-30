package defpackage;

import android.util.Log;
import android.util.Size;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class zw0 {
    public static final Size k = new Size(0, 0);
    public static final boolean l = wn2.f("DeferrableSurface");
    public static final AtomicInteger m = new AtomicInteger(0);
    public static final AtomicInteger n = new AtomicInteger(0);
    public final Object a;
    public int b;
    public boolean c;
    public iy$a d;
    public final yl2 e;
    public iy$a f;
    public final yl2 g;
    public final Size h;
    public final int i;
    public Class j;

    public zw0(Size size, int i) {
        this.a = new Object();
        this.b = 0;
        this.c = false;
        this.h = size;
        this.i = i;
        yl2 yl2VarA = iy.a(new ww0(this));
        this.e = yl2VarA;
        this.g = iy.a(new xw0(this));
        if (wn2.f("DeferrableSurface")) {
            n("Surface created", n.incrementAndGet(), m.get());
            yl2VarA.a(new yw0(this, Log.getStackTraceString(new Exception())), b70.a());
        }
    }

    public static /* synthetic */ Object a(zw0 zw0Var, iy$a iy_a) {
        synchronized (zw0Var.a) {
            zw0Var.d = iy_a;
        }
        return "DeferrableSurface-termination(" + zw0Var + ")";
    }

    public static /* synthetic */ Object b(zw0 zw0Var, iy$a iy_a) {
        synchronized (zw0Var.a) {
            zw0Var.f = iy_a;
        }
        return "DeferrableSurface-close(" + zw0Var + ")";
    }

    public static /* synthetic */ void c(zw0 zw0Var, String str) {
        zw0Var.getClass();
        try {
            zw0Var.e.get();
            zw0Var.n("Surface terminated", n.decrementAndGet(), m.get());
        } catch (Exception e) {
            wn2.c("DeferrableSurface", "Unexpected surface termination for " + zw0Var + "\nStack Trace:\n" + str);
            synchronized (zw0Var.a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", zw0Var, Boolean.valueOf(zw0Var.c), Integer.valueOf(zw0Var.b)), e);
            }
        }
    }

    public void d() {
        iy$a iy_a;
        synchronized (this.a) {
            try {
                if (this.c) {
                    iy_a = null;
                } else {
                    this.c = true;
                    this.f.c(null);
                    if (this.b == 0) {
                        iy_a = this.d;
                        this.d = null;
                    } else {
                        iy_a = null;
                    }
                    if (wn2.f("DeferrableSurface")) {
                        wn2.a("DeferrableSurface", "surface closed,  useCount=" + this.b + " closed=true " + this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iy_a != null) {
            iy_a.c(null);
        }
    }

    public void e() {
        iy$a iy_a;
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i2 = i - 1;
                this.b = i2;
                if (i2 == 0 && this.c) {
                    iy_a = this.d;
                    this.d = null;
                } else {
                    iy_a = null;
                }
                if (wn2.f("DeferrableSurface")) {
                    wn2.a("DeferrableSurface", "use count-1,  useCount=" + this.b + " closed=" + this.c + " " + this);
                    if (this.b == 0) {
                        n("Surface no longer in use", n.get(), m.decrementAndGet());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iy_a != null) {
            iy_a.c(null);
        }
    }

    public yl2 f() {
        return vw1.s(this.g);
    }

    public Class g() {
        return this.j;
    }

    public Size h() {
        return this.h;
    }

    public int i() {
        return this.i;
    }

    public final yl2 j() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return vw1.n(new zw0$a("DeferrableSurface already closed.", this));
                }
                return o();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public yl2 k() {
        return vw1.s(this.e);
    }

    public void l() {
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0 && this.c) {
                    throw new zw0$a("Cannot begin use on a closed surface.", this);
                }
                this.b = i + 1;
                if (wn2.f("DeferrableSurface")) {
                    if (this.b == 1) {
                        n("New surface in use", n.get(), m.incrementAndGet());
                    }
                    wn2.a("DeferrableSurface", "use count+1, useCount=" + this.b + " " + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean m() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    public final void n(String str, int i, int i2) {
        if (!l && wn2.f("DeferrableSurface")) {
            wn2.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        wn2.a("DeferrableSurface", str + "[total_surfaces=" + i + ", used_surfaces=" + i2 + "](" + this + "}");
    }

    public abstract yl2 o();

    public void p(Class cls) {
        this.j = cls;
    }

    public zw0() {
        this(k, 0);
    }
}

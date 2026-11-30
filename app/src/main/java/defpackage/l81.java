package defpackage;

import android.util.Log;
import com.bumptech.glide.c;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l81 implements n81, rw2$a, q81$a {
    public static final boolean i = Log.isLoggable("Engine", 2);
    public final xg2 a;
    public final p81 b;
    public final rw2 c;
    public final l81$b d;
    public final h74 e;
    public final l81$c f;
    public final l81$a g;
    public final r2 h;

    public l81(rw2 rw2Var, e21$a e21_a, zx1 zx1Var, zx1 zx1Var2, zx1 zx1Var3, zx1 zx1Var4, xg2 xg2Var, p81 p81Var, r2 r2Var, l81$b l81_b, l81$a l81_a, h74 h74Var, boolean z) {
        this.c = rw2Var;
        l81$c l81_c = new l81$c(e21_a);
        this.f = l81_c;
        r2 r2Var2 = r2Var == null ? new r2(z) : r2Var;
        this.h = r2Var2;
        r2Var2.f(this);
        this.b = p81Var == null ? new p81() : p81Var;
        this.a = xg2Var == null ? new xg2() : xg2Var;
        this.d = l81_b == null ? new l81$b(zx1Var, zx1Var2, zx1Var3, zx1Var4, this, this) : l81_b;
        this.g = l81_a == null ? new l81$a(l81_c) : l81_a;
        this.e = h74Var == null ? new h74() : h74Var;
        rw2Var.d(this);
    }

    public static void j(String str, long j, fi2 fi2Var) {
        Log.v("Engine", str + " in " + sn2.a(j) + "ms, key: " + fi2Var);
    }

    @Override // defpackage.n81
    public synchronized void a(m81 m81Var, fi2 fi2Var, q81 q81Var) {
        if (q81Var != null) {
            try {
                if (q81Var.c()) {
                    this.h.a(fi2Var, q81Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.d(fi2Var, m81Var);
    }

    @Override // defpackage.q81$a
    public void b(fi2 fi2Var, q81 q81Var) {
        this.h.d(fi2Var);
        if (q81Var.c()) {
            this.c.c(fi2Var, q81Var);
        } else {
            this.e.a(q81Var, false);
        }
    }

    @Override // defpackage.n81
    public synchronized void c(m81 m81Var, fi2 fi2Var) {
        this.a.d(fi2Var, m81Var);
    }

    @Override // defpackage.rw2$a
    public void d(u64 u64Var) {
        this.e.a(u64Var, true);
    }

    public final q81 e(fi2 fi2Var) {
        u64 u64VarE = this.c.e(fi2Var);
        if (u64VarE == null) {
            return null;
        }
        return u64VarE instanceof q81 ? (q81) u64VarE : new q81(u64VarE, true, true, fi2Var, this);
    }

    public l81$d f(c cVar, Object obj, fi2 fi2Var, int i2, int i3, Class cls, Class cls2, mx3 mx3Var, g21 g21Var, Map map, boolean z, boolean z2, jn3 jn3Var, boolean z3, boolean z4, boolean z5, boolean z6, y64 y64Var, Executor executor) {
        long jB = i ? sn2.b() : 0L;
        o81 o81VarA = this.b.a(obj, fi2Var, i2, i3, map, cls, cls2, jn3Var);
        synchronized (this) {
            try {
                q81 q81VarI = i(o81VarA, z3, jB);
                if (q81VarI == null) {
                    return l(cVar, obj, fi2Var, i2, i3, cls, cls2, mx3Var, g21Var, map, z, z2, jn3Var, z3, z4, z5, z6, y64Var, executor, o81VarA, jB);
                }
                y64Var.c(q81VarI, qn0.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final q81 g(fi2 fi2Var) {
        q81 q81VarE = this.h.e(fi2Var);
        if (q81VarE != null) {
            q81VarE.a();
        }
        return q81VarE;
    }

    public final q81 h(fi2 fi2Var) {
        q81 q81VarE = e(fi2Var);
        if (q81VarE != null) {
            q81VarE.a();
            this.h.a(fi2Var, q81VarE);
        }
        return q81VarE;
    }

    public final q81 i(o81 o81Var, boolean z, long j) {
        if (!z) {
            return null;
        }
        q81 q81VarG = g(o81Var);
        if (q81VarG != null) {
            if (i) {
                j("Loaded resource from active resources", j, o81Var);
            }
            return q81VarG;
        }
        q81 q81VarH = h(o81Var);
        if (q81VarH == null) {
            return null;
        }
        if (i) {
            j("Loaded resource from cache", j, o81Var);
        }
        return q81VarH;
    }

    public void k(u64 u64Var) {
        if (u64Var instanceof q81) {
            ((q81) u64Var).d();
        } else {
            xm5.a("Cannot release anything but an EngineResource");
        }
    }

    public final l81$d l(c cVar, Object obj, fi2 fi2Var, int i2, int i3, Class cls, Class cls2, mx3 mx3Var, g21 g21Var, Map map, boolean z, boolean z2, jn3 jn3Var, boolean z3, boolean z4, boolean z5, boolean z6, y64 y64Var, Executor executor, o81 o81Var, long j) {
        m81 m81VarA = this.a.a(o81Var, z6);
        if (m81VarA != null) {
            m81VarA.a(y64Var, executor);
            if (i) {
                j("Added to existing load", j, o81Var);
            }
            return new l81$d(this, y64Var, m81VarA);
        }
        m81 m81VarA2 = this.d.a(o81Var, z3, z4, z5, z6);
        po0 po0VarA = this.g.a(cVar, obj, o81Var, fi2Var, i2, i3, cls, cls2, mx3Var, g21Var, map, z, z2, z6, jn3Var, m81VarA2);
        this.a.c(o81Var, m81VarA2);
        m81VarA2.a(y64Var, executor);
        m81VarA2.s(po0VarA);
        if (i) {
            j("Started new load", j, o81Var);
        }
        return new l81$d(this, y64Var, m81VarA2);
    }

    public l81(rw2 rw2Var, e21$a e21_a, zx1 zx1Var, zx1 zx1Var2, zx1 zx1Var3, zx1 zx1Var4, boolean z) {
        this(rw2Var, e21_a, zx1Var, zx1Var2, zx1Var3, zx1Var4, null, null, null, null, null, null, z);
    }
}

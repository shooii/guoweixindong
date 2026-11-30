package defpackage;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import com.google.common.collect.p;
import com.google.common.collect.p0;
import com.google.common.collect.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dt0 implements f41 {
    public final UUID b;
    public final va1$c c;
    public final bu2 d;
    public final HashMap e;
    public final boolean f;
    public final int[] g;
    public final boolean h;
    public final dt0$g i;
    public final nm2 j;
    public final dt0$h k;
    public final long l;
    public final List m;
    public final Set n;
    public final Set o;
    public int p;
    public va1 q;
    public ct0 r;
    public ct0 s;
    public Looper t;
    public Handler u;
    public int v;
    public byte[] w;
    public dv3 x;
    public volatile dt0$d y;

    public dt0(UUID uuid, va1$c va1_c, bu2 bu2Var, HashMap map, boolean z, int[] iArr, boolean z2, nm2 nm2Var, long j) {
        fw3.n(uuid);
        fw3.e(!ev.b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.b = uuid;
        this.c = va1_c;
        this.d = bu2Var;
        this.e = map;
        this.f = z;
        this.g = iArr;
        this.h = z2;
        this.j = nm2Var;
        this.i = new dt0$g(this);
        this.k = new dt0$h(this, null);
        this.v = 0;
        this.m = new ArrayList();
        this.n = p0.h();
        this.o = p0.h();
        this.l = j;
    }

    public static /* synthetic */ ct0 e(dt0 dt0Var) {
        return dt0Var.s;
    }

    public static /* synthetic */ ct0 f(dt0 dt0Var, ct0 ct0Var) {
        dt0Var.s = ct0Var;
        return ct0Var;
    }

    public static /* synthetic */ dt0$g g(dt0 dt0Var) {
        return dt0Var.i;
    }

    public static /* synthetic */ void h(dt0 dt0Var) {
        dt0Var.B();
    }

    public static /* synthetic */ Set i(dt0 dt0Var) {
        return dt0Var.n;
    }

    public static /* synthetic */ Looper j(dt0 dt0Var) {
        return dt0Var.t;
    }

    public static /* synthetic */ x31 k(dt0 dt0Var, Looper looper, e41$a e41_a, zr1 zr1Var, boolean z) {
        return dt0Var.s(looper, e41_a, zr1Var, z);
    }

    public static /* synthetic */ List l(dt0 dt0Var) {
        return dt0Var.m;
    }

    public static /* synthetic */ long m(dt0 dt0Var) {
        return dt0Var.l;
    }

    public static /* synthetic */ Set n(dt0 dt0Var) {
        return dt0Var.o;
    }

    public static /* synthetic */ Handler o(dt0 dt0Var) {
        return dt0Var.u;
    }

    public static /* synthetic */ int p(dt0 dt0Var) {
        return dt0Var.p;
    }

    public static /* synthetic */ ct0 q(dt0 dt0Var) {
        return dt0Var.r;
    }

    public static /* synthetic */ ct0 r(dt0 dt0Var, ct0 ct0Var) {
        dt0Var.r = ct0Var;
        return ct0Var;
    }

    public static boolean t(x31 x31Var) {
        if (x31Var.getState() != 1) {
            return false;
        }
        Throwable cause = ((x31$a) fw3.n(x31Var.c())).getCause();
        return (cause instanceof ResourceBusyException) || i41.e(cause);
    }

    public static List x(w31 w31Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(w31Var.d);
        for (int i = 0; i < w31Var.d; i++) {
            w31$b w31_bC = w31Var.c(i);
            if ((w31_bC.b(uuid) || (ev.c.equals(uuid) && w31_bC.b(ev.b))) && (w31_bC.e != null || z)) {
                arrayList.add(w31_bC);
            }
        }
        return arrayList;
    }

    public final void A(Looper looper) {
        if (this.y == null) {
            this.y = new dt0$d(this, looper);
        }
    }

    public final void B() {
        if (this.q != null && this.p == 0 && this.m.isEmpty() && this.n.isEmpty()) {
            ((va1) fw3.n(this.q)).release();
            this.q = null;
        }
    }

    public final void C() {
        e65 it = v.copyOf(this.o).iterator();
        while (it.hasNext()) {
            ((x31) it.next()).f(null);
        }
    }

    public final void D() {
        e65 it = v.copyOf(this.n).iterator();
        while (it.hasNext()) {
            ((dt0$f) it.next()).release();
        }
    }

    public void E(int i, byte[] bArr) {
        fw3.s(this.m.isEmpty());
        if (i == 1 || i == 3) {
            fw3.n(bArr);
        }
        this.v = i;
        this.w = bArr;
    }

    public final void F(x31 x31Var, e41$a e41_a) {
        x31Var.f(e41_a);
        if (this.l != -9223372036854775807L) {
            x31Var.f(null);
        }
    }

    public final void G(boolean z) {
        if (z && this.t == null) {
            nn2.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) fw3.n(this.t)).getThread()) {
            nn2.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.t.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // defpackage.f41
    public x31 a(e41$a e41_a, zr1 zr1Var) {
        G(false);
        fw3.s(this.p > 0);
        fw3.n(this.t);
        return s(this.t, e41_a, zr1Var, true);
    }

    @Override // defpackage.f41
    public void b(Looper looper, dv3 dv3Var) {
        y(looper);
        this.x = dv3Var;
    }

    @Override // defpackage.f41
    public int c(zr1 zr1Var) {
        G(false);
        int iF = ((va1) fw3.n(this.q)).f();
        w31 w31Var = zr1Var.s;
        if (w31Var == null) {
            if (f85.L0(this.g, vz2.i(zr1Var.o)) == -1) {
                return 0;
            }
        } else if (!u(w31Var)) {
            return 1;
        }
        return iF;
    }

    @Override // defpackage.f41
    public f41$b d(e41$a e41_a, zr1 zr1Var) {
        fw3.s(this.p > 0);
        fw3.n(this.t);
        dt0$f dt0_f = new dt0$f(this, e41_a);
        dt0_f.d(zr1Var);
        return dt0_f;
    }

    @Override // defpackage.f41
    public final void prepare() {
        G(true);
        int i = this.p;
        this.p = i + 1;
        if (i != 0) {
            return;
        }
        if (this.q == null) {
            va1 va1VarA = this.c.a(this.b);
            this.q = va1VarA;
            va1VarA.l(new dt0$c(this, null));
        } else if (this.l != -9223372036854775807L) {
            for (int i2 = 0; i2 < this.m.size(); i2++) {
                ((ct0) this.m.get(i2)).h(null);
            }
        }
    }

    @Override // defpackage.f41
    public final void release() {
        G(true);
        int i = this.p - 1;
        this.p = i;
        if (i != 0) {
            return;
        }
        if (this.l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.m);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((ct0) arrayList.get(i2)).f(null);
            }
        }
        D();
        B();
    }

    public final x31 s(Looper looper, e41$a e41_a, zr1 zr1Var, boolean z) {
        List listX;
        A(looper);
        w31 w31Var = zr1Var.s;
        if (w31Var == null) {
            return z(vz2.i(zr1Var.o), z);
        }
        ct0 ct0Var = null;
        if (this.w == null) {
            listX = x((w31) fw3.n(w31Var), this.b, false);
            if (listX.isEmpty()) {
                dt0$e dt0_e = new dt0$e(this.b, null);
                nn2.d("DefaultDrmSessionMgr", "DRM error", dt0_e);
                if (e41_a != null) {
                    e41_a.l(dt0_e);
                }
                return new g91(new x31$a(dt0_e, wt3.ERROR_CODE_DRM_CONTENT_ERROR));
            }
        } else {
            listX = null;
        }
        if (this.f) {
            for (ct0 ct0Var2 : this.m) {
                if (Objects.equals(ct0Var2.a, listX)) {
                    ct0Var = ct0Var2;
                    break;
                }
            }
        } else {
            ct0Var = this.s;
        }
        if (ct0Var != null) {
            ct0Var.h(e41_a);
            return ct0Var;
        }
        ct0 ct0VarW = w(listX, false, e41_a, z);
        if (!this.f) {
            this.s = ct0VarW;
        }
        this.m.add(ct0VarW);
        return ct0VarW;
    }

    public final boolean u(w31 w31Var) {
        if (this.w != null) {
            return true;
        }
        if (x(w31Var, this.b, true).isEmpty()) {
            if (w31Var.d != 1 || !w31Var.c(0).b(ev.b)) {
                return false;
            }
            nn2.h("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.b);
        }
        String str = w31Var.c;
        if (str == null || "cenc".equals(str) || "cbcs".equals(str)) {
            return true;
        }
        return ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    public final ct0 v(List list, boolean z, e41$a e41_a) {
        fw3.n(this.q);
        ct0 ct0Var = new ct0(this.b, this.q, this.i, this.k, list, this.v, this.h | z, z, this.w, this.e, this.d, (Looper) fw3.n(this.t), this.j, (dv3) fw3.n(this.x));
        ct0Var.h(e41_a);
        if (this.l != -9223372036854775807L) {
            ct0Var.h(null);
        }
        return ct0Var;
    }

    public final ct0 w(List list, boolean z, e41$a e41_a, boolean z2) {
        ct0 ct0VarV = v(list, z, e41_a);
        if (t(ct0VarV) && !this.o.isEmpty()) {
            C();
            F(ct0VarV, e41_a);
            ct0VarV = v(list, z, e41_a);
        }
        if (!t(ct0VarV) || !z2 || this.n.isEmpty()) {
            return ct0VarV;
        }
        D();
        if (!this.o.isEmpty()) {
            C();
        }
        F(ct0VarV, e41_a);
        return v(list, z, e41_a);
    }

    public final synchronized void y(Looper looper) {
        try {
            Looper looper2 = this.t;
            if (looper2 == null) {
                this.t = looper;
                this.u = new Handler(looper);
            } else {
                fw3.s(looper2 == looper);
                fw3.n(this.u);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final x31 z(int i, boolean z) {
        va1 va1Var = (va1) fw3.n(this.q);
        if ((va1Var.f() == 2 && ru1.d) || f85.L0(this.g, i) == -1 || va1Var.f() == 1) {
            return null;
        }
        ct0 ct0Var = this.r;
        if (ct0Var == null) {
            ct0 ct0VarW = w(p.of(), true, null, z);
            this.m.add(ct0VarW);
            this.r = ct0VarW;
        } else {
            ct0Var.h(null);
        }
        return this.r;
    }

    public /* synthetic */ dt0(UUID uuid, va1$c va1_c, bu2 bu2Var, HashMap map, boolean z, int[] iArr, boolean z2, nm2 nm2Var, long j, dt0$a dt0_a) {
        this(uuid, va1_c, bu2Var, map, z, iArr, z2, nm2Var, j);
    }
}

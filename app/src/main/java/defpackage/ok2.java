package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ok2 {
    public final Object a = new Object();
    public a70$b b;
    public yl2 c;
    public yl2 d;
    public final pk2 e;
    public z60 f;
    public Context g;
    public final Map h;
    public final HashSet i;
    public int j;

    public ok2() {
        yl2 yl2VarP = vw1.p(null);
        yl2VarP.getClass();
        this.d = yl2VarP;
        pk2 pk2VarC = pk2.c();
        pk2VarC.getClass();
        this.e = pk2VarC;
        this.h = new HashMap();
        this.i = new HashSet();
        this.j = -1;
    }

    public static void a(ok2 ok2Var) {
        ok2Var.B();
        ok2Var.e.i(ok2Var.i);
    }

    public static yl2 b(z60 z60Var, Void r1) {
        return z60Var.l();
    }

    public static yl2 c(Function1 function1, Object obj) {
        return (yl2) function1.invoke(obj);
    }

    public static final /* synthetic */ u30 d(ok2 ok2Var, b60 b60Var, v40 v40Var) {
        return ok2Var.r(b60Var, v40Var);
    }

    public static final /* synthetic */ Map e(ok2 ok2Var) {
        return ok2Var.h;
    }

    public static final /* synthetic */ int f(ok2 ok2Var) {
        return ok2Var.t();
    }

    public static final /* synthetic */ z60 g(ok2 ok2Var) {
        return ok2Var.f;
    }

    public static final /* synthetic */ HashSet h(ok2 ok2Var) {
        return ok2Var.i;
    }

    public static final /* synthetic */ pk2 i(ok2 ok2Var) {
        return ok2Var.e;
    }

    public static final /* synthetic */ Object j(ok2 ok2Var) {
        return ok2Var.a;
    }

    public static final /* synthetic */ void k(ok2 ok2Var, int i) {
        ok2Var.w(i);
    }

    public static final /* synthetic */ void l(ok2 ok2Var, z60 z60Var) {
        ok2Var.f = z60Var;
    }

    public static /* synthetic */ r20 o(ok2 ok2Var, uk2 uk2Var, b60 b60Var, b60 b60Var2, uh0 uh0Var, uh0 uh0Var2, lf4 lf4Var, int i, Object obj) {
        if ((i & 4) != 0) {
            b60Var2 = null;
        }
        b60 b60Var3 = b60Var2;
        if ((i & 8) != 0) {
            uh0Var = uh0.d;
        }
        uh0 uh0Var3 = uh0Var;
        if ((i & 16) != 0) {
            uh0Var2 = uh0.d;
        }
        return ok2Var.n(uk2Var, b60Var, b60Var3, uh0Var3, uh0Var2, lf4Var);
    }

    public final yl2 A(boolean z) {
        yl2 yl2VarP;
        wy4.f(new nk2(this));
        z60 z60Var = this.f;
        if (z60Var != null) {
            z60Var.getClass();
            yl2VarP = z60Var.q();
        } else {
            yl2VarP = vw1.p(null);
        }
        yl2VarP.getClass();
        synchronized (this.a) {
            if (z) {
                try {
                    this.b = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.c = null;
            this.d = yl2VarP;
            this.h.clear();
            this.i.clear();
            y55 y55Var = y55.a;
        }
        this.f = null;
        this.g = null;
        return yl2VarP;
    }

    public void B() {
        v15.a("CX:unbindAll");
        try {
            wy4.b();
            k(this, 0);
            i(this).m(h(this));
            y55 y55Var = y55.a;
        } finally {
            v15.b();
        }
    }

    public r20 m(uk2 uk2Var, b60 b60Var, c75... c75VarArr) {
        uk2Var.getClass();
        b60Var.getClass();
        c75VarArr.getClass();
        v15.a("CX:bindToLifecycle");
        try {
            if (f(this) == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
            }
            k(this, 1);
            r20 r20VarO = o(this, uk2Var, b60Var, null, null, null, new xj2(be.s(c75VarArr), null, null, 6, null), 28, null);
            v15.b();
            return r20VarO;
        } catch (Throwable th) {
            v15.b();
            throw th;
        }
    }

    public final r20 n(uk2 uk2Var, b60 b60Var, b60 b60Var2, uh0 uh0Var, uh0 uh0Var2, lf4 lf4Var) {
        b50 b50Var;
        k3 k3Var;
        v15.a("CX:bindToLifecycle-internal");
        try {
            wy4.b();
            z60 z60VarG = g(this);
            z60VarG.getClass();
            b50 b50VarG = b60Var.g(z60VarG.h().m());
            b50VarG.getClass();
            b50VarG.q(true);
            v40 v40VarS = s(b60Var);
            v40VarS.getClass();
            k3 k3Var2 = (k3) v40VarS;
            if (b60Var2 != null) {
                z60 z60VarG2 = g(this);
                z60VarG2.getClass();
                b50 b50VarG2 = b60Var2.g(z60VarG2.h().m());
                b50VarG2.q(false);
                v40 v40VarS2 = s(b60Var2);
                v40VarS2.getClass();
                b50Var = b50VarG2;
                k3Var = (k3) v40VarS2;
            } else {
                b50Var = null;
                k3Var = null;
            }
            u40 u40VarE = u40.c.e(k3Var2, k3Var);
            kk2 kk2VarD = i(this).d(uk2Var, u40VarE);
            Collection collectionF = i(this).f();
            for (c75 c75Var : lf4Var.j()) {
                for (Object obj : collectionF) {
                    obj.getClass();
                    kk2 kk2Var = (kk2) obj;
                    if (kk2Var.v(c75Var) && !nc2.a(kk2Var.t(), uk2Var)) {
                        ao4 ao4Var = ao4.a;
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{c75Var}, 1)));
                    }
                }
            }
            if (kk2VarD == null) {
                pk2 pk2VarI = i(this);
                z60 z60VarG3 = g(this);
                z60VarG3.getClass();
                kk2VarD = pk2VarI.b(uk2Var, z60VarG3.i().b(b50VarG, b50Var, k3Var2, k3Var, uh0Var, uh0Var2));
            }
            if (lf4Var.j().isEmpty()) {
                kk2VarD.getClass();
            } else {
                pk2 pk2VarI2 = i(this);
                kk2VarD.getClass();
                z60 z60VarG4 = g(this);
                z60VarG4.getClass();
                pk2VarI2.a(kk2VarD, lf4Var, z60VarG4.g().f());
                h(this).add(pk2$a.a(uk2Var, u40VarE));
            }
            v15.b();
            return kk2VarD;
        } catch (Throwable th) {
            v15.b();
            throw th;
        }
    }

    public final void p(a70 a70Var) {
        a70Var.getClass();
        v15.a("CX:configureInstanceInternal");
        try {
            synchronized (j(this)) {
                hw3.g(a70Var);
                hw3.j(u() == null, "CameraX has already been configured. To use a different configuration, shutdown() must be called.");
                x(new ok2$a(a70Var));
                y55 y55Var = y55.a;
            }
            v15.b();
        } catch (Throwable th) {
            v15.b();
            throw th;
        }
    }

    public List q() {
        v15.a("CX:getAvailableCameraInfos");
        try {
            ArrayList arrayList = new ArrayList();
            z60 z60VarG = g(this);
            z60VarG.getClass();
            LinkedHashSet linkedHashSetM = z60VarG.h().m();
            linkedHashSetM.getClass();
            Iterator it = linkedHashSetM.iterator();
            while (it.hasNext()) {
                v40 v40VarB = ((b50) it.next()).b();
                v40VarB.getClass();
                arrayList.add(v40VarB);
            }
            v15.b();
            return arrayList;
        } catch (Throwable th) {
            v15.b();
            throw th;
        }
    }

    public final u30 r(b60 b60Var, v40 v40Var) {
        Iterator it = b60Var.c().iterator();
        it.getClass();
        u30 u30Var = null;
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            s40 s40Var = (s40) next;
            if (!nc2.a(s40Var.getIdentifier(), s40.a)) {
                w30 w30VarA = id1.a(s40Var.getIdentifier());
                Context context = this.g;
                context.getClass();
                u30 u30VarB = w30VarA.b(v40Var, context);
                if (u30VarB == null) {
                    continue;
                } else {
                    if (u30Var != null) {
                        xm5.a("Cannot apply multiple extended camera configs at the same time.");
                        return null;
                    }
                    u30Var = u30VarB;
                }
            }
        }
        return u30Var == null ? x30.a() : u30Var;
    }

    public v40 s(b60 b60Var) {
        Object k3Var;
        b60Var.getClass();
        v15.a("CX:getCameraInfo");
        try {
            z60 z60VarG = g(this);
            z60VarG.getClass();
            w40 w40VarL = b60Var.g(z60VarG.h().m()).l();
            w40VarL.getClass();
            u30 u30VarD = d(this, b60Var, w40VarL);
            u40$a u40_a = u40.c;
            String strG = w40VarL.g();
            strG.getClass();
            u40 u40VarB = u40_a.b(strG, null, u30VarD.X());
            synchronized (j(this)) {
                try {
                    k3Var = e(this).get(u40VarB);
                    if (k3Var == null) {
                        k3Var = new k3(w40VarL, u30VarD);
                        e(this).put(u40VarB, k3Var);
                    }
                    y55 y55Var = y55.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            k3 k3Var2 = (k3) k3Var;
            v15.b();
            return k3Var2;
        } catch (Throwable th2) {
            v15.b();
            throw th2;
        }
    }

    public final int t() {
        z60 z60Var = this.f;
        if (z60Var == null) {
            return 0;
        }
        z60Var.getClass();
        return z60Var.g().f().e();
    }

    public final a70$b u() {
        return this.b;
    }

    public final yl2 v(Context context, a70 a70Var) {
        context.getClass();
        synchronized (this.a) {
            yl2 yl2Var = this.c;
            if (yl2Var != null) {
                yl2Var.getClass();
                return yl2Var;
            }
            if (a70Var != null) {
                p(a70Var);
            }
            z60 z60Var = new z60(context, this.b);
            y(z60Var.j());
            lw1 lw1VarF = lw1.b(this.d).f(new mk2(new lk2(z60Var)), b70.a());
            lw1VarF.getClass();
            this.c = lw1VarF;
            vw1.j(lw1VarF, new ok2$b(this, z60Var, context), b70.a());
            yl2 yl2VarS = vw1.s(lw1VarF);
            yl2VarS.getClass();
            return yl2VarS;
        }
    }

    public final void w(int i) {
        z60 z60Var = this.f;
        if (z60Var == null) {
            return;
        }
        z60Var.getClass();
        z60Var.g().f().h(i);
    }

    public final void x(a70$b a70_b) {
        this.b = a70_b;
    }

    public void y(int i) {
        this.j = i;
    }

    public final void z(Context context) {
        this.g = context;
    }
}

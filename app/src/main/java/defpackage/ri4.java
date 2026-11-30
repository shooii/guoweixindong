package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.b$c;
import com.bumptech.glide.c;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ri4 implements q54, aj4, y64 {
    public static final boolean D = Log.isLoggable("GlideRequest", 2);
    public int A;
    public boolean B;
    public RuntimeException C;
    public int a;
    public final String b;
    public final pm4 c;
    public final Object d;
    public final s54 e;
    public final Context f;
    public final c g;
    public final Object h;
    public final Class i;
    public final fo j;
    public final int k;
    public final int l;
    public final mx3 m;
    public final dw4 n;
    public final List o;
    public final c35 p;
    public final Executor q;
    public u64 r;
    public l81$d s;
    public long t;
    public volatile l81 u;
    public ri4$a v;
    public Drawable w;
    public Drawable x;
    public Drawable y;
    public int z;

    public ri4(Context context, c cVar, Object obj, Object obj2, Class cls, fo foVar, int i, int i2, mx3 mx3Var, dw4 dw4Var, w54 w54Var, List list, s54 s54Var, l81 l81Var, c35 c35Var, Executor executor) {
        this.b = D ? String.valueOf(super.hashCode()) : null;
        this.c = pm4.a();
        this.d = obj;
        this.f = context;
        this.g = cVar;
        this.h = obj2;
        this.i = cls;
        this.j = foVar;
        this.k = i;
        this.l = i2;
        this.m = mx3Var;
        this.n = dw4Var;
        this.o = list;
        this.e = s54Var;
        this.u = l81Var;
        this.p = c35Var;
        this.q = executor;
        this.v = ri4$a.PENDING;
        if (this.C == null && cVar.g().a(b$c.class)) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    public static int u(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    public static ri4 x(Context context, c cVar, Object obj, Object obj2, Class cls, fo foVar, int i, int i2, mx3 mx3Var, dw4 dw4Var, w54 w54Var, List list, s54 s54Var, l81 l81Var, c35 c35Var, Executor executor) {
        return new ri4(context, cVar, obj, obj2, cls, foVar, i, i2, mx3Var, dw4Var, w54Var, list, s54Var, l81Var, c35Var, executor);
    }

    public final void A() {
        if (k()) {
            Drawable drawableP = this.h == null ? p() : null;
            if (drawableP == null) {
                drawableP = o();
            }
            if (drawableP == null) {
                drawableP = q();
            }
            this.n.g(drawableP);
        }
    }

    @Override // defpackage.q54
    public boolean a() {
        boolean z;
        synchronized (this.d) {
            z = this.v == ri4$a.COMPLETE;
        }
        return z;
    }

    @Override // defpackage.y64
    public void b(yx1 yx1Var) {
        y(yx1Var, 5);
    }

    @Override // defpackage.q54
    public void begin() {
        synchronized (this.d) {
            try {
                i();
                this.c.c();
                this.t = sn2.b();
                Object obj = this.h;
                if (obj == null) {
                    if (b85.t(this.k, this.l)) {
                        this.z = this.k;
                        this.A = this.l;
                    }
                    y(new yx1("Received null model"), p() == null ? 5 : 3);
                    return;
                }
                ri4$a ri4_a = this.v;
                ri4$a ri4_a2 = ri4$a.RUNNING;
                if (ri4_a == ri4_a2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (ri4_a == ri4$a.COMPLETE) {
                    c(this.r, qn0.MEMORY_CACHE, false);
                    return;
                }
                n(obj);
                this.a = cy1.b("GlideRequest");
                ri4$a ri4_a3 = ri4$a.WAITING_FOR_SIZE;
                this.v = ri4_a3;
                if (b85.t(this.k, this.l)) {
                    d(this.k, this.l);
                } else {
                    this.n.a(this);
                }
                ri4$a ri4_a4 = this.v;
                if ((ri4_a4 == ri4_a2 || ri4_a4 == ri4_a3) && k()) {
                    this.n.c(q());
                }
                if (D) {
                    t("finished run method in " + sn2.a(this.t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.y64
    public void c(u64 u64Var, qn0 qn0Var, boolean z) {
        this.c.c();
        u64 u64Var2 = null;
        try {
            synchronized (this.d) {
                try {
                    this.s = null;
                    if (u64Var == null) {
                        b(new yx1("Expected to receive a Resource<R> with an object of " + this.i + " inside, but instead got null."));
                        return;
                    }
                    Object obj = u64Var.get();
                    try {
                        if (obj == null || !this.i.isAssignableFrom(obj.getClass())) {
                            this.r = null;
                            StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                            sb.append(this.i);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(u64Var);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            b(new yx1(sb.toString()));
                        } else if (l()) {
                            z(u64Var, obj, qn0Var, z);
                            return;
                        } else {
                            this.r = null;
                            this.v = ri4$a.COMPLETE;
                            cy1.f("GlideRequest", this.a);
                        }
                        this.u.k(u64Var);
                    } catch (Throwable th) {
                        u64Var2 = u64Var;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (u64Var2 != null) {
                this.u.k(u64Var2);
            }
            throw th3;
        }
    }

    @Override // defpackage.q54
    public void clear() {
        synchronized (this.d) {
            try {
                i();
                this.c.c();
                ri4$a ri4_a = this.v;
                ri4$a ri4_a2 = ri4$a.CLEARED;
                if (ri4_a == ri4_a2) {
                    return;
                }
                m();
                u64 u64Var = this.r;
                if (u64Var != null) {
                    this.r = null;
                } else {
                    u64Var = null;
                }
                if (j()) {
                    this.n.d(q());
                }
                cy1.f("GlideRequest", this.a);
                this.v = ri4_a2;
                if (u64Var != null) {
                    this.u.k(u64Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.aj4
    public void d(int i, int i2) throws Throwable {
        Object obj;
        this.c.c();
        Object obj2 = this.d;
        synchronized (obj2) {
            try {
                try {
                    boolean z = D;
                    if (z) {
                        t("Got onSizeReady in " + sn2.a(this.t));
                    }
                    if (this.v != ri4$a.WAITING_FOR_SIZE) {
                        return;
                    }
                    ri4$a ri4_a = ri4$a.RUNNING;
                    this.v = ri4_a;
                    float fX = this.j.x();
                    this.z = u(i, fX);
                    this.A = u(i2, fX);
                    if (z) {
                        t("finished setup for calling load in " + sn2.a(this.t));
                    }
                    try {
                        try {
                            try {
                                this.s = this.u.f(this.g, this.h, this.j.w(), this.z, this.A, this.j.v(), this.i, this.m, this.j.j(), this.j.z(), this.j.J(), this.j.F(), this.j.p(), this.j.D(), this.j.B(), this.j.A(), this.j.o(), this, this.q);
                                if (this.v != ri4_a) {
                                    this.s = null;
                                }
                                if (z) {
                                    t("finished onSizeReady in " + sn2.a(this.t));
                                }
                            } catch (Throwable th) {
                                th = th;
                                obj = obj2;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            obj = obj2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = obj2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                obj = obj2;
            }
        }
    }

    @Override // defpackage.q54
    public boolean e() {
        boolean z;
        synchronized (this.d) {
            z = this.v == ri4$a.CLEARED;
        }
        return z;
    }

    @Override // defpackage.y64
    public Object f() {
        this.c.c();
        return this.d;
    }

    @Override // defpackage.q54
    public boolean g() {
        boolean z;
        synchronized (this.d) {
            z = this.v == ri4$a.COMPLETE;
        }
        return z;
    }

    @Override // defpackage.q54
    public boolean h(q54 q54Var) {
        int i;
        int i2;
        Object obj;
        Class cls;
        fo foVar;
        mx3 mx3Var;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class cls2;
        fo foVar2;
        mx3 mx3Var2;
        int size2;
        if (!(q54Var instanceof ri4)) {
            return false;
        }
        synchronized (this.d) {
            try {
                i = this.k;
                i2 = this.l;
                obj = this.h;
                cls = this.i;
                foVar = this.j;
                mx3Var = this.m;
                List list = this.o;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        ri4 ri4Var = (ri4) q54Var;
        synchronized (ri4Var.d) {
            try {
                i3 = ri4Var.k;
                i4 = ri4Var.l;
                obj2 = ri4Var.h;
                cls2 = ri4Var.i;
                foVar2 = ri4Var.j;
                mx3Var2 = ri4Var.m;
                List list2 = ri4Var.o;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i == i3 && i2 == i4 && b85.b(obj, obj2) && cls.equals(cls2) && foVar.equals(foVar2) && mx3Var == mx3Var2 && size == size2;
    }

    public final void i() {
        if (this.B) {
            uk5.a("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // defpackage.q54
    public boolean isRunning() {
        boolean z;
        synchronized (this.d) {
            try {
                ri4$a ri4_a = this.v;
                z = ri4_a == ri4$a.RUNNING || ri4_a == ri4$a.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean j() {
        s54 s54Var = this.e;
        return s54Var == null || s54Var.b(this);
    }

    public final boolean k() {
        s54 s54Var = this.e;
        return s54Var == null || s54Var.f(this);
    }

    public final boolean l() {
        s54 s54Var = this.e;
        return s54Var == null || s54Var.i(this);
    }

    public final void m() {
        i();
        this.c.c();
        this.n.f(this);
        l81$d l81_d = this.s;
        if (l81_d != null) {
            l81_d.a();
            this.s = null;
        }
    }

    public final void n(Object obj) {
        List list = this.o;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ch5.a(it.next());
        }
    }

    public final Drawable o() {
        if (this.w == null) {
            Drawable drawableL = this.j.l();
            this.w = drawableL;
            if (drawableL == null && this.j.k() > 0) {
                this.w = s(this.j.k());
            }
        }
        return this.w;
    }

    public final Drawable p() {
        if (this.y == null) {
            Drawable drawableM = this.j.m();
            this.y = drawableM;
            if (drawableM == null && this.j.n() > 0) {
                this.y = s(this.j.n());
            }
        }
        return this.y;
    }

    @Override // defpackage.q54
    public void pause() {
        synchronized (this.d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Drawable q() {
        if (this.x == null) {
            Drawable drawableS = this.j.s();
            this.x = drawableS;
            if (drawableS == null && this.j.t() > 0) {
                this.x = s(this.j.t());
            }
        }
        return this.x;
    }

    public final boolean r() {
        s54 s54Var = this.e;
        return s54Var == null || !s54Var.getRoot().a();
    }

    public final Drawable s(int i) {
        return o31.a(this.f, i, this.j.y() != null ? this.j.y() : this.f.getTheme());
    }

    public final void t(String str) {
        Log.v("GlideRequest", str + " this: " + this.b);
    }

    public String toString() {
        Object obj;
        Class cls;
        synchronized (this.d) {
            obj = this.h;
            cls = this.i;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    public final void v() {
        s54 s54Var = this.e;
        if (s54Var != null) {
            s54Var.c(this);
        }
    }

    public final void w() {
        s54 s54Var = this.e;
        if (s54Var != null) {
            s54Var.d(this);
        }
    }

    public final void y(yx1 yx1Var, int i) {
        this.c.c();
        synchronized (this.d) {
            try {
                yx1Var.setOrigin(this.C);
                int iH = this.g.h();
                if (iH <= i) {
                    Log.w("Glide", "Load failed for [" + this.h + "] with dimensions [" + this.z + "x" + this.A + "]", yx1Var);
                    if (iH <= 4) {
                        yx1Var.logRootCauses("Glide");
                    }
                }
                this.s = null;
                this.v = ri4$a.FAILED;
                v();
                this.B = true;
                try {
                    List list = this.o;
                    if (list != null) {
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            ch5.a(it.next());
                            r();
                            throw null;
                        }
                    }
                    A();
                    this.B = false;
                    cy1.f("GlideRequest", this.a);
                } catch (Throwable th) {
                    this.B = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void z(u64 u64Var, Object obj, qn0 qn0Var, boolean z) {
        boolean zR = r();
        this.v = ri4$a.COMPLETE;
        this.r = u64Var;
        if (this.g.h() <= 3) {
            obj.getClass();
            Objects.toString(qn0Var);
            Objects.toString(this.h);
            sn2.a(this.t);
        }
        w();
        this.B = true;
        try {
            List list = this.o;
            if (list != null) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    ch5.a(it.next());
                    throw null;
                }
            }
            this.n.b(obj, this.p.a(qn0Var, zR));
            this.B = false;
            cy1.f("GlideRequest", this.a);
        } catch (Throwable th) {
            this.B = false;
            throw th;
        }
    }
}

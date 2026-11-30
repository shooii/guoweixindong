package defpackage;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wt4 {
    public static final Range q = nn4.a;
    public final Object a = new Object();
    public final Size b;
    public final l51 c;
    public final Range d;
    public final b50 e;
    public final boolean f;
    public final int g;
    public final yl2 h;
    public final iy$a i;
    public final yl2 j;
    public final iy$a k;
    public final iy$a l;
    public final zw0 m;
    public wt4$h n;
    public wt4$i o;
    public Executor p;

    public wt4(Size size, b50 b50Var, boolean z, l51 l51Var, int i, Range range, Runnable runnable) {
        this.b = size;
        this.e = b50Var;
        this.f = z;
        hw3.b(l51Var.e(), "SurfaceRequest's DynamicRange must always be fully specified.");
        this.c = l51Var;
        this.g = i;
        this.d = range;
        String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        AtomicReference atomicReference = new AtomicReference(null);
        yl2 yl2VarA = iy.a(new qt4(atomicReference, str));
        iy$a iy_a = (iy$a) hw3.g((iy$a) atomicReference.get());
        this.l = iy_a;
        AtomicReference atomicReference2 = new AtomicReference(null);
        yl2 yl2VarA2 = iy.a(new rt4(atomicReference2, str));
        this.j = yl2VarA2;
        vw1.j(yl2VarA2, new wt4$a(this, iy_a, yl2VarA), b70.a());
        iy$a iy_a2 = (iy$a) hw3.g((iy$a) atomicReference2.get());
        AtomicReference atomicReference3 = new AtomicReference(null);
        yl2 yl2VarA3 = iy.a(new st4(atomicReference3, str));
        this.h = yl2VarA3;
        this.i = (iy$a) hw3.g((iy$a) atomicReference3.get());
        wt4$b wt4_b = new wt4$b(this, size, 34);
        this.m = wt4_b;
        yl2 yl2VarK = wt4_b.k();
        vw1.j(yl2VarA3, new wt4$c(this, yl2VarK, iy_a2, str), b70.a());
        yl2VarK.a(new tt4(this), b70.a());
        this.k = q(b70.a(), runnable);
    }

    public static /* synthetic */ Object a(AtomicReference atomicReference, String str, iy$a iy_a) {
        atomicReference.set(iy_a);
        return str + "-cancellation";
    }

    public static /* synthetic */ void b(wt4$i wt4_i, wt4$h wt4_h) {
        wt4_i.a(wt4_h);
    }

    public static /* synthetic */ Object c(AtomicReference atomicReference, String str, iy$a iy_a) {
        atomicReference.set(iy_a);
        return str + "-Surface";
    }

    public static /* synthetic */ void d(wt4 wt4Var) {
        wt4Var.h.cancel(true);
    }

    public static /* synthetic */ void e(yj0 yj0Var, Surface surface) {
        yj0Var.accept(wt4$g.c(3, surface));
    }

    public static /* synthetic */ void f(yj0 yj0Var, Surface surface) {
        yj0Var.accept(wt4$g.c(2, surface));
    }

    public static /* synthetic */ Object g(wt4 wt4Var, AtomicReference atomicReference, iy$a iy_a) {
        wt4Var.getClass();
        atomicReference.set(iy_a);
        return "SurfaceRequest-surface-recreation(" + wt4Var.hashCode() + ")";
    }

    public static /* synthetic */ void h(wt4$i wt4_i, wt4$h wt4_h) {
        wt4_i.a(wt4_h);
    }

    public static /* synthetic */ void i(yj0 yj0Var, Surface surface) {
        yj0Var.accept(wt4$g.c(4, surface));
    }

    public static /* synthetic */ Object j(AtomicReference atomicReference, String str, iy$a iy_a) {
        atomicReference.set(iy_a);
        return str + "-status";
    }

    public void k(Executor executor, Runnable runnable) {
        this.l.a(runnable, executor);
    }

    public void l() {
        synchronized (this.a) {
            this.o = null;
            this.p = null;
        }
    }

    public b50 m() {
        return this.e;
    }

    public zw0 n() {
        return this.m;
    }

    public l51 o() {
        return this.c;
    }

    public Size p() {
        return this.b;
    }

    public final iy$a q(Executor executor, Runnable runnable) {
        AtomicReference atomicReference = new AtomicReference(null);
        vw1.j(iy.a(new vt4(this, atomicReference)), new wt4$e(this, runnable), executor);
        return (iy$a) hw3.g((iy$a) atomicReference.get());
    }

    public boolean r() {
        w();
        return this.k.c(null);
    }

    public boolean s() {
        return this.f;
    }

    public void t(Surface surface, Executor executor, yj0 yj0Var) {
        if (!surface.isValid()) {
            executor.execute(new nt4(yj0Var, surface));
            return;
        }
        if (this.i.c(surface) || this.h.isCancelled()) {
            vw1.j(this.j, new wt4$d(this, yj0Var, surface), executor);
            return;
        }
        hw3.i(this.h.isDone());
        try {
            this.h.get();
            executor.execute(new ot4(yj0Var, surface));
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new pt4(yj0Var, surface));
        }
    }

    public void u(Executor executor, wt4$i wt4_i) {
        wt4$h wt4_h;
        synchronized (this.a) {
            this.o = wt4_i;
            this.p = executor;
            wt4_h = this.n;
        }
        if (wt4_h != null) {
            executor.execute(new ut4(wt4_i, wt4_h));
        }
    }

    public void v(wt4$h wt4_h) {
        wt4$i wt4_i;
        Executor executor;
        synchronized (this.a) {
            this.n = wt4_h;
            wt4_i = this.o;
            executor = this.p;
        }
        if (wt4_i == null || executor == null) {
            return;
        }
        executor.execute(new mt4(wt4_i, wt4_h));
    }

    public boolean w() {
        return this.i.f(new zw0$b("Surface request will not complete."));
    }
}

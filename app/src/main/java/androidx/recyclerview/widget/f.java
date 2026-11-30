package androidx.recyclerview.widget;

import defpackage.y15;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static Comparator f = new f$a();
    public long b;
    public long c;
    public ArrayList a = new ArrayList();
    public ArrayList d = new ArrayList();

    public static boolean e(RecyclerView recyclerView, int i) {
        int iJ = recyclerView.f.j();
        for (int i2 = 0; i2 < iJ; i2++) {
            RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(recyclerView.f.i(i2));
            if (recyclerView$f0J0.c == i && !recyclerView$f0J0.u()) {
                return true;
            }
        }
        return false;
    }

    public void a(RecyclerView recyclerView) {
        this.a.add(recyclerView);
    }

    public final void b() {
        f$c f_c;
        int size = this.a.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = (RecyclerView) this.a.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.j0.c(recyclerView, false);
                i += recyclerView.j0.d;
            }
        }
        this.d.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = (RecyclerView) this.a.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                f$b f_b = recyclerView2.j0;
                int iAbs = Math.abs(f_b.a) + Math.abs(f_b.b);
                for (int i5 = 0; i5 < f_b.d * 2; i5 += 2) {
                    if (i3 >= this.d.size()) {
                        f_c = new f$c();
                        this.d.add(f_c);
                    } else {
                        f_c = (f$c) this.d.get(i3);
                    }
                    int[] iArr = f_b.c;
                    int i6 = iArr[i5 + 1];
                    f_c.a = i6 <= iAbs;
                    f_c.b = iAbs;
                    f_c.c = i6;
                    f_c.d = recyclerView2;
                    f_c.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.d, f);
    }

    public final void c(f$c f_c, long j) {
        RecyclerView$f0 recyclerView$f0I = i(f_c.d, f_c.e, f_c.a ? Long.MAX_VALUE : j);
        if (recyclerView$f0I == null || recyclerView$f0I.b == null || !recyclerView$f0I.t() || recyclerView$f0I.u()) {
            return;
        }
        h((RecyclerView) recyclerView$f0I.b.get(), j);
    }

    public final void d(long j) {
        for (int i = 0; i < this.d.size(); i++) {
            f$c f_c = (f$c) this.d.get(i);
            if (f_c.d == null) {
                return;
            }
            c(f_c, j);
            f_c.a();
        }
    }

    public void f(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.b == 0) {
            this.b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.j0.e(i, i2);
    }

    public void g(long j) {
        b();
        d(j);
    }

    public final void h(RecyclerView recyclerView, long j) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.E && recyclerView.f.j() != 0) {
            recyclerView.b1();
        }
        f$b f_b = recyclerView.j0;
        f_b.c(recyclerView, true);
        if (f_b.d != 0) {
            try {
                y15.a("RV Nested Prefetch");
                recyclerView.k0.f(recyclerView.m);
                for (int i = 0; i < f_b.d * 2; i += 2) {
                    i(recyclerView, f_b.c[i], j);
                }
                y15.b();
            } catch (Throwable th) {
                y15.b();
                throw th;
            }
        }
    }

    public final RecyclerView$f0 i(RecyclerView recyclerView, int i, long j) {
        if (e(recyclerView, i)) {
            return null;
        }
        RecyclerView$w recyclerView$w = recyclerView.c;
        try {
            recyclerView.L0();
            RecyclerView$f0 recyclerView$f0N = recyclerView$w.N(i, false, j);
            if (recyclerView$f0N != null) {
                if (!recyclerView$f0N.t() || recyclerView$f0N.u()) {
                    recyclerView$w.a(recyclerView$f0N, false);
                } else {
                    recyclerView$w.G(recyclerView$f0N.a);
                }
            }
            return recyclerView$f0N;
        } finally {
            recyclerView.N0(false);
        }
    }

    public void j(RecyclerView recyclerView) {
        this.a.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            y15.a("RV Prefetch");
            if (!this.a.isEmpty()) {
                int size = this.a.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = (RecyclerView) this.a.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.c);
                }
            }
        } finally {
            this.b = 0L;
            y15.b();
        }
    }
}

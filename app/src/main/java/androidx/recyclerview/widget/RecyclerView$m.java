package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class RecyclerView$m {
    public RecyclerView$m$a a = null;
    public ArrayList b = new ArrayList();
    public long c = 120;
    public long d = 120;
    public long e = 250;
    public long f = 250;

    public static int e(RecyclerView$f0 recyclerView$f0) {
        int i = recyclerView$f0.j;
        int i2 = i & 14;
        if (recyclerView$f0.u()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int iO = recyclerView$f0.o();
            int iJ = recyclerView$f0.j();
            if (iO != -1 && iJ != -1 && iO != iJ) {
                return i2 | 2048;
            }
        }
        return i2;
    }

    public abstract boolean a(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2);

    public abstract boolean b(RecyclerView$f0 recyclerView$f0, RecyclerView$f0 recyclerView$f1, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2);

    public abstract boolean c(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2);

    public abstract boolean d(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2);

    public abstract boolean f(RecyclerView$f0 recyclerView$f0);

    public boolean g(RecyclerView$f0 recyclerView$f0, List list) {
        return f(recyclerView$f0);
    }

    public final void h(RecyclerView$f0 recyclerView$f0) {
        r(recyclerView$f0);
        RecyclerView$m$a recyclerView$m$a = this.a;
        if (recyclerView$m$a != null) {
            recyclerView$m$a.a(recyclerView$f0);
        }
    }

    public final void i() {
        int size = this.b.size();
        ArrayList arrayList = this.b;
        if (size <= 0) {
            arrayList.clear();
        } else {
            ch5.a(arrayList.get(0));
            throw null;
        }
    }

    public abstract void j(RecyclerView$f0 recyclerView$f0);

    public abstract void k();

    public long l() {
        return this.c;
    }

    public long m() {
        return this.f;
    }

    public long n() {
        return this.e;
    }

    public long o() {
        return this.d;
    }

    public abstract boolean p();

    public RecyclerView$m$b q() {
        return new RecyclerView$m$b();
    }

    public RecyclerView$m$b s(RecyclerView$b0 recyclerView$b0, RecyclerView$f0 recyclerView$f0) {
        return q().a(recyclerView$f0);
    }

    public RecyclerView$m$b t(RecyclerView$b0 recyclerView$b0, RecyclerView$f0 recyclerView$f0, int i, List list) {
        return q().a(recyclerView$f0);
    }

    public abstract void u();

    public void v(RecyclerView$m$a recyclerView$m$a) {
        this.a = recyclerView$m$a;
    }

    public void r(RecyclerView$f0 recyclerView$f0) {
    }
}

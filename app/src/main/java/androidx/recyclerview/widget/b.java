package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup$LayoutParams;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    public final b$b a;
    public final b$a b = new b$a();
    public final List c = new ArrayList();

    public b(b$b b_b) {
        this.a = b_b;
    }

    public void a(View view, int i, boolean z) {
        int iC = i < 0 ? this.a.c() : h(i);
        this.b.e(iC, z);
        if (z) {
            l(view);
        }
        this.a.f(view, iC);
    }

    public void b(View view, boolean z) {
        a(view, -1, z);
    }

    public void c(View view, int i, ViewGroup$LayoutParams viewGroup$LayoutParams, boolean z) {
        int iC = i < 0 ? this.a.c() : h(i);
        this.b.e(iC, z);
        if (z) {
            l(view);
        }
        this.a.k(view, iC, viewGroup$LayoutParams);
    }

    public void d(int i) {
        int iH = h(i);
        this.b.f(iH);
        this.a.e(iH);
    }

    public View e(int i) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = (View) this.c.get(i2);
            RecyclerView$f0 recyclerView$f0D = this.a.d(view);
            if (recyclerView$f0D.n() == i && !recyclerView$f0D.u() && !recyclerView$f0D.w()) {
                return view;
            }
        }
        return null;
    }

    public View f(int i) {
        return this.a.a(h(i));
    }

    public int g() {
        return this.a.c() - this.c.size();
    }

    public final int h(int i) {
        if (i < 0) {
            return -1;
        }
        int iC = this.a.c();
        int i2 = i;
        while (i2 < iC) {
            int iB = i - (i2 - this.b.b(i2));
            if (iB == 0) {
                while (this.b.d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iB;
        }
        return -1;
    }

    public View i(int i) {
        return this.a.a(i);
    }

    public int j() {
        return this.a.c();
    }

    public void k(View view) {
        int iH = this.a.h(view);
        if (iH < 0) {
            b.a("view is not a child, cannot hide ", view);
        } else {
            this.b.h(iH);
            l(view);
        }
    }

    public final void l(View view) {
        this.c.add(view);
        this.a.b(view);
    }

    public int m(View view) {
        int iH = this.a.h(view);
        if (iH == -1 || this.b.d(iH)) {
            return -1;
        }
        return iH - this.b.b(iH);
    }

    public boolean n(View view) {
        return this.c.contains(view);
    }

    public void o() {
        this.b.g();
        int size = this.c.size();
        while (true) {
            size--;
            b$b b_b = this.a;
            if (size < 0) {
                b_b.g();
                return;
            } else {
                b_b.i((View) this.c.get(size));
                this.c.remove(size);
            }
        }
    }

    public void p(View view) {
        int iH = this.a.h(view);
        if (iH < 0) {
            return;
        }
        if (this.b.f(iH)) {
            t(view);
        }
        this.a.j(iH);
    }

    public void q(int i) {
        int iH = h(i);
        View viewA = this.a.a(iH);
        if (viewA == null) {
            return;
        }
        if (this.b.f(iH)) {
            t(viewA);
        }
        this.a.j(iH);
    }

    public boolean r(View view) {
        int iH = this.a.h(view);
        if (iH == -1) {
            t(view);
            return true;
        }
        if (!this.b.d(iH)) {
            return false;
        }
        this.b.f(iH);
        t(view);
        this.a.j(iH);
        return true;
    }

    public void s(View view) {
        int iH = this.a.h(view);
        if (iH < 0) {
            b.a("view is not a child, cannot hide ", view);
        } else if (this.b.d(iH)) {
            this.b.a(iH);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public final boolean t(View view) {
        if (!this.c.remove(view)) {
            return false;
        }
        this.a.i(view);
        return true;
    }

    public String toString() {
        return this.b.toString() + ", hidden list:" + this.c.size();
    }
}

package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class StaggeredGridLayoutManager$f {
    public ArrayList a = new ArrayList();
    public int b = Integer.MIN_VALUE;
    public int c = Integer.MIN_VALUE;
    public int d = 0;
    public final int e;
    public final /* synthetic */ StaggeredGridLayoutManager f;

    public StaggeredGridLayoutManager$f(StaggeredGridLayoutManager staggeredGridLayoutManager, int i) {
        this.f = staggeredGridLayoutManager;
        this.e = i;
    }

    public void a(View view) {
        StaggeredGridLayoutManager$c staggeredGridLayoutManager$cN = n(view);
        staggeredGridLayoutManager$cN.e = this;
        this.a.add(view);
        this.c = Integer.MIN_VALUE;
        if (this.a.size() == 1) {
            this.b = Integer.MIN_VALUE;
        }
        if (staggeredGridLayoutManager$cN.c() || staggeredGridLayoutManager$cN.b()) {
            this.d += this.f.u.e(view);
        }
    }

    public void b(boolean z, int i) {
        int iL = z ? l(Integer.MIN_VALUE) : p(Integer.MIN_VALUE);
        e();
        if (iL == Integer.MIN_VALUE) {
            return;
        }
        if (!z || iL >= this.f.u.i()) {
            if (z || iL <= this.f.u.m()) {
                if (i != Integer.MIN_VALUE) {
                    iL += i;
                }
                this.c = iL;
                this.b = iL;
            }
        }
    }

    public void c() {
        StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$aF;
        ArrayList arrayList = this.a;
        View view = (View) arrayList.get(arrayList.size() - 1);
        StaggeredGridLayoutManager$c staggeredGridLayoutManager$cN = n(view);
        this.c = this.f.u.d(view);
        if (staggeredGridLayoutManager$cN.f && (staggeredGridLayoutManager$d$aF = this.f.E.f(staggeredGridLayoutManager$cN.a())) != null && staggeredGridLayoutManager$d$aF.b == 1) {
            this.c += staggeredGridLayoutManager$d$aF.a(this.e);
        }
    }

    public void d() {
        StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$aF;
        View view = (View) this.a.get(0);
        StaggeredGridLayoutManager$c staggeredGridLayoutManager$cN = n(view);
        this.b = this.f.u.g(view);
        if (staggeredGridLayoutManager$cN.f && (staggeredGridLayoutManager$d$aF = this.f.E.f(staggeredGridLayoutManager$cN.a())) != null && staggeredGridLayoutManager$d$aF.b == -1) {
            this.b -= staggeredGridLayoutManager$d$aF.a(this.e);
        }
    }

    public void e() {
        this.a.clear();
        q();
        this.d = 0;
    }

    public int f() {
        boolean z = this.f.z;
        ArrayList arrayList = this.a;
        return z ? i(arrayList.size() - 1, -1, true) : i(0, arrayList.size(), true);
    }

    public int g() {
        boolean z = this.f.z;
        ArrayList arrayList = this.a;
        return z ? i(0, arrayList.size(), true) : i(arrayList.size() - 1, -1, true);
    }

    public int h(int i, int i2, boolean z, boolean z2, boolean z3) {
        int iM = this.f.u.m();
        int i3 = this.f.u.i();
        int i4 = i2 > i ? 1 : -1;
        while (i != i2) {
            View view = (View) this.a.get(i);
            int iG = this.f.u.g(view);
            int iD = this.f.u.d(view);
            boolean z4 = false;
            boolean z5 = !z3 ? iG >= i3 : iG > i3;
            if (!z3 ? iD > iM : iD >= iM) {
                z4 = true;
            }
            if (z5 && z4) {
                if (z && z2) {
                    if (iG >= iM && iD <= i3) {
                        return this.f.h0(view);
                    }
                } else {
                    if (z2) {
                        return this.f.h0(view);
                    }
                    if (iG < iM || iD > i3) {
                        return this.f.h0(view);
                    }
                }
            }
            i += i4;
        }
        return -1;
    }

    public int i(int i, int i2, boolean z) {
        return h(i, i2, false, false, z);
    }

    public int j() {
        return this.d;
    }

    public int k() {
        int i = this.c;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        c();
        return this.c;
    }

    public int l(int i) {
        int i2 = this.c;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.a.size() == 0) {
            return i;
        }
        c();
        return this.c;
    }

    public View m(int i, int i2) {
        ArrayList arrayList = this.a;
        View view = null;
        if (i2 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) this.a.get(size);
                StaggeredGridLayoutManager staggeredGridLayoutManager = this.f;
                if (staggeredGridLayoutManager.z && staggeredGridLayoutManager.h0(view2) >= i) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager2 = this.f;
                if ((!staggeredGridLayoutManager2.z && staggeredGridLayoutManager2.h0(view2) <= i) || !view2.hasFocusable()) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            View view3 = (View) this.a.get(i3);
            StaggeredGridLayoutManager staggeredGridLayoutManager3 = this.f;
            if (staggeredGridLayoutManager3.z && staggeredGridLayoutManager3.h0(view3) <= i) {
                break;
            }
            StaggeredGridLayoutManager staggeredGridLayoutManager4 = this.f;
            if ((!staggeredGridLayoutManager4.z && staggeredGridLayoutManager4.h0(view3) >= i) || !view3.hasFocusable()) {
                break;
            }
            i3++;
            view = view3;
        }
        return view;
    }

    public StaggeredGridLayoutManager$c n(View view) {
        return (StaggeredGridLayoutManager$c) view.getLayoutParams();
    }

    public int o() {
        int i = this.b;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        d();
        return this.b;
    }

    public int p(int i) {
        int i2 = this.b;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.a.size() == 0) {
            return i;
        }
        d();
        return this.b;
    }

    public void q() {
        this.b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
    }

    public void r(int i) {
        int i2 = this.b;
        if (i2 != Integer.MIN_VALUE) {
            this.b = i2 + i;
        }
        int i3 = this.c;
        if (i3 != Integer.MIN_VALUE) {
            this.c = i3 + i;
        }
    }

    public void s() {
        int size = this.a.size();
        View view = (View) this.a.remove(size - 1);
        StaggeredGridLayoutManager$c staggeredGridLayoutManager$cN = n(view);
        staggeredGridLayoutManager$cN.e = null;
        if (staggeredGridLayoutManager$cN.c() || staggeredGridLayoutManager$cN.b()) {
            this.d -= this.f.u.e(view);
        }
        if (size == 1) {
            this.b = Integer.MIN_VALUE;
        }
        this.c = Integer.MIN_VALUE;
    }

    public void t() {
        View view = (View) this.a.remove(0);
        StaggeredGridLayoutManager$c staggeredGridLayoutManager$cN = n(view);
        staggeredGridLayoutManager$cN.e = null;
        if (this.a.size() == 0) {
            this.c = Integer.MIN_VALUE;
        }
        if (staggeredGridLayoutManager$cN.c() || staggeredGridLayoutManager$cN.b()) {
            this.d -= this.f.u.e(view);
        }
        this.b = Integer.MIN_VALUE;
    }

    public void u(View view) {
        StaggeredGridLayoutManager$c staggeredGridLayoutManager$cN = n(view);
        staggeredGridLayoutManager$cN.e = this;
        this.a.add(0, view);
        this.b = Integer.MIN_VALUE;
        if (this.a.size() == 1) {
            this.c = Integer.MIN_VALUE;
        }
        if (staggeredGridLayoutManager$cN.c() || staggeredGridLayoutManager$cN.b()) {
            this.d += this.f.u.e(view);
        }
    }

    public void v(int i) {
        this.b = i;
        this.c = i;
    }
}

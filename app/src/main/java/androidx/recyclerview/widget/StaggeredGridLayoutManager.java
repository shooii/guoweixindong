package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;
import android.view.accessibility.AccessibilityEvent;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView$p implements RecyclerView$a0$b {
    public BitSet B;
    public boolean G;
    public boolean H;
    public StaggeredGridLayoutManager$e I;
    public int J;
    public int[] O;
    public StaggeredGridLayoutManager$f[] t;
    public j u;
    public j v;
    public int w;
    public int x;
    public final g y;
    public int s = -1;
    public boolean z = false;
    public boolean A = false;
    public int C = -1;
    public int D = Integer.MIN_VALUE;
    public StaggeredGridLayoutManager$d E = new StaggeredGridLayoutManager$d();
    public int F = 2;
    public final Rect K = new Rect();
    public final StaggeredGridLayoutManager$b L = new StaggeredGridLayoutManager$b(this);
    public boolean M = false;
    public boolean N = true;
    public final Runnable P = new StaggeredGridLayoutManager$a(this);

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView$p$d recyclerView$p$dI0 = RecyclerView$p.i0(context, attributeSet, i, i2);
        H2(recyclerView$p$dI0.a);
        J2(recyclerView$p$dI0.b);
        I2(recyclerView$p$dI0.c);
        this.y = new g();
        a2();
    }

    private void E2() {
        if (this.w == 1 || !t2()) {
            this.A = this.z;
        } else {
            this.A = !this.z;
        }
    }

    private int U1(RecyclerView$b0 recyclerView$b0) {
        if (J() == 0) {
            return 0;
        }
        return m.a(recyclerView$b0, this.u, e2(!this.N), d2(!this.N), this, this.N);
    }

    private int V1(RecyclerView$b0 recyclerView$b0) {
        if (J() == 0) {
            return 0;
        }
        return m.b(recyclerView$b0, this.u, e2(!this.N), d2(!this.N), this, this.N, this.A);
    }

    private int W1(RecyclerView$b0 recyclerView$b0) {
        if (J() == 0) {
            return 0;
        }
        return m.c(recyclerView$b0, this.u, e2(!this.N), d2(!this.N), this, this.N);
    }

    private int X1(int i) {
        if (i == 1) {
            return (this.w != 1 && t2()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.w != 1 && t2()) ? -1 : 1;
        }
        if (i == 17) {
            return this.w == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.w == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.w == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.w == 0 ? 1 : Integer.MIN_VALUE;
    }

    private void u2(View view, int i, int i2, boolean z) {
        j(view, this.K);
        StaggeredGridLayoutManager$c staggeredGridLayoutManager$c = (StaggeredGridLayoutManager$c) view.getLayoutParams();
        int i3 = ((ViewGroup$MarginLayoutParams) staggeredGridLayoutManager$c).leftMargin;
        Rect rect = this.K;
        int iR2 = R2(i, i3 + rect.left, ((ViewGroup$MarginLayoutParams) staggeredGridLayoutManager$c).rightMargin + rect.right);
        int i4 = ((ViewGroup$MarginLayoutParams) staggeredGridLayoutManager$c).topMargin;
        Rect rect2 = this.K;
        int iR3 = R2(i2, i4 + rect2.top, ((ViewGroup$MarginLayoutParams) staggeredGridLayoutManager$c).bottomMargin + rect2.bottom);
        if (z ? H1(view, iR2, iR3, staggeredGridLayoutManager$c) : F1(view, iR2, iR3, staggeredGridLayoutManager$c)) {
            view.measure(iR2, iR3);
        }
    }

    public final void A2(RecyclerView$w recyclerView$w, g gVar) {
        if (!gVar.a || gVar.i) {
            return;
        }
        int i = gVar.b;
        int i2 = gVar.e;
        if (i == 0) {
            if (i2 == -1) {
                B2(recyclerView$w, gVar.g);
                return;
            } else {
                C2(recyclerView$w, gVar.f);
                return;
            }
        }
        if (i2 != -1) {
            int iN2 = n2(gVar.g) - gVar.g;
            int iMin = gVar.f;
            if (iN2 >= 0) {
                iMin += Math.min(iN2, gVar.b);
            }
            C2(recyclerView$w, iMin);
            return;
        }
        int i3 = gVar.f;
        int iM2 = i3 - m2(i3);
        int iMin2 = gVar.g;
        if (iM2 >= 0) {
            iMin2 -= Math.min(iM2, gVar.b);
        }
        B2(recyclerView$w, iMin2);
    }

    public final void B2(RecyclerView$w recyclerView$w, int i) {
        for (int iJ = J() - 1; iJ >= 0; iJ--) {
            View viewI = I(iJ);
            if (this.u.g(viewI) < i || this.u.q(viewI) < i) {
                return;
            }
            StaggeredGridLayoutManager$c staggeredGridLayoutManager$c = (StaggeredGridLayoutManager$c) viewI.getLayoutParams();
            if (staggeredGridLayoutManager$c.f) {
                for (int i2 = 0; i2 < this.s; i2++) {
                    if (this.t[i2].a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.s; i3++) {
                    this.t[i3].s();
                }
            } else if (staggeredGridLayoutManager$c.e.a.size() == 1) {
                return;
            } else {
                staggeredGridLayoutManager$c.e.s();
            }
            m1(viewI, recyclerView$w);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void C0(int i) {
        super.C0(i);
        for (int i2 = 0; i2 < this.s; i2++) {
            this.t[i2].r(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void C1(Rect rect, int i, int i2) {
        int iN;
        int iN2;
        int iE0 = e0() + f0();
        int iG0 = g0() + d0();
        if (this.w == 1) {
            iN2 = RecyclerView$p.n(i2, rect.height() + iG0, b0());
            iN = RecyclerView$p.n(i, (this.x * this.s) + iE0, c0());
        } else {
            iN = RecyclerView$p.n(i, rect.width() + iE0, c0());
            iN2 = RecyclerView$p.n(i2, (this.x * this.s) + iG0, b0());
        }
        B1(iN, iN2);
    }

    public final void C2(RecyclerView$w recyclerView$w, int i) {
        while (J() > 0) {
            View viewI = I(0);
            if (this.u.d(viewI) > i || this.u.p(viewI) > i) {
                return;
            }
            StaggeredGridLayoutManager$c staggeredGridLayoutManager$c = (StaggeredGridLayoutManager$c) viewI.getLayoutParams();
            if (staggeredGridLayoutManager$c.f) {
                for (int i2 = 0; i2 < this.s; i2++) {
                    if (this.t[i2].a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.s; i3++) {
                    this.t[i3].t();
                }
            } else if (staggeredGridLayoutManager$c.e.a.size() == 1) {
                return;
            } else {
                staggeredGridLayoutManager$c.e.t();
            }
            m1(viewI, recyclerView$w);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public RecyclerView$q D() {
        return this.w == 0 ? new StaggeredGridLayoutManager$c(-2, -1) : new StaggeredGridLayoutManager$c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void D0(int i) {
        super.D0(i);
        for (int i2 = 0; i2 < this.s; i2++) {
            this.t[i2].r(i);
        }
    }

    public final void D2() {
        if (this.v.k() == 1073741824) {
            return;
        }
        int iJ = J();
        float fMax = BitmapDescriptorFactory.HUE_RED;
        for (int i = 0; i < iJ; i++) {
            View viewI = I(i);
            float fE = this.v.e(viewI);
            if (fE >= fMax) {
                if (((StaggeredGridLayoutManager$c) viewI.getLayoutParams()).e()) {
                    fE = (fE * 1.0f) / this.s;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i2 = this.x;
        int iRound = Math.round(fMax * this.s);
        if (this.v.k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.v.n());
        }
        P2(iRound);
        if (this.x == i2) {
            return;
        }
        for (int i3 = 0; i3 < iJ; i3++) {
            View viewI2 = I(i3);
            StaggeredGridLayoutManager$c staggeredGridLayoutManager$c = (StaggeredGridLayoutManager$c) viewI2.getLayoutParams();
            if (!staggeredGridLayoutManager$c.f) {
                if (t2() && this.w == 1) {
                    int i4 = this.s;
                    int i5 = staggeredGridLayoutManager$c.e.e;
                    viewI2.offsetLeftAndRight(((-((i4 - 1) - i5)) * this.x) - ((-((i4 - 1) - i5)) * i2));
                } else {
                    int i6 = staggeredGridLayoutManager$c.e.e;
                    int i7 = this.x * i6;
                    int i8 = i6 * i2;
                    if (this.w == 1) {
                        viewI2.offsetLeftAndRight(i7 - i8);
                    } else {
                        viewI2.offsetTopAndBottom(i7 - i8);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public RecyclerView$q E(Context context, AttributeSet attributeSet) {
        return new StaggeredGridLayoutManager$c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void E0(RecyclerView$h recyclerView$h, RecyclerView$h recyclerView$h2) {
        this.E.b();
        for (int i = 0; i < this.s; i++) {
            this.t[i].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public RecyclerView$q F(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return viewGroup$LayoutParams instanceof ViewGroup$MarginLayoutParams ? new StaggeredGridLayoutManager$c((ViewGroup$MarginLayoutParams) viewGroup$LayoutParams) : new StaggeredGridLayoutManager$c(viewGroup$LayoutParams);
    }

    public int F2(int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        if (J() == 0 || i == 0) {
            return 0;
        }
        y2(i, recyclerView$b0);
        int iB2 = b2(recyclerView$w, this.y, recyclerView$b0);
        if (this.y.b >= iB2) {
            i = i < 0 ? -iB2 : iB2;
        }
        this.u.r(-i);
        this.G = this.A;
        g gVar = this.y;
        gVar.b = 0;
        A2(recyclerView$w, gVar);
        return i;
    }

    public final void G2(int i) {
        g gVar = this.y;
        gVar.e = i;
        gVar.d = this.A != (i == -1) ? -1 : 1;
    }

    public void H2(int i) {
        if (i != 0 && i != 1) {
            xm5.a("invalid orientation.");
            return;
        }
        g(null);
        if (i == this.w) {
            return;
        }
        this.w = i;
        j jVar = this.u;
        this.u = this.v;
        this.v = jVar;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void I0(RecyclerView recyclerView, RecyclerView$w recyclerView$w) {
        super.I0(recyclerView, recyclerView$w);
        o1(this.P);
        for (int i = 0; i < this.s; i++) {
            this.t[i].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void I1(RecyclerView recyclerView, RecyclerView$b0 recyclerView$b0, int i) {
        h hVar = new h(recyclerView.getContext());
        hVar.p(i);
        J1(hVar);
    }

    public void I2(boolean z) {
        g(null);
        StaggeredGridLayoutManager$e staggeredGridLayoutManager$e = this.I;
        if (staggeredGridLayoutManager$e != null && staggeredGridLayoutManager$e.h != z) {
            staggeredGridLayoutManager$e.h = z;
        }
        this.z = z;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public View J0(View view, int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        View viewB;
        View viewM;
        if (J() == 0 || (viewB = B(view)) == null) {
            return null;
        }
        E2();
        int iX1 = X1(i);
        if (iX1 == Integer.MIN_VALUE) {
            return null;
        }
        StaggeredGridLayoutManager$c staggeredGridLayoutManager$c = (StaggeredGridLayoutManager$c) viewB.getLayoutParams();
        boolean z = staggeredGridLayoutManager$c.f;
        StaggeredGridLayoutManager$f staggeredGridLayoutManager$f = staggeredGridLayoutManager$c.e;
        int iK2 = iX1 == 1 ? k2() : j2();
        O2(iK2, recyclerView$b0);
        G2(iX1);
        g gVar = this.y;
        gVar.c = gVar.d + iK2;
        gVar.b = (int) (this.u.n() * 0.33333334f);
        g gVar2 = this.y;
        gVar2.h = true;
        gVar2.a = false;
        b2(recyclerView$w, gVar2, recyclerView$b0);
        this.G = this.A;
        if (!z && (viewM = staggeredGridLayoutManager$f.m(iK2, iX1)) != null && viewM != viewB) {
            return viewM;
        }
        if (x2(iX1)) {
            for (int i2 = this.s - 1; i2 >= 0; i2--) {
                View viewM2 = this.t[i2].m(iK2, iX1);
                if (viewM2 != null && viewM2 != viewB) {
                    return viewM2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.s; i3++) {
                View viewM3 = this.t[i3].m(iK2, iX1);
                if (viewM3 != null && viewM3 != viewB) {
                    return viewM3;
                }
            }
        }
        boolean z2 = (this.z ^ true) == (iX1 == -1);
        if (!z) {
            View viewC = C(z2 ? staggeredGridLayoutManager$f.f() : staggeredGridLayoutManager$f.g());
            if (viewC != null && viewC != viewB) {
                return viewC;
            }
        }
        if (x2(iX1)) {
            for (int i4 = this.s - 1; i4 >= 0; i4--) {
                if (i4 != staggeredGridLayoutManager$f.e) {
                    StaggeredGridLayoutManager$f[] staggeredGridLayoutManager$fArr = this.t;
                    View viewC2 = C(z2 ? staggeredGridLayoutManager$fArr[i4].f() : staggeredGridLayoutManager$fArr[i4].g());
                    if (viewC2 != null && viewC2 != viewB) {
                        return viewC2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.s; i5++) {
                StaggeredGridLayoutManager$f[] staggeredGridLayoutManager$fArr2 = this.t;
                View viewC3 = C(z2 ? staggeredGridLayoutManager$fArr2[i5].f() : staggeredGridLayoutManager$fArr2[i5].g());
                if (viewC3 != null && viewC3 != viewB) {
                    return viewC3;
                }
            }
        }
        return null;
    }

    public void J2(int i) {
        g(null);
        if (i != this.s) {
            s2();
            this.s = i;
            this.B = new BitSet(this.s);
            this.t = new StaggeredGridLayoutManager$f[this.s];
            for (int i2 = 0; i2 < this.s; i2++) {
                this.t[i2] = new StaggeredGridLayoutManager$f(this, i2);
            }
            t1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void K0(AccessibilityEvent accessibilityEvent) {
        super.K0(accessibilityEvent);
        if (J() > 0) {
            View viewE2 = e2(false);
            View viewD2 = d2(false);
            if (viewE2 == null || viewD2 == null) {
                return;
            }
            int iH0 = h0(viewE2);
            int iH1 = h0(viewD2);
            if (iH0 < iH1) {
                accessibilityEvent.setFromIndex(iH0);
                accessibilityEvent.setToIndex(iH1);
            } else {
                accessibilityEvent.setFromIndex(iH1);
                accessibilityEvent.setToIndex(iH0);
            }
        }
    }

    public final void K2(int i, int i2) {
        for (int i3 = 0; i3 < this.s; i3++) {
            if (!this.t[i3].a.isEmpty()) {
                Q2(this.t[i3], i, i2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public boolean L1() {
        return this.I == null;
    }

    public final boolean L2(RecyclerView$b0 recyclerView$b0, StaggeredGridLayoutManager$b staggeredGridLayoutManager$b) {
        staggeredGridLayoutManager$b.a = this.G ? g2(recyclerView$b0.b()) : c2(recyclerView$b0.b());
        staggeredGridLayoutManager$b.b = Integer.MIN_VALUE;
        return true;
    }

    public final void M1(View view) {
        for (int i = this.s - 1; i >= 0; i--) {
            this.t[i].a(view);
        }
    }

    public boolean M2(RecyclerView$b0 recyclerView$b0, StaggeredGridLayoutManager$b staggeredGridLayoutManager$b) {
        int i;
        if (!recyclerView$b0.e() && (i = this.C) != -1) {
            if (i >= 0 && i < recyclerView$b0.b()) {
                StaggeredGridLayoutManager$e staggeredGridLayoutManager$e = this.I;
                if (staggeredGridLayoutManager$e == null || staggeredGridLayoutManager$e.a == -1 || staggeredGridLayoutManager$e.c < 1) {
                    View viewC = C(this.C);
                    if (viewC != null) {
                        staggeredGridLayoutManager$b.a = this.A ? k2() : j2();
                        if (this.D != Integer.MIN_VALUE) {
                            boolean z = staggeredGridLayoutManager$b.c;
                            j jVar = this.u;
                            if (z) {
                                staggeredGridLayoutManager$b.b = (jVar.i() - this.D) - this.u.d(viewC);
                            } else {
                                staggeredGridLayoutManager$b.b = (jVar.m() + this.D) - this.u.g(viewC);
                            }
                            return true;
                        }
                        if (this.u.e(viewC) > this.u.n()) {
                            boolean z2 = staggeredGridLayoutManager$b.c;
                            j jVar2 = this.u;
                            staggeredGridLayoutManager$b.b = z2 ? jVar2.i() : jVar2.m();
                            return true;
                        }
                        int iG = this.u.g(viewC) - this.u.m();
                        if (iG < 0) {
                            staggeredGridLayoutManager$b.b = -iG;
                            return true;
                        }
                        int i2 = this.u.i() - this.u.d(viewC);
                        if (i2 < 0) {
                            staggeredGridLayoutManager$b.b = i2;
                            return true;
                        }
                        staggeredGridLayoutManager$b.b = Integer.MIN_VALUE;
                    } else {
                        int i3 = this.C;
                        staggeredGridLayoutManager$b.a = i3;
                        int i4 = this.D;
                        if (i4 == Integer.MIN_VALUE) {
                            staggeredGridLayoutManager$b.c = R1(i3) == 1;
                            staggeredGridLayoutManager$b.a();
                        } else {
                            staggeredGridLayoutManager$b.b(i4);
                        }
                        staggeredGridLayoutManager$b.d = true;
                    }
                } else {
                    staggeredGridLayoutManager$b.b = Integer.MIN_VALUE;
                    staggeredGridLayoutManager$b.a = this.C;
                }
                return true;
            }
            this.C = -1;
            this.D = Integer.MIN_VALUE;
        }
        return false;
    }

    public final void N1(StaggeredGridLayoutManager$b staggeredGridLayoutManager$b) {
        StaggeredGridLayoutManager$e staggeredGridLayoutManager$e = this.I;
        int i = staggeredGridLayoutManager$e.c;
        if (i > 0) {
            if (i == this.s) {
                for (int i2 = 0; i2 < this.s; i2++) {
                    this.t[i2].e();
                    StaggeredGridLayoutManager$e staggeredGridLayoutManager$e2 = this.I;
                    int i3 = staggeredGridLayoutManager$e2.d[i2];
                    if (i3 != Integer.MIN_VALUE) {
                        boolean z = staggeredGridLayoutManager$e2.i;
                        j jVar = this.u;
                        i3 += z ? jVar.i() : jVar.m();
                    }
                    this.t[i2].v(i3);
                }
            } else {
                staggeredGridLayoutManager$e.b();
                StaggeredGridLayoutManager$e staggeredGridLayoutManager$e3 = this.I;
                staggeredGridLayoutManager$e3.a = staggeredGridLayoutManager$e3.b;
            }
        }
        StaggeredGridLayoutManager$e staggeredGridLayoutManager$e4 = this.I;
        this.H = staggeredGridLayoutManager$e4.j;
        I2(staggeredGridLayoutManager$e4.h);
        E2();
        StaggeredGridLayoutManager$e staggeredGridLayoutManager$e5 = this.I;
        int i4 = staggeredGridLayoutManager$e5.a;
        if (i4 != -1) {
            this.C = i4;
            staggeredGridLayoutManager$b.c = staggeredGridLayoutManager$e5.i;
        } else {
            staggeredGridLayoutManager$b.c = this.A;
        }
        if (staggeredGridLayoutManager$e5.e > 1) {
            StaggeredGridLayoutManager$d staggeredGridLayoutManager$d = this.E;
            staggeredGridLayoutManager$d.a = staggeredGridLayoutManager$e5.f;
            staggeredGridLayoutManager$d.b = staggeredGridLayoutManager$e5.g;
        }
    }

    public void N2(RecyclerView$b0 recyclerView$b0, StaggeredGridLayoutManager$b staggeredGridLayoutManager$b) {
        if (M2(recyclerView$b0, staggeredGridLayoutManager$b) || L2(recyclerView$b0, staggeredGridLayoutManager$b)) {
            return;
        }
        staggeredGridLayoutManager$b.a();
        staggeredGridLayoutManager$b.a = 0;
    }

    public boolean O1() {
        int iL = this.t[0].l(Integer.MIN_VALUE);
        for (int i = 1; i < this.s; i++) {
            if (this.t[i].l(Integer.MIN_VALUE) != iL) {
                return false;
            }
        }
        return true;
    }

    public final void O2(int i, RecyclerView$b0 recyclerView$b0) {
        int iN;
        int iN2;
        int iC;
        g gVar = this.y;
        boolean z = false;
        gVar.b = 0;
        gVar.c = i;
        if (!x0() || (iC = recyclerView$b0.c()) == -1) {
            iN = 0;
            iN2 = 0;
        } else {
            boolean z2 = this.A;
            boolean z3 = iC < i;
            j jVar = this.u;
            if (z2 == z3) {
                iN = jVar.n();
                iN2 = 0;
            } else {
                iN2 = jVar.n();
                iN = 0;
            }
        }
        boolean zM = M();
        g gVar2 = this.y;
        if (zM) {
            gVar2.f = this.u.m() - iN2;
            this.y.g = this.u.i() + iN;
        } else {
            gVar2.g = this.u.h() + iN;
            this.y.f = -iN2;
        }
        g gVar3 = this.y;
        gVar3.h = false;
        gVar3.a = true;
        if (this.u.k() == 0 && this.u.h() == 0) {
            z = true;
        }
        gVar3.i = z;
    }

    public boolean P1() {
        int iP = this.t[0].p(Integer.MIN_VALUE);
        for (int i = 1; i < this.s; i++) {
            if (this.t[i].p(Integer.MIN_VALUE) != iP) {
                return false;
            }
        }
        return true;
    }

    public void P2(int i) {
        this.x = i / this.s;
        this.J = View$MeasureSpec.makeMeasureSpec(i, this.v.k());
    }

    public final void Q1(View view, StaggeredGridLayoutManager$c staggeredGridLayoutManager$c, g gVar) {
        if (gVar.e == 1) {
            if (staggeredGridLayoutManager$c.f) {
                M1(view);
                return;
            } else {
                staggeredGridLayoutManager$c.e.a(view);
                return;
            }
        }
        if (staggeredGridLayoutManager$c.f) {
            z2(view);
        } else {
            staggeredGridLayoutManager$c.e.u(view);
        }
    }

    public final void Q2(StaggeredGridLayoutManager$f staggeredGridLayoutManager$f, int i, int i2) {
        int iJ = staggeredGridLayoutManager$f.j();
        if (i == -1) {
            if (staggeredGridLayoutManager$f.o() + iJ <= i2) {
                this.B.set(staggeredGridLayoutManager$f.e, false);
            }
        } else if (staggeredGridLayoutManager$f.k() - iJ >= i2) {
            this.B.set(staggeredGridLayoutManager$f.e, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void R0(RecyclerView recyclerView, int i, int i2) {
        q2(i, i2, 1);
    }

    public final int R1(int i) {
        if (J() == 0) {
            return this.A ? 1 : -1;
        }
        return (i < j2()) != this.A ? -1 : 1;
    }

    public final int R2(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View$MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View$MeasureSpec.makeMeasureSpec(Math.max(0, (View$MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void S0(RecyclerView recyclerView) {
        this.E.b();
        t1();
    }

    public boolean S1() {
        int iJ2;
        int iK2;
        if (J() == 0 || this.F == 0 || !r0()) {
            return false;
        }
        if (this.A) {
            iJ2 = k2();
            iK2 = j2();
        } else {
            iJ2 = j2();
            iK2 = k2();
        }
        if (iJ2 == 0 && r2() != null) {
            this.E.b();
            u1();
            t1();
            return true;
        }
        if (!this.M) {
            return false;
        }
        int i = this.A ? -1 : 1;
        int i2 = iK2 + 1;
        StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$aE = this.E.e(iJ2, i2, i, true);
        if (staggeredGridLayoutManager$d$aE == null) {
            this.M = false;
            this.E.d(i2);
            return false;
        }
        StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$aE2 = this.E.e(iJ2, staggeredGridLayoutManager$d$aE.a, i * (-1), true);
        StaggeredGridLayoutManager$d staggeredGridLayoutManager$d = this.E;
        if (staggeredGridLayoutManager$d$aE2 == null) {
            staggeredGridLayoutManager$d.d(staggeredGridLayoutManager$d$aE.a);
        } else {
            staggeredGridLayoutManager$d.d(staggeredGridLayoutManager$d$aE2.a + 1);
        }
        u1();
        t1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void T0(RecyclerView recyclerView, int i, int i2, int i3) {
        q2(i, i2, 8);
    }

    public final boolean T1(StaggeredGridLayoutManager$f staggeredGridLayoutManager$f) {
        boolean z;
        if (!this.A) {
            if (staggeredGridLayoutManager$f.o() > this.u.m()) {
                z = staggeredGridLayoutManager$f.n((View) staggeredGridLayoutManager$f.a.get(0)).f;
                return !z;
            }
            return false;
        }
        if (staggeredGridLayoutManager$f.k() < this.u.i()) {
            ArrayList arrayList = staggeredGridLayoutManager$f.a;
            z = staggeredGridLayoutManager$f.n((View) arrayList.get(arrayList.size() - 1)).f;
            return !z;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void U0(RecyclerView recyclerView, int i, int i2) {
        q2(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void W0(RecyclerView recyclerView, int i, int i2, Object obj) {
        q2(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void X0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        w2(recyclerView$w, recyclerView$b0, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void Y0(RecyclerView$b0 recyclerView$b0) {
        super.Y0(recyclerView$b0);
        this.C = -1;
        this.D = Integer.MIN_VALUE;
        this.I = null;
        this.L.c();
    }

    public final StaggeredGridLayoutManager$d$a Y1(int i) {
        StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$a = new StaggeredGridLayoutManager$d$a();
        staggeredGridLayoutManager$d$a.c = new int[this.s];
        for (int i2 = 0; i2 < this.s; i2++) {
            staggeredGridLayoutManager$d$a.c[i2] = i - this.t[i2].l(i);
        }
        return staggeredGridLayoutManager$d$a;
    }

    public final StaggeredGridLayoutManager$d$a Z1(int i) {
        StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$a = new StaggeredGridLayoutManager$d$a();
        staggeredGridLayoutManager$d$a.c = new int[this.s];
        for (int i2 = 0; i2 < this.s; i2++) {
            staggeredGridLayoutManager$d$a.c[i2] = this.t[i2].p(i) - i;
        }
        return staggeredGridLayoutManager$d$a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$a0$b
    public PointF a(int i) {
        int iR1 = R1(i);
        PointF pointF = new PointF();
        if (iR1 == 0) {
            return null;
        }
        if (this.w == 0) {
            pointF.x = iR1;
            pointF.y = BitmapDescriptorFactory.HUE_RED;
            return pointF;
        }
        pointF.x = BitmapDescriptorFactory.HUE_RED;
        pointF.y = iR1;
        return pointF;
    }

    public final void a2() {
        this.u = j.b(this, this.w);
        this.v = j.b(this, 1 - this.w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$p, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    public final int b2(RecyclerView$w recyclerView$w, g gVar, RecyclerView$b0 recyclerView$b0) {
        int i;
        int i2;
        int iL2;
        StaggeredGridLayoutManager$f staggeredGridLayoutManager$fP2;
        int iO2;
        int iE;
        int iM;
        int iE2;
        ?? r0;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r8 = 0;
        staggeredGridLayoutManager.B.set(0, staggeredGridLayoutManager.s, true);
        if (staggeredGridLayoutManager.y.i) {
            i = gVar.e;
            i2 = i == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i = gVar.e;
            i2 = i == 1 ? gVar.g + gVar.b : gVar.f - gVar.b;
        }
        int i3 = i2;
        staggeredGridLayoutManager.K2(i, i3);
        boolean z = staggeredGridLayoutManager.A;
        j jVar = staggeredGridLayoutManager.u;
        int i4 = z ? jVar.i() : jVar.m();
        boolean z2 = false;
        ?? r1 = staggeredGridLayoutManager;
        while (gVar.a(recyclerView$b0) && (r1.y.i || !r1.B.isEmpty())) {
            View viewB = gVar.b(recyclerView$w);
            StaggeredGridLayoutManager$c staggeredGridLayoutManager$c = (StaggeredGridLayoutManager$c) viewB.getLayoutParams();
            int iA = staggeredGridLayoutManager$c.a();
            int iG = r1.E.g(iA);
            ?? r5 = iG == -1 ? 1 : r8;
            if (r5 != 0) {
                staggeredGridLayoutManager$fP2 = staggeredGridLayoutManager$c.f ? r1.t[r8] : r1.p2(gVar);
                r1.E.n(iA, staggeredGridLayoutManager$fP2);
            } else {
                staggeredGridLayoutManager$fP2 = r1.t[iG];
            }
            StaggeredGridLayoutManager$f staggeredGridLayoutManager$f = staggeredGridLayoutManager$fP2;
            staggeredGridLayoutManager$c.e = staggeredGridLayoutManager$f;
            if (gVar.e == 1) {
                r1.d(viewB);
            } else {
                r1.e(viewB, r8);
            }
            r1.v2(viewB, staggeredGridLayoutManager$c, r8);
            int i5 = gVar.e;
            boolean z3 = staggeredGridLayoutManager$c.f;
            if (i5 == 1) {
                iE = z3 ? r1.l2(i4) : staggeredGridLayoutManager$f.l(i4);
                iO2 = r1.u.e(viewB) + iE;
                if (r5 != 0 && staggeredGridLayoutManager$c.f) {
                    StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$aY1 = r1.Y1(iE);
                    staggeredGridLayoutManager$d$aY1.b = -1;
                    staggeredGridLayoutManager$d$aY1.a = iA;
                    r1.E.a(staggeredGridLayoutManager$d$aY1);
                }
            } else {
                iO2 = z3 ? r1.o2(i4) : staggeredGridLayoutManager$f.p(i4);
                iE = iO2 - r1.u.e(viewB);
                if (r5 != 0 && staggeredGridLayoutManager$c.f) {
                    StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$aZ1 = r1.Z1(iO2);
                    staggeredGridLayoutManager$d$aZ1.b = 1;
                    staggeredGridLayoutManager$d$aZ1.a = iA;
                    r1.E.a(staggeredGridLayoutManager$d$aZ1);
                }
            }
            if (staggeredGridLayoutManager$c.f && gVar.d == -1) {
                if (r5 != 0) {
                    r1.M = true;
                } else {
                    if (!(gVar.e == 1 ? r1.O1() : r1.P1())) {
                        StaggeredGridLayoutManager$d$a staggeredGridLayoutManager$d$aF = r1.E.f(iA);
                        if (staggeredGridLayoutManager$d$aF != null) {
                            staggeredGridLayoutManager$d$aF.d = true;
                        }
                        r1.M = true;
                    }
                }
            }
            r1.Q1(viewB, staggeredGridLayoutManager$c, gVar);
            if (r1.t2() && r1.w == 1) {
                boolean z4 = staggeredGridLayoutManager$c.f;
                j jVar2 = r1.v;
                iE2 = z4 ? jVar2.i() : jVar2.i() - (((r1.s - 1) - staggeredGridLayoutManager$f.e) * r1.x);
                iM = iE2 - r1.v.e(viewB);
            } else {
                iM = staggeredGridLayoutManager$c.f ? r1.v.m() : (staggeredGridLayoutManager$f.e * r1.x) + r1.v.m();
                iE2 = r1.v.e(viewB) + iM;
            }
            int i6 = iE2;
            int i7 = iM;
            if (r1.w == 1) {
                r1.z0(viewB, i7, iE, i6, iO2);
                r0 = this;
            } else {
                r1.z0(viewB, iE, i7, iO2, i6);
                r0 = r1;
            }
            boolean z5 = staggeredGridLayoutManager$c.f;
            g gVar2 = r0.y;
            if (z5) {
                r0.K2(gVar2.e, i3);
            } else {
                r0.Q2(staggeredGridLayoutManager$f, gVar2.e, i3);
            }
            r0.A2(recyclerView$w, r0.y);
            if (r0.y.h && viewB.hasFocusable()) {
                boolean z6 = staggeredGridLayoutManager$c.f;
                BitSet bitSet = r0.B;
                if (z6) {
                    bitSet.clear();
                } else {
                    bitSet.set(staggeredGridLayoutManager$f.e, false);
                }
            }
            z2 = true;
            r8 = 0;
            r1 = r0;
        }
        if (!z2) {
            r1.A2(recyclerView$w, r1.y);
        }
        int i8 = r1.y.e;
        j jVar3 = r1.u;
        if (i8 == -1) {
            iL2 = r1.u.m() - r1.o2(jVar3.m());
        } else {
            iL2 = r1.l2(jVar3.i()) - r1.u.i();
        }
        if (iL2 > 0) {
            return Math.min(gVar.b, iL2);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void c1(Parcelable parcelable) {
        if (parcelable instanceof StaggeredGridLayoutManager$e) {
            StaggeredGridLayoutManager$e staggeredGridLayoutManager$e = (StaggeredGridLayoutManager$e) parcelable;
            this.I = staggeredGridLayoutManager$e;
            if (this.C != -1) {
                staggeredGridLayoutManager$e.a();
                this.I.b();
            }
            t1();
        }
    }

    public final int c2(int i) {
        int iJ = J();
        for (int i2 = 0; i2 < iJ; i2++) {
            int iH0 = h0(I(i2));
            if (iH0 >= 0 && iH0 < i) {
                return iH0;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public Parcelable d1() {
        int iP;
        int iM;
        int[] iArr;
        if (this.I != null) {
            return new StaggeredGridLayoutManager$e(this.I);
        }
        StaggeredGridLayoutManager$e staggeredGridLayoutManager$e = new StaggeredGridLayoutManager$e();
        staggeredGridLayoutManager$e.h = this.z;
        staggeredGridLayoutManager$e.i = this.G;
        staggeredGridLayoutManager$e.j = this.H;
        StaggeredGridLayoutManager$d staggeredGridLayoutManager$d = this.E;
        if (staggeredGridLayoutManager$d == null || (iArr = staggeredGridLayoutManager$d.a) == null) {
            staggeredGridLayoutManager$e.e = 0;
        } else {
            staggeredGridLayoutManager$e.f = iArr;
            staggeredGridLayoutManager$e.e = iArr.length;
            staggeredGridLayoutManager$e.g = staggeredGridLayoutManager$d.b;
        }
        if (J() <= 0) {
            staggeredGridLayoutManager$e.a = -1;
            staggeredGridLayoutManager$e.b = -1;
            staggeredGridLayoutManager$e.c = 0;
            return staggeredGridLayoutManager$e;
        }
        staggeredGridLayoutManager$e.a = this.G ? k2() : j2();
        staggeredGridLayoutManager$e.b = f2();
        int i = this.s;
        staggeredGridLayoutManager$e.c = i;
        staggeredGridLayoutManager$e.d = new int[i];
        for (int i2 = 0; i2 < this.s; i2++) {
            boolean z = this.G;
            StaggeredGridLayoutManager$f[] staggeredGridLayoutManager$fArr = this.t;
            if (z) {
                iP = staggeredGridLayoutManager$fArr[i2].l(Integer.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.u.i();
                    iP -= iM;
                }
            } else {
                iP = staggeredGridLayoutManager$fArr[i2].p(Integer.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.u.m();
                    iP -= iM;
                }
            }
            staggeredGridLayoutManager$e.d[i2] = iP;
        }
        return staggeredGridLayoutManager$e;
    }

    public View d2(boolean z) {
        int iM = this.u.m();
        int i = this.u.i();
        View view = null;
        for (int iJ = J() - 1; iJ >= 0; iJ--) {
            View viewI = I(iJ);
            int iG = this.u.g(viewI);
            int iD = this.u.d(viewI);
            if (iD > iM && iG < i) {
                if (iD <= i || !z) {
                    return viewI;
                }
                if (view == null) {
                    view = viewI;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void e1(int i) {
        if (i == 0) {
            S1();
        }
    }

    public View e2(boolean z) {
        int iM = this.u.m();
        int i = this.u.i();
        int iJ = J();
        View view = null;
        for (int i2 = 0; i2 < iJ; i2++) {
            View viewI = I(i2);
            int iG = this.u.g(viewI);
            if (this.u.d(viewI) > iM && iG < i) {
                if (iG >= iM || !z) {
                    return viewI;
                }
                if (view == null) {
                    view = viewI;
                }
            }
        }
        return view;
    }

    public int f2() {
        View viewD2 = this.A ? d2(true) : e2(true);
        if (viewD2 == null) {
            return -1;
        }
        return h0(viewD2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void g(String str) {
        if (this.I == null) {
            super.g(str);
        }
    }

    public final int g2(int i) {
        for (int iJ = J() - 1; iJ >= 0; iJ--) {
            int iH0 = h0(I(iJ));
            if (iH0 >= 0 && iH0 < i) {
                return iH0;
            }
        }
        return 0;
    }

    public final void h2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, boolean z) {
        int i;
        int iL2 = l2(Integer.MIN_VALUE);
        if (iL2 != Integer.MIN_VALUE && (i = this.u.i() - iL2) > 0) {
            int i2 = i - (-F2(-i, recyclerView$w, recyclerView$b0));
            if (!z || i2 <= 0) {
                return;
            }
            this.u.r(i2);
        }
    }

    public final void i2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, boolean z) {
        int iM;
        int iO2 = o2(Integer.MAX_VALUE);
        if (iO2 != Integer.MAX_VALUE && (iM = iO2 - this.u.m()) > 0) {
            int iF2 = iM - F2(iM, recyclerView$w, recyclerView$b0);
            if (!z || iF2 <= 0) {
                return;
            }
            this.u.r(-iF2);
        }
    }

    public int j2() {
        if (J() == 0) {
            return 0;
        }
        return h0(I(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public boolean k() {
        return this.w == 0;
    }

    public int k2() {
        int iJ = J();
        if (iJ == 0) {
            return 0;
        }
        return h0(I(iJ - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public boolean l() {
        return this.w == 1;
    }

    public final int l2(int i) {
        int iL = this.t[0].l(i);
        for (int i2 = 1; i2 < this.s; i2++) {
            int iL2 = this.t[i2].l(i);
            if (iL2 > iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public boolean m(RecyclerView$q recyclerView$q) {
        return recyclerView$q instanceof StaggeredGridLayoutManager$c;
    }

    public final int m2(int i) {
        int iP = this.t[0].p(i);
        for (int i2 = 1; i2 < this.s; i2++) {
            int iP2 = this.t[i2].p(i);
            if (iP2 > iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    public final int n2(int i) {
        int iL = this.t[0].l(i);
        for (int i2 = 1; i2 < this.s; i2++) {
            int iL2 = this.t[i2].l(i);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void o(int i, int i2, RecyclerView$b0 recyclerView$b0, RecyclerView$p$c recyclerView$p$c) {
        int iL;
        int iP;
        if (this.w != 0) {
            i = i2;
        }
        if (J() == 0 || i == 0) {
            return;
        }
        y2(i, recyclerView$b0);
        int[] iArr = this.O;
        if (iArr == null || iArr.length < this.s) {
            this.O = new int[this.s];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.s; i4++) {
            g gVar = this.y;
            if (gVar.d == -1) {
                iL = gVar.f;
                iP = this.t[i4].p(iL);
            } else {
                iL = this.t[i4].l(gVar.g);
                iP = this.y.g;
            }
            int i5 = iL - iP;
            if (i5 >= 0) {
                this.O[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.O, 0, i3);
        for (int i6 = 0; i6 < i3 && this.y.a(recyclerView$b0); i6++) {
            recyclerView$p$c.a(this.y.c, this.O[i6]);
            g gVar2 = this.y;
            gVar2.c += gVar2.d;
        }
    }

    public final int o2(int i) {
        int iP = this.t[0].p(i);
        for (int i2 = 1; i2 < this.s; i2++) {
            int iP2 = this.t[i2].p(i);
            if (iP2 < iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    public final StaggeredGridLayoutManager$f p2(g gVar) {
        int i;
        int i2;
        int i3;
        boolean zX2 = x2(gVar.e);
        int i4 = this.s;
        if (zX2) {
            i2 = i4 - 1;
            i3 = -1;
            i = -1;
        } else {
            i = i4;
            i2 = 0;
            i3 = 1;
        }
        int i5 = gVar.e;
        j jVar = this.u;
        StaggeredGridLayoutManager$f staggeredGridLayoutManager$f = null;
        if (i5 == 1) {
            int iM = jVar.m();
            int i6 = Integer.MAX_VALUE;
            while (i2 != i) {
                StaggeredGridLayoutManager$f staggeredGridLayoutManager$f2 = this.t[i2];
                int iL = staggeredGridLayoutManager$f2.l(iM);
                if (iL < i6) {
                    staggeredGridLayoutManager$f = staggeredGridLayoutManager$f2;
                    i6 = iL;
                }
                i2 += i3;
            }
            return staggeredGridLayoutManager$f;
        }
        int i7 = jVar.i();
        int i8 = Integer.MIN_VALUE;
        while (i2 != i) {
            StaggeredGridLayoutManager$f staggeredGridLayoutManager$f3 = this.t[i2];
            int iP = staggeredGridLayoutManager$f3.p(i7);
            if (iP > i8) {
                staggeredGridLayoutManager$f = staggeredGridLayoutManager$f3;
                i8 = iP;
            }
            i2 += i3;
        }
        return staggeredGridLayoutManager$f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int q(RecyclerView$b0 recyclerView$b0) {
        return U1(recyclerView$b0);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    public final void q2(int i, int i2, int i3) {
        int i4;
        int i5;
        int iK2;
        int iK3 = this.A ? k2() : j2();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            this.E.h(i5);
            if (i3 != 1) {
                this.E.j(i, i2);
            } else if (i3 != 2) {
                this.E.k(i, i2);
            } else if (i3 == 8) {
                this.E.k(i, 1);
                this.E.j(i2, 1);
            }
            if (i4 <= iK3) {
                return;
            }
            if (this.A) {
                iK2 = j2();
            } else {
                iK2 = k2();
            }
            if (i5 <= iK2) {
                t1();
            }
        }
        i4 = i + i2;
        i5 = i;
        this.E.h(i5);
        if (i3 != 1) {
            this.E.j(i, i2);
        } else if (i3 != 2) {
            this.E.k(i, i2);
        } else if (i3 == 8) {
            this.E.k(i, 1);
            this.E.j(i2, 1);
        }
        if (i4 <= iK3) {
            return;
        }
        if (this.A) {
            iK2 = j2();
        } else {
            iK2 = k2();
        }
        if (i5 <= iK2) {
            t1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int r(RecyclerView$b0 recyclerView$b0) {
        return V1(recyclerView$b0);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0084  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    /* JADX WARN: Code duplicated, block: B:42:0x009a  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0 A[SYNTHETIC] */
    public View r2() {
        int i;
        View viewI;
        boolean z;
        j jVar;
        int iG;
        int iG2;
        boolean z2;
        boolean z3;
        int iD;
        int iD2;
        int iJ = J();
        int i2 = iJ - 1;
        BitSet bitSet = new BitSet(this.s);
        bitSet.set(0, this.s, true);
        byte b = (this.w == 1 && t2()) ? (byte) 1 : (byte) -1;
        if (this.A) {
            iJ = -1;
        } else {
            i2 = 0;
        }
        int i3 = i2 < iJ ? 1 : -1;
        while (i2 != iJ) {
            View viewI2 = I(i2);
            StaggeredGridLayoutManager$c staggeredGridLayoutManager$c = (StaggeredGridLayoutManager$c) viewI2.getLayoutParams();
            if (!bitSet.get(staggeredGridLayoutManager$c.e.e)) {
                if (!staggeredGridLayoutManager$c.f && (i = i2 + i3) != iJ) {
                    viewI = I(i);
                    z = this.A;
                    jVar = this.u;
                    if (z) {
                        iD = jVar.d(viewI2);
                        iD2 = this.u.d(viewI);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (staggeredGridLayoutManager$c.e.e - ((StaggeredGridLayoutManager$c) viewI.getLayoutParams()).e.e < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (b < 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 != z3) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = jVar.g(viewI2);
                        iG2 = this.u.g(viewI);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (staggeredGridLayoutManager$c.e.e - ((StaggeredGridLayoutManager$c) viewI.getLayoutParams()).e.e < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (b < 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 != z3) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i2 += i3;
            } else if (!T1(staggeredGridLayoutManager$c.e)) {
                bitSet.clear(staggeredGridLayoutManager$c.e.e);
                if (!staggeredGridLayoutManager$c.f) {
                    viewI = I(i);
                    z = this.A;
                    jVar = this.u;
                    if (z) {
                        iD = jVar.d(viewI2);
                        iD2 = this.u.d(viewI);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (staggeredGridLayoutManager$c.e.e - ((StaggeredGridLayoutManager$c) viewI.getLayoutParams()).e.e < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (b < 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 != z3) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = jVar.g(viewI2);
                        iG2 = this.u.g(viewI);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (staggeredGridLayoutManager$c.e.e - ((StaggeredGridLayoutManager$c) viewI.getLayoutParams()).e.e < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (b < 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 != z3) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i2 += i3;
            }
            return viewI2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int s(RecyclerView$b0 recyclerView$b0) {
        return W1(recyclerView$b0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public boolean s0() {
        return this.F != 0;
    }

    public void s2() {
        this.E.b();
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int t(RecyclerView$b0 recyclerView$b0) {
        return U1(recyclerView$b0);
    }

    public boolean t2() {
        return Z() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int u(RecyclerView$b0 recyclerView$b0) {
        return V1(recyclerView$b0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int v(RecyclerView$b0 recyclerView$b0) {
        return W1(recyclerView$b0);
    }

    public final void v2(View view, StaggeredGridLayoutManager$c staggeredGridLayoutManager$c, boolean z) {
        boolean z2 = staggeredGridLayoutManager$c.f;
        int i = this.w;
        if (z2) {
            if (i == 1) {
                u2(view, this.J, RecyclerView$p.K(W(), X(), g0() + d0(), ((ViewGroup$MarginLayoutParams) staggeredGridLayoutManager$c).height, true), z);
                return;
            } else {
                u2(view, RecyclerView$p.K(o0(), p0(), e0() + f0(), ((ViewGroup$MarginLayoutParams) staggeredGridLayoutManager$c).width, true), this.J, z);
                return;
            }
        }
        if (i == 1) {
            u2(view, RecyclerView$p.K(this.x, p0(), 0, ((ViewGroup$MarginLayoutParams) staggeredGridLayoutManager$c).width, false), RecyclerView$p.K(W(), X(), g0() + d0(), ((ViewGroup$MarginLayoutParams) staggeredGridLayoutManager$c).height, true), z);
        } else {
            u2(view, RecyclerView$p.K(o0(), p0(), e0() + f0(), ((ViewGroup$MarginLayoutParams) staggeredGridLayoutManager$c).width, true), RecyclerView$p.K(this.x, X(), 0, ((ViewGroup$MarginLayoutParams) staggeredGridLayoutManager$c).height, false), z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int w1(int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        return F2(i, recyclerView$w, recyclerView$b0);
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    public final void w2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, boolean z) {
        boolean z2;
        StaggeredGridLayoutManager$e staggeredGridLayoutManager$e;
        StaggeredGridLayoutManager$b staggeredGridLayoutManager$b = this.L;
        if (!(this.I == null && this.C == -1) && recyclerView$b0.b() == 0) {
            k1(recyclerView$w);
            staggeredGridLayoutManager$b.c();
            return;
        }
        boolean z3 = (staggeredGridLayoutManager$b.e && this.C == -1 && this.I == null) ? false : true;
        if (z3) {
            staggeredGridLayoutManager$b.c();
            if (this.I != null) {
                N1(staggeredGridLayoutManager$b);
            } else {
                E2();
                staggeredGridLayoutManager$b.c = this.A;
            }
            N2(recyclerView$b0, staggeredGridLayoutManager$b);
            staggeredGridLayoutManager$b.e = true;
        }
        if (this.I == null && this.C == -1 && (staggeredGridLayoutManager$b.c != this.G || t2() != this.H)) {
            this.E.b();
            staggeredGridLayoutManager$b.d = true;
        }
        if (J() > 0 && ((staggeredGridLayoutManager$e = this.I) == null || staggeredGridLayoutManager$e.c < 1)) {
            if (staggeredGridLayoutManager$b.d) {
                for (int i = 0; i < this.s; i++) {
                    this.t[i].e();
                    int i2 = staggeredGridLayoutManager$b.b;
                    if (i2 != Integer.MIN_VALUE) {
                        this.t[i].v(i2);
                    }
                }
            } else if (z3 || this.L.f == null) {
                for (int i3 = 0; i3 < this.s; i3++) {
                    this.t[i3].b(this.A, staggeredGridLayoutManager$b.b);
                }
                this.L.d(this.t);
            } else {
                for (int i4 = 0; i4 < this.s; i4++) {
                    StaggeredGridLayoutManager$f staggeredGridLayoutManager$f = this.t[i4];
                    staggeredGridLayoutManager$f.e();
                    staggeredGridLayoutManager$f.v(this.L.f[i4]);
                }
            }
        }
        w(recyclerView$w);
        this.y.a = false;
        this.M = false;
        P2(this.v.n());
        O2(staggeredGridLayoutManager$b.a, recyclerView$b0);
        if (staggeredGridLayoutManager$b.c) {
            G2(-1);
            b2(recyclerView$w, this.y, recyclerView$b0);
            G2(1);
            g gVar = this.y;
            gVar.c = staggeredGridLayoutManager$b.a + gVar.d;
            b2(recyclerView$w, gVar, recyclerView$b0);
        } else {
            G2(1);
            b2(recyclerView$w, this.y, recyclerView$b0);
            G2(-1);
            g gVar2 = this.y;
            gVar2.c = staggeredGridLayoutManager$b.a + gVar2.d;
            b2(recyclerView$w, gVar2, recyclerView$b0);
        }
        D2();
        if (J() > 0) {
            if (this.A) {
                h2(recyclerView$w, recyclerView$b0, true);
                i2(recyclerView$w, recyclerView$b0, false);
            } else {
                i2(recyclerView$w, recyclerView$b0, true);
                h2(recyclerView$w, recyclerView$b0, false);
            }
        }
        if (z && !recyclerView$b0.e() && this.F != 0 && J() > 0 && (this.M || r2() != null)) {
            o1(this.P);
            z2 = S1();
        }
        if (recyclerView$b0.e()) {
            this.L.c();
        }
        this.G = staggeredGridLayoutManager$b.c;
        this.H = t2();
        if (z2) {
            this.L.c();
            w2(recyclerView$w, recyclerView$b0, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void x1(int i) {
        StaggeredGridLayoutManager$e staggeredGridLayoutManager$e = this.I;
        if (staggeredGridLayoutManager$e != null && staggeredGridLayoutManager$e.a != i) {
            staggeredGridLayoutManager$e.a();
        }
        this.C = i;
        this.D = Integer.MIN_VALUE;
        t1();
    }

    public final boolean x2(int i) {
        if (this.w == 0) {
            return (i == -1) != this.A;
        }
        return ((i == -1) == this.A) == t2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int y1(int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        return F2(i, recyclerView$w, recyclerView$b0);
    }

    public void y2(int i, RecyclerView$b0 recyclerView$b0) {
        int iJ2;
        int i2;
        if (i > 0) {
            iJ2 = k2();
            i2 = 1;
        } else {
            iJ2 = j2();
            i2 = -1;
        }
        this.y.a = true;
        O2(iJ2, recyclerView$b0);
        G2(i2);
        g gVar = this.y;
        gVar.c = iJ2 + gVar.d;
        gVar.b = Math.abs(i);
    }

    public final void z2(View view) {
        for (int i = this.s - 1; i >= 0; i--) {
            this.t[i].u(view);
        }
    }
}

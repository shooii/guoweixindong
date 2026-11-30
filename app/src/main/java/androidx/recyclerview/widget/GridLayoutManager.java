package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;
import android.widget.GridView;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.f2;
import defpackage.f2$f;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean I;
    public int J;
    public int[] K;
    public View[] L;
    public final SparseIntArray M;
    public final SparseIntArray N;
    public GridLayoutManager$c O;
    public final Rect P;
    public boolean Q;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new GridLayoutManager$a();
        this.P = new Rect();
        Z2(RecyclerView$p.i0(context, attributeSet, i, i2).b);
    }

    public static int[] M2(int[] iArr, int i, int i2) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void A2(boolean z) {
        if (z) {
            zu.a("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.A2(false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void C1(Rect rect, int i, int i2) {
        int iN;
        int iN2;
        if (this.K == null) {
            super.C1(rect, i, i2);
        }
        int iE0 = e0() + f0();
        int iG0 = g0() + d0();
        if (this.s == 1) {
            iN2 = RecyclerView$p.n(i2, rect.height() + iG0, b0());
            int[] iArr = this.K;
            iN = RecyclerView$p.n(i, iArr[iArr.length - 1] + iE0, c0());
        } else {
            iN = RecyclerView$p.n(i, rect.width() + iE0, c0());
            int[] iArr2 = this.K;
            iN2 = RecyclerView$p.n(i2, iArr2[iArr2.length - 1] + iG0, b0());
        }
        B1(iN, iN2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView$p
    public RecyclerView$q D() {
        return this.s == 0 ? new GridLayoutManager$b(-2, -1) : new GridLayoutManager$b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public RecyclerView$q E(Context context, AttributeSet attributeSet) {
        return new GridLayoutManager$b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public RecyclerView$q F(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return viewGroup$LayoutParams instanceof ViewGroup$MarginLayoutParams ? new GridLayoutManager$b((ViewGroup$MarginLayoutParams) viewGroup$LayoutParams) : new GridLayoutManager$b(viewGroup$LayoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0110  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView$p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View J0(View view, int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        int iJ;
        int i2;
        int iJ2;
        View view2;
        View view3;
        View view4;
        int i3;
        int i4;
        int i5;
        boolean zHasFocusable;
        int i6;
        RecyclerView$w recyclerView$w2 = recyclerView$w;
        RecyclerView$b0 recyclerView$b1 = recyclerView$b0;
        View viewB = B(view);
        View view5 = null;
        if (viewB == null) {
            return null;
        }
        GridLayoutManager$b gridLayoutManager$b = (GridLayoutManager$b) viewB.getLayoutParams();
        int i7 = gridLayoutManager$b.e;
        int i8 = gridLayoutManager$b.f + i7;
        if (super.J0(view, i, recyclerView$w, recyclerView$b0) == null) {
            return null;
        }
        if ((R1(i) == 1) != this.x) {
            iJ2 = J() - 1;
            iJ = -1;
            i2 = -1;
        } else {
            iJ = J();
            i2 = 1;
            iJ2 = 0;
        }
        boolean z = this.s == 1 && m2();
        int iT2 = T2(recyclerView$w2, recyclerView$b1, iJ2);
        int i9 = -1;
        int i10 = -1;
        int iMin = 0;
        int iMin2 = 0;
        int i11 = iJ2;
        View view6 = null;
        while (i11 != iJ) {
            int iT3 = T2(recyclerView$w2, recyclerView$b1, i11);
            View viewI = I(i11);
            if (viewI == viewB) {
                break;
            }
            if (!viewI.hasFocusable() || iT3 == iT2) {
                GridLayoutManager$b gridLayoutManager$b2 = (GridLayoutManager$b) viewI.getLayoutParams();
                int i12 = gridLayoutManager$b2.e;
                view2 = viewB;
                int i13 = gridLayoutManager$b2.f + i12;
                if (viewI.hasFocusable() && i12 == i7 && i13 == i8) {
                    return viewI;
                }
                if (!(viewI.hasFocusable() && view5 == null) && (viewI.hasFocusable() || view6 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i13, i8) - Math.max(i12, i7);
                    if (!viewI.hasFocusable()) {
                        if (view3 == null) {
                            view4 = view6;
                            i3 = iMin;
                            if (y0(viewI, false, true)) {
                                i4 = iMin2;
                                if (iMin3 > i4) {
                                    i5 = i10;
                                } else if (iMin3 == i4) {
                                    i5 = i10;
                                    if (z == (i12 > i5)) {
                                    }
                                    iMin = i3;
                                    view5 = view3;
                                    i11 += i2;
                                    recyclerView$w2 = recyclerView$w;
                                    recyclerView$b1 = recyclerView$b0;
                                    viewB = view2;
                                } else {
                                    i5 = i10;
                                }
                                zHasFocusable = viewI.hasFocusable();
                                i6 = gridLayoutManager$b2.e;
                                if (zHasFocusable) {
                                    iMin = Math.min(i13, i8) - Math.max(i12, i7);
                                    i10 = i5;
                                    iMin2 = i4;
                                    i9 = i6;
                                    view6 = view4;
                                    view5 = viewI;
                                } else {
                                    iMin2 = Math.min(i13, i8) - Math.max(i12, i7);
                                    view6 = viewI;
                                    i10 = i6;
                                    iMin = i3;
                                    view5 = view3;
                                }
                                i11 += i2;
                                recyclerView$w2 = recyclerView$w;
                                recyclerView$b1 = recyclerView$b0;
                                viewB = view2;
                            }
                            i10 = i5;
                            iMin2 = i4;
                            view6 = view4;
                            iMin = i3;
                            view5 = view3;
                            i11 += i2;
                            recyclerView$w2 = recyclerView$w;
                            recyclerView$b1 = recyclerView$b0;
                            viewB = view2;
                        }
                        i5 = i10;
                        i4 = iMin2;
                        i10 = i5;
                        iMin2 = i4;
                        view6 = view4;
                        iMin = i3;
                        view5 = view3;
                        i11 += i2;
                        recyclerView$w2 = recyclerView$w;
                        recyclerView$b1 = recyclerView$b0;
                        viewB = view2;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                } else {
                    view3 = view5;
                }
                view4 = view6;
                i3 = iMin;
                i5 = i10;
                i4 = iMin2;
                zHasFocusable = viewI.hasFocusable();
                i6 = gridLayoutManager$b2.e;
                if (zHasFocusable) {
                    iMin = Math.min(i13, i8) - Math.max(i12, i7);
                    i10 = i5;
                    iMin2 = i4;
                    i9 = i6;
                    view6 = view4;
                    view5 = viewI;
                } else {
                    iMin2 = Math.min(i13, i8) - Math.max(i12, i7);
                    view6 = viewI;
                    i10 = i6;
                    iMin = i3;
                    view5 = view3;
                }
                i11 += i2;
                recyclerView$w2 = recyclerView$w;
                recyclerView$b1 = recyclerView$b0;
                viewB = view2;
            } else {
                if (view5 != null) {
                    break;
                }
                view2 = viewB;
                view3 = view5;
            }
            view4 = view6;
            i3 = iMin;
            i5 = i10;
            i4 = iMin2;
            i10 = i5;
            iMin2 = i4;
            view6 = view4;
            iMin = i3;
            view5 = view3;
            i11 += i2;
            recyclerView$w2 = recyclerView$w;
            recyclerView$b1 = recyclerView$b0;
            viewB = view2;
        }
        View view7 = view5;
        return view7 != null ? view7 : view6;
    }

    public final void J2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (z) {
            i4 = 1;
            i3 = i;
            i2 = 0;
        } else {
            i2 = i - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View view = this.L[i2];
            GridLayoutManager$b gridLayoutManager$b = (GridLayoutManager$b) view.getLayoutParams();
            int iV2 = V2(recyclerView$w, recyclerView$b0, h0(view));
            gridLayoutManager$b.f = iV2;
            gridLayoutManager$b.e = i5;
            i5 += iV2;
            i2 += i4;
        }
    }

    public final void K2() {
        int iJ = J();
        for (int i = 0; i < iJ; i++) {
            GridLayoutManager$b gridLayoutManager$b = (GridLayoutManager$b) I(i).getLayoutParams();
            int iA = gridLayoutManager$b.a();
            this.M.put(iA, gridLayoutManager$b.f());
            this.N.put(iA, gridLayoutManager$b.e());
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView$p
    public boolean L1() {
        return this.D == null && !this.I;
    }

    public final void L2(int i) {
        this.K = M2(this.K, this.J, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int N(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        if (this.s == 1) {
            return this.J;
        }
        if (recyclerView$b0.b() < 1) {
            return 0;
        }
        return T2(recyclerView$w, recyclerView$b0, recyclerView$b0.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void N0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, f2 f2Var) {
        super.N0(recyclerView$w, recyclerView$b0, f2Var);
        f2Var.Q(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void N1(RecyclerView$b0 recyclerView$b0, LinearLayoutManager$c linearLayoutManager$c, RecyclerView$p$c recyclerView$p$c) {
        int iF = this.J;
        for (int i = 0; i < this.J && linearLayoutManager$c.c(recyclerView$b0) && iF > 0; i++) {
            int i2 = linearLayoutManager$c.d;
            recyclerView$p$c.a(i2, Math.max(0, linearLayoutManager$c.g));
            iF -= this.O.f(i2);
            linearLayoutManager$c.d += linearLayoutManager$c.e;
        }
    }

    public final void N2() {
        this.M.clear();
        this.N.clear();
    }

    public final int O2(RecyclerView$b0 recyclerView$b0) {
        if (J() != 0 && recyclerView$b0.b() != 0) {
            T1();
            boolean zN2 = n2();
            View viewX1 = X1(!zN2, true);
            View viewW1 = W1(!zN2, true);
            if (viewX1 != null && viewW1 != null) {
                int iB = this.O.b(h0(viewX1), this.J);
                int iB2 = this.O.b(h0(viewW1), this.J);
                int iMax = this.x ? Math.max(0, ((this.O.b(recyclerView$b0.b() - 1, this.J) + 1) - Math.max(iB, iB2)) - 1) : Math.max(0, Math.min(iB, iB2));
                if (zN2) {
                    return Math.round((iMax * (Math.abs(this.u.d(viewW1) - this.u.g(viewX1)) / ((this.O.b(h0(viewW1), this.J) - this.O.b(h0(viewX1), this.J)) + 1))) + (this.u.m() - this.u.g(viewX1)));
                }
                return iMax;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void P0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, View view, f2 f2Var) {
        ViewGroup$LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof GridLayoutManager$b)) {
            super.O0(view, f2Var);
            return;
        }
        GridLayoutManager$b gridLayoutManager$b = (GridLayoutManager$b) layoutParams;
        int iT2 = T2(recyclerView$w, recyclerView$b0, gridLayoutManager$b.a());
        if (this.s == 0) {
            f2Var.T(f2$f.a(gridLayoutManager$b.e(), gridLayoutManager$b.f(), iT2, 1, false, false));
        } else {
            f2Var.T(f2$f.a(iT2, 1, gridLayoutManager$b.e(), gridLayoutManager$b.f(), false, false));
        }
    }

    public final int P2(RecyclerView$b0 recyclerView$b0) {
        if (J() != 0 && recyclerView$b0.b() != 0) {
            T1();
            View viewX1 = X1(!n2(), true);
            View viewW1 = W1(!n2(), true);
            if (viewX1 != null && viewW1 != null) {
                if (!n2()) {
                    return this.O.b(recyclerView$b0.b() - 1, this.J) + 1;
                }
                return (int) (((this.u.d(viewW1) - this.u.g(viewX1)) / ((this.O.b(h0(viewW1), this.J) - this.O.b(h0(viewX1), this.J)) + 1)) * (this.O.b(recyclerView$b0.b() - 1, this.J) + 1));
            }
        }
        return 0;
    }

    public final void Q2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, LinearLayoutManager$a linearLayoutManager$a, int i) {
        boolean z = i == 1;
        int iU2 = U2(recyclerView$w, recyclerView$b0, linearLayoutManager$a.b);
        if (z) {
            while (iU2 > 0) {
                int i2 = linearLayoutManager$a.b;
                if (i2 <= 0) {
                    return;
                }
                int i3 = i2 - 1;
                linearLayoutManager$a.b = i3;
                iU2 = U2(recyclerView$w, recyclerView$b0, i3);
            }
            return;
        }
        int iB = recyclerView$b0.b() - 1;
        int i4 = linearLayoutManager$a.b;
        while (i4 < iB) {
            int i5 = i4 + 1;
            int iU3 = U2(recyclerView$w, recyclerView$b0, i5);
            if (iU3 <= iU2) {
                break;
            }
            i4 = i5;
            iU2 = iU3;
        }
        linearLayoutManager$a.b = i4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void R0(RecyclerView recyclerView, int i, int i2) {
        this.O.h();
        this.O.g();
    }

    public final void R2() {
        View[] viewArr = this.L;
        if (viewArr == null || viewArr.length != this.J) {
            this.L = new View[this.J];
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void S0(RecyclerView recyclerView) {
        this.O.h();
        this.O.g();
    }

    public int S2(int i, int i2) {
        if (this.s != 1 || !m2()) {
            int[] iArr = this.K;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.K;
        int i3 = this.J;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void T0(RecyclerView recyclerView, int i, int i2, int i3) {
        this.O.h();
        this.O.g();
    }

    public final int T2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, int i) {
        if (!recyclerView$b0.e()) {
            return this.O.b(i, this.J);
        }
        int iF = recyclerView$w.f(i);
        if (iF != -1) {
            return this.O.b(iF, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void U0(RecyclerView recyclerView, int i, int i2) {
        this.O.h();
        this.O.g();
    }

    public final int U2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, int i) {
        if (!recyclerView$b0.e()) {
            return this.O.c(i, this.J);
        }
        int i2 = this.N.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iF = recyclerView$w.f(i);
        if (iF != -1) {
            return this.O.c(iF, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    public final int V2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, int i) {
        if (!recyclerView$b0.e()) {
            return this.O.f(i);
        }
        int i2 = this.M.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iF = recyclerView$w.f(i);
        if (iF != -1) {
            return this.O.f(iF);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void W0(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.O.h();
        this.O.g();
    }

    public final void W2(float f, int i) {
        L2(Math.max(Math.round(f * this.J), i));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView$p
    public void X0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        if (recyclerView$b0.e()) {
            K2();
        }
        super.X0(recyclerView$w, recyclerView$b0);
        N2();
    }

    public final void X2(View view, int i, boolean z) {
        int iK;
        int iK2;
        GridLayoutManager$b gridLayoutManager$b = (GridLayoutManager$b) view.getLayoutParams();
        Rect rect = gridLayoutManager$b.b;
        int i2 = rect.top + rect.bottom + ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).topMargin + ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).leftMargin + ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).rightMargin;
        int iS2 = S2(gridLayoutManager$b.e, gridLayoutManager$b.f);
        if (this.s == 1) {
            iK2 = RecyclerView$p.K(iS2, i, i3, ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).width, false);
            iK = RecyclerView$p.K(this.u.n(), X(), i2, ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).height, true);
        } else {
            int iK3 = RecyclerView$p.K(iS2, i, i2, ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).height, false);
            int iK4 = RecyclerView$p.K(this.u.n(), p0(), i3, ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).width, true);
            iK = iK3;
            iK2 = iK4;
        }
        Y2(view, iK2, iK, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView$p
    public void Y0(RecyclerView$b0 recyclerView$b0) {
        super.Y0(recyclerView$b0);
        this.I = false;
    }

    public final void Y2(View view, int i, int i2, boolean z) {
        RecyclerView$q recyclerView$q = (RecyclerView$q) view.getLayoutParams();
        if (z ? H1(view, i, i2, recyclerView$q) : F1(view, i, i2, recyclerView$q)) {
            view.measure(i, i2);
        }
    }

    public void Z2(int i) {
        if (i == this.J) {
            return;
        }
        this.I = true;
        if (i < 1) {
            a.a("Span count should be at least 1. Provided ", i);
            return;
        }
        this.J = i;
        this.O.h();
        t1();
    }

    public final void a3() {
        int iW;
        int iG0;
        if (l2() == 1) {
            iW = o0() - f0();
            iG0 = e0();
        } else {
            iW = W() - d0();
            iG0 = g0();
        }
        L2(iW - iG0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View f2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, boolean z, boolean z2) {
        int i;
        int iJ;
        int iJ2 = J();
        int i2 = 1;
        if (z2) {
            iJ = J() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iJ2;
            iJ = 0;
        }
        int iB = recyclerView$b0.b();
        T1();
        int iM = this.u.m();
        int i3 = this.u.i();
        View view = null;
        View view2 = null;
        while (iJ != i) {
            View viewI = I(iJ);
            int iH0 = h0(viewI);
            if (iH0 >= 0 && iH0 < iB && U2(recyclerView$w, recyclerView$b0, iH0) == 0) {
                if (((RecyclerView$q) viewI.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewI;
                    }
                } else {
                    if (this.u.g(viewI) < i3 && this.u.d(viewI) >= iM) {
                        return viewI;
                    }
                    if (view == null) {
                        view = viewI;
                    }
                }
            }
            iJ += i2;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int k0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        if (this.s == 0) {
            return this.J;
        }
        if (recyclerView$b0.b() < 1) {
            return 0;
        }
        return T2(recyclerView$w, recyclerView$b0, recyclerView$b0.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public boolean m(RecyclerView$q recyclerView$q) {
        return recyclerView$q instanceof GridLayoutManager$b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void o2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, LinearLayoutManager$c linearLayoutManager$c, LinearLayoutManager$b linearLayoutManager$b) {
        int i;
        int i2;
        int iG0;
        int iF;
        int iK;
        int iK2;
        View viewD;
        GridLayoutManager gridLayoutManager = this;
        int iL = gridLayoutManager.u.l();
        int iE0 = 0;
        boolean z = iL != 1073741824;
        int i3 = gridLayoutManager.J() > 0 ? gridLayoutManager.K[gridLayoutManager.J] : 0;
        if (z) {
            gridLayoutManager.a3();
        }
        boolean z2 = linearLayoutManager$c.e == 1;
        int iU2 = gridLayoutManager.J;
        if (!z2) {
            iU2 = gridLayoutManager.U2(recyclerView$w, recyclerView$b0, linearLayoutManager$c.d) + gridLayoutManager.V2(recyclerView$w, recyclerView$b0, linearLayoutManager$c.d);
        }
        int i4 = 0;
        while (i4 < gridLayoutManager.J && linearLayoutManager$c.c(recyclerView$b0) && iU2 > 0) {
            int i5 = linearLayoutManager$c.d;
            int iV2 = gridLayoutManager.V2(recyclerView$w, recyclerView$b0, i5);
            if (iV2 > gridLayoutManager.J) {
                throw new IllegalArgumentException("Item at position " + i5 + " requires " + iV2 + " spans but GridLayoutManager has only " + gridLayoutManager.J + " spans.");
            }
            iU2 -= iV2;
            if (iU2 < 0 || (viewD = linearLayoutManager$c.d(recyclerView$w)) == null) {
                break;
            }
            gridLayoutManager.L[i4] = viewD;
            i4++;
        }
        if (i4 == 0) {
            linearLayoutManager$b.b = true;
            return;
        }
        gridLayoutManager.J2(recyclerView$w, recyclerView$b0, i4, z2);
        float f = BitmapDescriptorFactory.HUE_RED;
        int i6 = 0;
        for (int i7 = 0; i7 < i4; i7++) {
            View view = gridLayoutManager.L[i7];
            if (linearLayoutManager$c.l == null) {
                if (z2) {
                    gridLayoutManager.d(view);
                } else {
                    gridLayoutManager.e(view, 0);
                }
            } else if (z2) {
                gridLayoutManager.b(view);
            } else {
                gridLayoutManager.c(view, 0);
            }
            gridLayoutManager.j(view, gridLayoutManager.P);
            gridLayoutManager.X2(view, iL, false);
            int iE = gridLayoutManager.u.e(view);
            if (iE > i6) {
                i6 = iE;
            }
            float f2 = (gridLayoutManager.u.f(view) * 1.0f) / ((GridLayoutManager$b) view.getLayoutParams()).f;
            if (f2 > f) {
                f = f2;
            }
        }
        if (z) {
            gridLayoutManager.W2(f, i3);
            i6 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                View view2 = gridLayoutManager.L[i8];
                gridLayoutManager.X2(view2, 1073741824, true);
                int iE2 = gridLayoutManager.u.e(view2);
                if (iE2 > i6) {
                    i6 = iE2;
                }
            }
        }
        for (int i9 = 0; i9 < i4; i9++) {
            View view3 = gridLayoutManager.L[i9];
            if (gridLayoutManager.u.e(view3) != i6) {
                GridLayoutManager$b gridLayoutManager$b = (GridLayoutManager$b) view3.getLayoutParams();
                Rect rect = gridLayoutManager$b.b;
                int i10 = rect.top + rect.bottom + ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).topMargin + ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).bottomMargin;
                int i11 = rect.left + rect.right + ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).leftMargin + ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).rightMargin;
                int iS2 = gridLayoutManager.S2(gridLayoutManager$b.e, gridLayoutManager$b.f);
                if (gridLayoutManager.s == 1) {
                    iK2 = RecyclerView$p.K(iS2, 1073741824, i11, ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).width, false);
                    iK = View$MeasureSpec.makeMeasureSpec(i6 - i10, 1073741824);
                } else {
                    int iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(i6 - i11, 1073741824);
                    iK = RecyclerView$p.K(iS2, 1073741824, i10, ((ViewGroup$MarginLayoutParams) gridLayoutManager$b).height, false);
                    iK2 = iMakeMeasureSpec;
                }
                gridLayoutManager.Y2(view3, iK2, iK, true);
            }
        }
        linearLayoutManager$b.a = i6;
        int i12 = gridLayoutManager.s;
        int i13 = linearLayoutManager$c.f;
        if (i12 == 1) {
            i2 = linearLayoutManager$c.b;
            if (i13 == -1) {
                iG0 = i2 - i6;
            } else {
                iG0 = i2;
                i2 = i6 + i2;
            }
            i = iE0;
        } else {
            int i14 = linearLayoutManager$c.b;
            if (i13 == -1) {
                iE0 = i14 - i6;
                i = i14;
            } else {
                i = i6 + i14;
                iE0 = i14;
            }
            i2 = 0;
            iG0 = 0;
        }
        int iF2 = i;
        int i15 = 0;
        while (true) {
            View[] viewArr = gridLayoutManager.L;
            if (i15 >= i4) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            int i16 = i2;
            View view4 = viewArr[i15];
            GridLayoutManager$b gridLayoutManager$b2 = (GridLayoutManager$b) view4.getLayoutParams();
            if (gridLayoutManager.s == 1) {
                if (gridLayoutManager.m2()) {
                    iF2 = gridLayoutManager.K[gridLayoutManager.J - gridLayoutManager$b2.e] + gridLayoutManager.e0();
                    iE0 = iF2 - gridLayoutManager.u.f(view4);
                } else {
                    iE0 = gridLayoutManager.e0() + gridLayoutManager.K[gridLayoutManager$b2.e];
                    iF2 = gridLayoutManager.u.f(view4) + iE0;
                }
                iF = i16;
            } else {
                iG0 = gridLayoutManager.g0() + gridLayoutManager.K[gridLayoutManager$b2.e];
                iF = gridLayoutManager.u.f(view4) + iG0;
            }
            gridLayoutManager.z0(view4, iE0, iG0, iF2, iF);
            i2 = iF;
            if (gridLayoutManager$b2.c() || gridLayoutManager$b2.b()) {
                linearLayoutManager$b.c = true;
            }
            linearLayoutManager$b.d = view4.hasFocusable() | linearLayoutManager$b.d;
            i15++;
            gridLayoutManager = this;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void q2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, LinearLayoutManager$a linearLayoutManager$a, int i) {
        super.q2(recyclerView$w, recyclerView$b0, linearLayoutManager$a, i);
        a3();
        if (recyclerView$b0.b() > 0 && !recyclerView$b0.e()) {
            Q2(recyclerView$w, recyclerView$b0, linearLayoutManager$a, i);
        }
        R2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView$p
    public int r(RecyclerView$b0 recyclerView$b0) {
        return this.Q ? O2(recyclerView$b0) : super.r(recyclerView$b0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView$p
    public int s(RecyclerView$b0 recyclerView$b0) {
        return this.Q ? P2(recyclerView$b0) : super.s(recyclerView$b0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView$p
    public int u(RecyclerView$b0 recyclerView$b0) {
        return this.Q ? O2(recyclerView$b0) : super.u(recyclerView$b0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView$p
    public int v(RecyclerView$b0 recyclerView$b0) {
        return this.Q ? P2(recyclerView$b0) : super.v(recyclerView$b0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView$p
    public int w1(int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        a3();
        R2();
        return super.w1(i, recyclerView$w, recyclerView$b0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView$p
    public int y1(int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        a3();
        R2();
        return super.y1(i, recyclerView$w, recyclerView$b0);
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new GridLayoutManager$a();
        this.P = new Rect();
        Z2(i);
    }
}

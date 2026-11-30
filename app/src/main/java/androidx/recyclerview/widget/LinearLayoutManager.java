package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class LinearLayoutManager extends RecyclerView$p implements RecyclerView$a0$b {
    public int A;
    public int B;
    public boolean C;
    public LinearLayoutManager$d D;
    public final LinearLayoutManager$a E;
    public final LinearLayoutManager$b F;
    public int G;
    public int[] H;
    public int s;
    public LinearLayoutManager$c t;
    public j u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.s = 1;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new LinearLayoutManager$a();
        this.F = new LinearLayoutManager$b();
        this.G = 2;
        this.H = new int[2];
        RecyclerView$p$d recyclerView$p$dI0 = RecyclerView$p.i0(context, attributeSet, i, i2);
        y2(recyclerView$p$dI0.a);
        z2(recyclerView$p$dI0.c);
        A2(recyclerView$p$dI0.d);
    }

    public void A2(boolean z) {
        g(null);
        if (this.y == z) {
            return;
        }
        this.y = z;
        t1();
    }

    public final boolean B2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, LinearLayoutManager$a linearLayoutManager$a) {
        View viewF2;
        boolean z = false;
        if (J() == 0) {
            return false;
        }
        View viewV = V();
        if (viewV != null && linearLayoutManager$a.d(viewV, recyclerView$b0)) {
            linearLayoutManager$a.c(viewV, h0(viewV));
            return true;
        }
        boolean z2 = this.v;
        boolean z3 = this.y;
        if (z2 != z3 || (viewF2 = f2(recyclerView$w, recyclerView$b0, linearLayoutManager$a.d, z3)) == null) {
            return false;
        }
        linearLayoutManager$a.b(viewF2, h0(viewF2));
        if (!recyclerView$b0.e() && L1()) {
            int iG = this.u.g(viewF2);
            int iD = this.u.d(viewF2);
            int iM = this.u.m();
            int i = this.u.i();
            boolean z4 = iD <= iM && iG < iM;
            if (iG >= i && iD > i) {
                z = true;
            }
            if (z4 || z) {
                if (linearLayoutManager$a.d) {
                    iM = i;
                }
                linearLayoutManager$a.c = iM;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public View C(int i) {
        int iJ = J();
        if (iJ == 0) {
            return null;
        }
        int iH0 = i - h0(I(0));
        if (iH0 >= 0 && iH0 < iJ) {
            View viewI = I(iH0);
            if (h0(viewI) == i) {
                return viewI;
            }
        }
        return super.C(i);
    }

    public final boolean C2(RecyclerView$b0 recyclerView$b0, LinearLayoutManager$a linearLayoutManager$a) {
        int i;
        if (!recyclerView$b0.e() && (i = this.A) != -1) {
            if (i >= 0 && i < recyclerView$b0.b()) {
                linearLayoutManager$a.b = this.A;
                LinearLayoutManager$d linearLayoutManager$d = this.D;
                if (linearLayoutManager$d != null && linearLayoutManager$d.a()) {
                    boolean z = this.D.c;
                    linearLayoutManager$a.d = z;
                    j jVar = this.u;
                    if (z) {
                        linearLayoutManager$a.c = jVar.i() - this.D.b;
                    } else {
                        linearLayoutManager$a.c = jVar.m() + this.D.b;
                    }
                    return true;
                }
                if (this.B != Integer.MIN_VALUE) {
                    boolean z2 = this.x;
                    linearLayoutManager$a.d = z2;
                    j jVar2 = this.u;
                    if (z2) {
                        linearLayoutManager$a.c = jVar2.i() - this.B;
                    } else {
                        linearLayoutManager$a.c = jVar2.m() + this.B;
                    }
                    return true;
                }
                View viewC = C(this.A);
                if (viewC == null) {
                    if (J() > 0) {
                        linearLayoutManager$a.d = (this.A < h0(I(0))) == this.x;
                    }
                    linearLayoutManager$a.a();
                } else {
                    if (this.u.e(viewC) > this.u.n()) {
                        linearLayoutManager$a.a();
                        return true;
                    }
                    int iG = this.u.g(viewC) - this.u.m();
                    j jVar3 = this.u;
                    if (iG < 0) {
                        linearLayoutManager$a.c = jVar3.m();
                        linearLayoutManager$a.d = false;
                        return true;
                    }
                    if (jVar3.i() - this.u.d(viewC) < 0) {
                        linearLayoutManager$a.c = this.u.i();
                        linearLayoutManager$a.d = true;
                        return true;
                    }
                    boolean z3 = linearLayoutManager$a.d;
                    j jVar4 = this.u;
                    linearLayoutManager$a.c = z3 ? jVar4.d(viewC) + this.u.o() : jVar4.g(viewC);
                }
                return true;
            }
            this.A = -1;
            this.B = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public RecyclerView$q D() {
        return new RecyclerView$q(-2, -2);
    }

    public final void D2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, LinearLayoutManager$a linearLayoutManager$a) {
        if (C2(recyclerView$b0, linearLayoutManager$a) || B2(recyclerView$w, recyclerView$b0, linearLayoutManager$a)) {
            return;
        }
        linearLayoutManager$a.a();
        linearLayoutManager$a.b = this.y ? recyclerView$b0.b() - 1 : 0;
    }

    public final void E2(int i, int i2, boolean z, RecyclerView$b0 recyclerView$b0) {
        int iM;
        this.t.m = v2();
        this.t.f = i;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        M1(recyclerView$b0, iArr);
        int iMax = Math.max(0, this.H[0]);
        int iMax2 = Math.max(0, this.H[1]);
        boolean z2 = i == 1;
        LinearLayoutManager$c linearLayoutManager$c = this.t;
        int i3 = z2 ? iMax2 : iMax;
        linearLayoutManager$c.h = i3;
        if (!z2) {
            iMax = iMax2;
        }
        linearLayoutManager$c.i = iMax;
        if (z2) {
            linearLayoutManager$c.h = i3 + this.u.j();
            View viewI2 = i2();
            LinearLayoutManager$c linearLayoutManager$c2 = this.t;
            linearLayoutManager$c2.e = this.x ? -1 : 1;
            int iH0 = h0(viewI2);
            LinearLayoutManager$c linearLayoutManager$c3 = this.t;
            linearLayoutManager$c2.d = iH0 + linearLayoutManager$c3.e;
            linearLayoutManager$c3.b = this.u.d(viewI2);
            iM = this.u.d(viewI2) - this.u.i();
        } else {
            View viewJ2 = j2();
            this.t.h += this.u.m();
            LinearLayoutManager$c linearLayoutManager$c4 = this.t;
            linearLayoutManager$c4.e = this.x ? 1 : -1;
            int iH1 = h0(viewJ2);
            LinearLayoutManager$c linearLayoutManager$c5 = this.t;
            linearLayoutManager$c4.d = iH1 + linearLayoutManager$c5.e;
            linearLayoutManager$c5.b = this.u.g(viewJ2);
            iM = (-this.u.g(viewJ2)) + this.u.m();
        }
        LinearLayoutManager$c linearLayoutManager$c6 = this.t;
        linearLayoutManager$c6.c = i2;
        if (z) {
            linearLayoutManager$c6.c = i2 - iM;
        }
        linearLayoutManager$c6.g = iM;
    }

    public final void F2(int i, int i2) {
        this.t.c = this.u.i() - i2;
        LinearLayoutManager$c linearLayoutManager$c = this.t;
        linearLayoutManager$c.e = this.x ? -1 : 1;
        linearLayoutManager$c.d = i;
        linearLayoutManager$c.f = 1;
        linearLayoutManager$c.b = i2;
        linearLayoutManager$c.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public boolean G1() {
        return (X() == 1073741824 || p0() == 1073741824 || !q0()) ? false : true;
    }

    public final void G2(LinearLayoutManager$a linearLayoutManager$a) {
        F2(linearLayoutManager$a.b, linearLayoutManager$a.c);
    }

    public final void H2(int i, int i2) {
        this.t.c = i2 - this.u.m();
        LinearLayoutManager$c linearLayoutManager$c = this.t;
        linearLayoutManager$c.d = i;
        linearLayoutManager$c.e = this.x ? 1 : -1;
        linearLayoutManager$c.f = -1;
        linearLayoutManager$c.b = i2;
        linearLayoutManager$c.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void I0(RecyclerView recyclerView, RecyclerView$w recyclerView$w) {
        super.I0(recyclerView, recyclerView$w);
        if (this.C) {
            k1(recyclerView$w);
            recyclerView$w.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void I1(RecyclerView recyclerView, RecyclerView$b0 recyclerView$b0, int i) {
        h hVar = new h(recyclerView.getContext());
        hVar.p(i);
        J1(hVar);
    }

    public final void I2(LinearLayoutManager$a linearLayoutManager$a) {
        H2(linearLayoutManager$a.b, linearLayoutManager$a.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public View J0(View view, int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        int iR1;
        w2();
        if (J() == 0 || (iR1 = R1(i)) == Integer.MIN_VALUE) {
            return null;
        }
        T1();
        E2(iR1, (int) (this.u.n() * 0.33333334f), false, recyclerView$b0);
        LinearLayoutManager$c linearLayoutManager$c = this.t;
        linearLayoutManager$c.g = Integer.MIN_VALUE;
        linearLayoutManager$c.a = false;
        U1(recyclerView$w, linearLayoutManager$c, recyclerView$b0, true);
        View viewE2 = iR1 == -1 ? e2() : d2();
        View viewJ2 = iR1 == -1 ? j2() : i2();
        if (!viewJ2.hasFocusable()) {
            return viewE2;
        }
        if (viewE2 == null) {
            return null;
        }
        return viewJ2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void K0(AccessibilityEvent accessibilityEvent) {
        super.K0(accessibilityEvent);
        if (J() > 0) {
            accessibilityEvent.setFromIndex(Y1());
            accessibilityEvent.setToIndex(a2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public boolean L1() {
        return this.D == null && this.v == this.y;
    }

    public void M1(RecyclerView$b0 recyclerView$b0, int[] iArr) {
        int i;
        int iK2 = k2(recyclerView$b0);
        if (this.t.f == -1) {
            i = 0;
        } else {
            i = iK2;
            iK2 = 0;
        }
        iArr[0] = iK2;
        iArr[1] = i;
    }

    public void N1(RecyclerView$b0 recyclerView$b0, LinearLayoutManager$c linearLayoutManager$c, RecyclerView$p$c recyclerView$p$c) {
        int i = linearLayoutManager$c.d;
        if (i < 0 || i >= recyclerView$b0.b()) {
            return;
        }
        recyclerView$p$c.a(i, Math.max(0, linearLayoutManager$c.g));
    }

    public final int O1(RecyclerView$b0 recyclerView$b0) {
        if (J() == 0) {
            return 0;
        }
        T1();
        return m.a(recyclerView$b0, this.u, X1(!this.z, true), W1(!this.z, true), this, this.z);
    }

    public final int P1(RecyclerView$b0 recyclerView$b0) {
        if (J() == 0) {
            return 0;
        }
        T1();
        return m.b(recyclerView$b0, this.u, X1(!this.z, true), W1(!this.z, true), this, this.z, this.x);
    }

    public final int Q1(RecyclerView$b0 recyclerView$b0) {
        if (J() == 0) {
            return 0;
        }
        T1();
        return m.c(recyclerView$b0, this.u, X1(!this.z, true), W1(!this.z, true), this, this.z);
    }

    public int R1(int i) {
        if (i == 1) {
            return (this.s != 1 && m2()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.s != 1 && m2()) ? -1 : 1;
        }
        if (i == 17) {
            return this.s == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.s == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.s == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.s == 0 ? 1 : Integer.MIN_VALUE;
    }

    public LinearLayoutManager$c S1() {
        return new LinearLayoutManager$c();
    }

    public void T1() {
        if (this.t == null) {
            this.t = S1();
        }
    }

    public int U1(RecyclerView$w recyclerView$w, LinearLayoutManager$c linearLayoutManager$c, RecyclerView$b0 recyclerView$b0, boolean z) {
        int i = linearLayoutManager$c.c;
        int i2 = linearLayoutManager$c.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                linearLayoutManager$c.g = i2 + i;
            }
            r2(recyclerView$w, linearLayoutManager$c);
        }
        int i3 = linearLayoutManager$c.c + linearLayoutManager$c.h;
        LinearLayoutManager$b linearLayoutManager$b = this.F;
        while (true) {
            if ((!linearLayoutManager$c.m && i3 <= 0) || !linearLayoutManager$c.c(recyclerView$b0)) {
                break;
            }
            linearLayoutManager$b.a();
            o2(recyclerView$w, recyclerView$b0, linearLayoutManager$c, linearLayoutManager$b);
            if (!linearLayoutManager$b.b) {
                linearLayoutManager$c.b += linearLayoutManager$b.a * linearLayoutManager$c.f;
                if (!linearLayoutManager$b.c || linearLayoutManager$c.l != null || !recyclerView$b0.e()) {
                    int i4 = linearLayoutManager$c.c;
                    int i5 = linearLayoutManager$b.a;
                    linearLayoutManager$c.c = i4 - i5;
                    i3 -= i5;
                }
                int i6 = linearLayoutManager$c.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + linearLayoutManager$b.a;
                    linearLayoutManager$c.g = i7;
                    int i8 = linearLayoutManager$c.c;
                    if (i8 < 0) {
                        linearLayoutManager$c.g = i7 + i8;
                    }
                    r2(recyclerView$w, linearLayoutManager$c);
                }
                if (z && linearLayoutManager$b.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - linearLayoutManager$c.c;
    }

    public final View V1() {
        return b2(0, J());
    }

    public View W1(boolean z, boolean z2) {
        return this.x ? c2(0, J(), z, z2) : c2(J() - 1, -1, z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void X0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        int i;
        int i2;
        int i3;
        int i4;
        int iG2;
        int i5;
        View viewC;
        int iG;
        int i6;
        int i7 = -1;
        if (!(this.D == null && this.A == -1) && recyclerView$b0.b() == 0) {
            k1(recyclerView$w);
            return;
        }
        LinearLayoutManager$d linearLayoutManager$d = this.D;
        if (linearLayoutManager$d != null && linearLayoutManager$d.a()) {
            this.A = this.D.a;
        }
        T1();
        this.t.a = false;
        w2();
        View viewV = V();
        LinearLayoutManager$a linearLayoutManager$a = this.E;
        if (!linearLayoutManager$a.e || this.A != -1 || this.D != null) {
            linearLayoutManager$a.e();
            LinearLayoutManager$a linearLayoutManager$a2 = this.E;
            linearLayoutManager$a2.d = this.x ^ this.y;
            D2(recyclerView$w, recyclerView$b0, linearLayoutManager$a2);
            this.E.e = true;
        } else if (viewV != null && (this.u.g(viewV) >= this.u.i() || this.u.d(viewV) <= this.u.m())) {
            this.E.c(viewV, h0(viewV));
        }
        LinearLayoutManager$c linearLayoutManager$c = this.t;
        linearLayoutManager$c.f = linearLayoutManager$c.k >= 0 ? 1 : -1;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        M1(recyclerView$b0, iArr);
        int iMax = Math.max(0, this.H[0]) + this.u.m();
        int iMax2 = Math.max(0, this.H[1]) + this.u.j();
        if (recyclerView$b0.e() && (i5 = this.A) != -1 && this.B != Integer.MIN_VALUE && (viewC = C(i5)) != null) {
            boolean z = this.x;
            j jVar = this.u;
            if (z) {
                i6 = jVar.i() - this.u.d(viewC);
                iG = this.B;
            } else {
                iG = jVar.g(viewC) - this.u.m();
                i6 = this.B;
            }
            int i8 = i6 - iG;
            if (i8 > 0) {
                iMax += i8;
            } else {
                iMax2 -= i8;
            }
        }
        LinearLayoutManager$a linearLayoutManager$a3 = this.E;
        boolean z2 = linearLayoutManager$a3.d;
        boolean z3 = this.x;
        if (!z2 ? !z3 : z3) {
            i7 = 1;
        }
        q2(recyclerView$w, recyclerView$b0, linearLayoutManager$a3, i7);
        w(recyclerView$w);
        this.t.m = v2();
        this.t.j = recyclerView$b0.e();
        this.t.i = 0;
        LinearLayoutManager$a linearLayoutManager$a4 = this.E;
        if (linearLayoutManager$a4.d) {
            I2(linearLayoutManager$a4);
            LinearLayoutManager$c linearLayoutManager$c2 = this.t;
            linearLayoutManager$c2.h = iMax;
            U1(recyclerView$w, linearLayoutManager$c2, recyclerView$b0, false);
            LinearLayoutManager$c linearLayoutManager$c3 = this.t;
            i2 = linearLayoutManager$c3.b;
            int i9 = linearLayoutManager$c3.d;
            int i10 = linearLayoutManager$c3.c;
            if (i10 > 0) {
                iMax2 += i10;
            }
            G2(this.E);
            LinearLayoutManager$c linearLayoutManager$c4 = this.t;
            linearLayoutManager$c4.h = iMax2;
            linearLayoutManager$c4.d += linearLayoutManager$c4.e;
            U1(recyclerView$w, linearLayoutManager$c4, recyclerView$b0, false);
            LinearLayoutManager$c linearLayoutManager$c5 = this.t;
            i = linearLayoutManager$c5.b;
            int i11 = linearLayoutManager$c5.c;
            if (i11 > 0) {
                H2(i9, i2);
                LinearLayoutManager$c linearLayoutManager$c6 = this.t;
                linearLayoutManager$c6.h = i11;
                U1(recyclerView$w, linearLayoutManager$c6, recyclerView$b0, false);
                i2 = this.t.b;
            }
        } else {
            G2(linearLayoutManager$a4);
            LinearLayoutManager$c linearLayoutManager$c7 = this.t;
            linearLayoutManager$c7.h = iMax2;
            U1(recyclerView$w, linearLayoutManager$c7, recyclerView$b0, false);
            LinearLayoutManager$c linearLayoutManager$c8 = this.t;
            i = linearLayoutManager$c8.b;
            int i12 = linearLayoutManager$c8.d;
            int i13 = linearLayoutManager$c8.c;
            if (i13 > 0) {
                iMax += i13;
            }
            I2(this.E);
            LinearLayoutManager$c linearLayoutManager$c9 = this.t;
            linearLayoutManager$c9.h = iMax;
            linearLayoutManager$c9.d += linearLayoutManager$c9.e;
            U1(recyclerView$w, linearLayoutManager$c9, recyclerView$b0, false);
            LinearLayoutManager$c linearLayoutManager$c10 = this.t;
            i2 = linearLayoutManager$c10.b;
            int i14 = linearLayoutManager$c10.c;
            if (i14 > 0) {
                F2(i12, i);
                LinearLayoutManager$c linearLayoutManager$c11 = this.t;
                linearLayoutManager$c11.h = i14;
                U1(recyclerView$w, linearLayoutManager$c11, recyclerView$b0, false);
                i = this.t.b;
            }
        }
        if (J() > 0) {
            if (this.x ^ this.y) {
                int iG3 = g2(i, recyclerView$w, recyclerView$b0, true);
                i3 = i2 + iG3;
                i4 = i + iG3;
                iG2 = h2(i3, recyclerView$w, recyclerView$b0, false);
            } else {
                int iH2 = h2(i2, recyclerView$w, recyclerView$b0, true);
                i3 = i2 + iH2;
                i4 = i + iH2;
                iG2 = g2(i4, recyclerView$w, recyclerView$b0, false);
            }
            i2 = i3 + iG2;
            i = i4 + iG2;
        }
        p2(recyclerView$w, recyclerView$b0, i2, i);
        if (recyclerView$b0.e()) {
            this.E.e();
        } else {
            this.u.s();
        }
        this.v = this.y;
    }

    public View X1(boolean z, boolean z2) {
        return this.x ? c2(J() - 1, -1, z, z2) : c2(0, J(), z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void Y0(RecyclerView$b0 recyclerView$b0) {
        super.Y0(recyclerView$b0);
        this.D = null;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.E.e();
    }

    public int Y1() {
        View viewC2 = c2(0, J(), false, true);
        if (viewC2 == null) {
            return -1;
        }
        return h0(viewC2);
    }

    public final View Z1() {
        return b2(J() - 1, -1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$a0$b
    public PointF a(int i) {
        if (J() == 0) {
            return null;
        }
        int i2 = (i < h0(I(0))) != this.x ? -1 : 1;
        return this.s == 0 ? new PointF(i2, BitmapDescriptorFactory.HUE_RED) : new PointF(BitmapDescriptorFactory.HUE_RED, i2);
    }

    public int a2() {
        View viewC2 = c2(J() - 1, -1, false, true);
        if (viewC2 == null) {
            return -1;
        }
        return h0(viewC2);
    }

    public View b2(int i, int i2) {
        int i3;
        int i4;
        T1();
        if (i2 <= i && i2 >= i) {
            return I(i);
        }
        if (this.u.g(I(i)) < this.u.m()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.s == 0 ? this.e.a(i, i2, i3, i4) : this.f.a(i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void c1(Parcelable parcelable) {
        if (parcelable instanceof LinearLayoutManager$d) {
            LinearLayoutManager$d linearLayoutManager$d = (LinearLayoutManager$d) parcelable;
            this.D = linearLayoutManager$d;
            if (this.A != -1) {
                linearLayoutManager$d.b();
            }
            t1();
        }
    }

    public View c2(int i, int i2, boolean z, boolean z2) {
        T1();
        int i3 = z ? 24579 : 320;
        int i4 = z2 ? 320 : 0;
        return this.s == 0 ? this.e.a(i, i2, i3, i4) : this.f.a(i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public Parcelable d1() {
        if (this.D != null) {
            return new LinearLayoutManager$d(this.D);
        }
        LinearLayoutManager$d linearLayoutManager$d = new LinearLayoutManager$d();
        if (J() <= 0) {
            linearLayoutManager$d.b();
            return linearLayoutManager$d;
        }
        T1();
        boolean z = this.v ^ this.x;
        linearLayoutManager$d.c = z;
        if (z) {
            View viewI2 = i2();
            linearLayoutManager$d.b = this.u.i() - this.u.d(viewI2);
            linearLayoutManager$d.a = h0(viewI2);
            return linearLayoutManager$d;
        }
        View viewJ2 = j2();
        linearLayoutManager$d.a = h0(viewJ2);
        linearLayoutManager$d.b = this.u.g(viewJ2) - this.u.m();
        return linearLayoutManager$d;
    }

    public final View d2() {
        return this.x ? V1() : Z1();
    }

    public final View e2() {
        return this.x ? Z1() : V1();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    public View f2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, boolean z, boolean z2) {
        int i;
        int iJ;
        int i2;
        T1();
        int iJ2 = J();
        if (z2) {
            iJ = J() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iJ2;
            iJ = 0;
            i2 = 1;
        }
        int iB = recyclerView$b0.b();
        int iM = this.u.m();
        int i3 = this.u.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iJ != i) {
            View viewI = I(iJ);
            int iH0 = h0(viewI);
            int iG = this.u.g(viewI);
            int iD = this.u.d(viewI);
            if (iH0 >= 0 && iH0 < iB) {
                if (!((RecyclerView$q) viewI.getLayoutParams()).c()) {
                    boolean z3 = iD <= iM && iG < iM;
                    boolean z4 = iG >= i3 && iD > i3;
                    if (!z3 && !z4) {
                        return viewI;
                    }
                    if (z) {
                        if (z4) {
                            view2 = viewI;
                        } else if (view == null) {
                            view = viewI;
                        }
                    } else if (z3) {
                        view2 = viewI;
                    } else if (view == null) {
                        view = viewI;
                    }
                } else if (view3 == null) {
                    view3 = viewI;
                }
            }
            iJ += i2;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void g(String str) {
        if (this.D == null) {
            super.g(str);
        }
    }

    public final int g2(int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, boolean z) {
        int i2;
        int i3 = this.u.i() - i;
        if (i3 <= 0) {
            return 0;
        }
        int i4 = -x2(-i3, recyclerView$w, recyclerView$b0);
        int i5 = i + i4;
        if (!z || (i2 = this.u.i() - i5) <= 0) {
            return i4;
        }
        this.u.r(i2);
        return i2 + i4;
    }

    public final int h2(int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, boolean z) {
        int iM;
        int iM2 = i - this.u.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i2 = -x2(iM2, recyclerView$w, recyclerView$b0);
        int i3 = i + i2;
        if (!z || (iM = i3 - this.u.m()) <= 0) {
            return i2;
        }
        this.u.r(-iM);
        return i2 - iM;
    }

    public final View i2() {
        return I(this.x ? 0 : J() - 1);
    }

    public final View j2() {
        return I(this.x ? J() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public boolean k() {
        return this.s == 0;
    }

    public int k2(RecyclerView$b0 recyclerView$b0) {
        if (recyclerView$b0.d()) {
            return this.u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public boolean l() {
        return this.s == 1;
    }

    public int l2() {
        return this.s;
    }

    public boolean m2() {
        return Z() == 1;
    }

    public boolean n2() {
        return this.z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void o(int i, int i2, RecyclerView$b0 recyclerView$b0, RecyclerView$p$c recyclerView$p$c) {
        if (this.s != 0) {
            i = i2;
        }
        if (J() == 0 || i == 0) {
            return;
        }
        T1();
        E2(i > 0 ? 1 : -1, Math.abs(i), true, recyclerView$b0);
        N1(recyclerView$b0, this.t, recyclerView$p$c);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    public void o2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, LinearLayoutManager$c linearLayoutManager$c, LinearLayoutManager$b linearLayoutManager$b) {
        int iF;
        int i;
        int iE0;
        int i2;
        int iF2;
        View viewD = linearLayoutManager$c.d(recyclerView$w);
        if (viewD == null) {
            linearLayoutManager$b.b = true;
            return;
        }
        RecyclerView$q recyclerView$q = (RecyclerView$q) viewD.getLayoutParams();
        List list = linearLayoutManager$c.l;
        boolean z = this.x;
        if (list == null) {
            if (z == (linearLayoutManager$c.f == -1)) {
                d(viewD);
            } else {
                e(viewD, 0);
            }
        } else {
            if (z == (linearLayoutManager$c.f == -1)) {
                b(viewD);
            } else {
                c(viewD, 0);
            }
        }
        A0(viewD, 0, 0);
        linearLayoutManager$b.a = this.u.e(viewD);
        if (this.s == 1) {
            if (m2()) {
                iF2 = o0() - f0();
                iE0 = iF2 - this.u.f(viewD);
            } else {
                iE0 = e0();
                iF2 = this.u.f(viewD) + iE0;
            }
            int i3 = linearLayoutManager$c.f;
            int i4 = linearLayoutManager$c.b;
            if (i3 == -1) {
                i2 = i4 - linearLayoutManager$b.a;
                iF = i4;
                i = iF2;
            } else {
                i = iF2;
                iF = linearLayoutManager$b.a + i4;
                i2 = i4;
            }
            z0(viewD, iE0, i2, i, iF);
            if (recyclerView$q.c() || recyclerView$q.b()) {
                linearLayoutManager$b.c = true;
            }
            linearLayoutManager$b.d = viewD.hasFocusable();
        }
        int iG0 = g0();
        iF = this.u.f(viewD) + iG0;
        int i5 = linearLayoutManager$c.f;
        int i6 = linearLayoutManager$c.b;
        if (i5 == -1) {
            i = i6;
            iE0 = i6 - linearLayoutManager$b.a;
        } else {
            i = linearLayoutManager$b.a + i6;
            iE0 = i6;
        }
        i2 = iG0;
        z0(viewD, iE0, i2, i, iF);
        if (recyclerView$q.c()) {
            linearLayoutManager$b.c = true;
        } else {
            linearLayoutManager$b.c = true;
        }
        linearLayoutManager$b.d = viewD.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void p(int i, RecyclerView$p$c recyclerView$p$c) {
        boolean z;
        int i2;
        LinearLayoutManager$d linearLayoutManager$d = this.D;
        if (linearLayoutManager$d == null || !linearLayoutManager$d.a()) {
            w2();
            z = this.x;
            i2 = this.A;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            LinearLayoutManager$d linearLayoutManager$d2 = this.D;
            z = linearLayoutManager$d2.c;
            i2 = linearLayoutManager$d2.a;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.G && i2 >= 0 && i2 < i; i4++) {
            recyclerView$p$c.a(i2, 0);
            i2 += i3;
        }
    }

    public final void p2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, int i, int i2) {
        if (!recyclerView$b0.g() || J() == 0 || recyclerView$b0.e() || !L1()) {
            return;
        }
        List listK = recyclerView$w.k();
        int size = listK.size();
        int iH0 = h0(I(0));
        int iE = 0;
        int iE2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView$f0 recyclerView$f0 = (RecyclerView$f0) listK.get(i3);
            if (!recyclerView$f0.w()) {
                boolean z = recyclerView$f0.n() < iH0;
                boolean z2 = this.x;
                j jVar = this.u;
                if (z != z2) {
                    iE += jVar.e(recyclerView$f0.a);
                } else {
                    iE2 += jVar.e(recyclerView$f0.a);
                }
            }
        }
        this.t.l = listK;
        if (iE > 0) {
            H2(h0(j2()), i);
            LinearLayoutManager$c linearLayoutManager$c = this.t;
            linearLayoutManager$c.h = iE;
            linearLayoutManager$c.c = 0;
            linearLayoutManager$c.a();
            U1(recyclerView$w, this.t, recyclerView$b0, false);
        }
        if (iE2 > 0) {
            F2(h0(i2()), i2);
            LinearLayoutManager$c linearLayoutManager$c2 = this.t;
            linearLayoutManager$c2.h = iE2;
            linearLayoutManager$c2.c = 0;
            linearLayoutManager$c2.a();
            U1(recyclerView$w, this.t, recyclerView$b0, false);
        }
        this.t.l = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int q(RecyclerView$b0 recyclerView$b0) {
        return O1(recyclerView$b0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int r(RecyclerView$b0 recyclerView$b0) {
        return P1(recyclerView$b0);
    }

    public final void r2(RecyclerView$w recyclerView$w, LinearLayoutManager$c linearLayoutManager$c) {
        if (!linearLayoutManager$c.a || linearLayoutManager$c.m) {
            return;
        }
        int i = linearLayoutManager$c.g;
        int i2 = linearLayoutManager$c.i;
        if (linearLayoutManager$c.f == -1) {
            t2(recyclerView$w, i, i2);
        } else {
            u2(recyclerView$w, i, i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int s(RecyclerView$b0 recyclerView$b0) {
        return Q1(recyclerView$b0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public boolean s0() {
        return true;
    }

    public final void s2(RecyclerView$w recyclerView$w, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                n1(i, recyclerView$w);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                n1(i3, recyclerView$w);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int t(RecyclerView$b0 recyclerView$b0) {
        return O1(recyclerView$b0);
    }

    public final void t2(RecyclerView$w recyclerView$w, int i, int i2) {
        int iJ = J();
        if (i < 0) {
            return;
        }
        int iH = (this.u.h() - i) + i2;
        if (this.x) {
            for (int i3 = 0; i3 < iJ; i3++) {
                View viewI = I(i3);
                if (this.u.g(viewI) < iH || this.u.q(viewI) < iH) {
                    s2(recyclerView$w, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = iJ - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            View viewI2 = I(i5);
            if (this.u.g(viewI2) < iH || this.u.q(viewI2) < iH) {
                s2(recyclerView$w, i4, i5);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int u(RecyclerView$b0 recyclerView$b0) {
        return P1(recyclerView$b0);
    }

    public final void u2(RecyclerView$w recyclerView$w, int i, int i2) {
        if (i < 0) {
            return;
        }
        int i3 = i - i2;
        int iJ = J();
        if (!this.x) {
            for (int i4 = 0; i4 < iJ; i4++) {
                View viewI = I(i4);
                if (this.u.d(viewI) > i3 || this.u.p(viewI) > i3) {
                    s2(recyclerView$w, 0, i4);
                    return;
                }
            }
            return;
        }
        int i5 = iJ - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            View viewI2 = I(i6);
            if (this.u.d(viewI2) > i3 || this.u.p(viewI2) > i3) {
                s2(recyclerView$w, i5, i6);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int v(RecyclerView$b0 recyclerView$b0) {
        return Q1(recyclerView$b0);
    }

    public boolean v2() {
        return this.u.k() == 0 && this.u.h() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int w1(int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        if (this.s == 1) {
            return 0;
        }
        return x2(i, recyclerView$w, recyclerView$b0);
    }

    public final void w2() {
        if (this.s == 1 || !m2()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public void x1(int i) {
        this.A = i;
        this.B = Integer.MIN_VALUE;
        LinearLayoutManager$d linearLayoutManager$d = this.D;
        if (linearLayoutManager$d != null) {
            linearLayoutManager$d.b();
        }
        t1();
    }

    public int x2(int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        if (J() == 0 || i == 0) {
            return 0;
        }
        T1();
        this.t.a = true;
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        E2(i2, iAbs, true, recyclerView$b0);
        LinearLayoutManager$c linearLayoutManager$c = this.t;
        int iU1 = linearLayoutManager$c.g + U1(recyclerView$w, linearLayoutManager$c, recyclerView$b0, false);
        if (iU1 < 0) {
            return 0;
        }
        if (iAbs > iU1) {
            i = i2 * iU1;
        }
        this.u.r(-i);
        this.t.k = i;
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$p
    public int y1(int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        if (this.s == 0) {
            return 0;
        }
        return x2(i, recyclerView$w, recyclerView$b0);
    }

    public void y2(int i) {
        if (i != 0 && i != 1) {
            a.a("invalid orientation:", i);
            return;
        }
        g(null);
        if (i != this.s || this.u == null) {
            j jVarB = j.b(this, i);
            this.u = jVarB;
            this.E.a = jVarB;
            this.s = i;
            t1();
        }
    }

    public void z2(boolean z) {
        g(null);
        if (z == this.w) {
            return;
        }
        this.w = z;
        t1();
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.s = 1;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new LinearLayoutManager$a();
        this.F = new LinearLayoutManager$b();
        this.G = 2;
        this.H = new int[2];
        y2(i);
        z2(z);
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public void q2(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, LinearLayoutManager$a linearLayoutManager$a, int i) {
    }
}

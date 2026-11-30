package androidx.constraintlayout.widget;

import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewGroup;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.bn3;
import defpackage.ep$a;
import defpackage.ep$b;
import defpackage.vi0;
import defpackage.vi0$b;
import defpackage.wi0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ConstraintLayout$c implements ep$b {
    public ConstraintLayout a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final /* synthetic */ ConstraintLayout h;

    public ConstraintLayout$c(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.h = constraintLayout;
        this.a = constraintLayout2;
    }

    @Override // defpackage.ep$b
    public final void a() {
        ConstraintLayout constraintLayout;
        int childCount = this.a.getChildCount();
        int i = 0;
        while (true) {
            constraintLayout = this.a;
            if (i >= childCount) {
                break;
            }
            constraintLayout.getChildAt(i);
            i++;
        }
        int size = ConstraintLayout.b(constraintLayout).size();
        if (size > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                ((c) ConstraintLayout.b(this.a).get(i2)).j(this.a);
            }
        }
    }

    @Override // defpackage.ep$b
    public final void b(vi0 vi0Var, ep$a ep_a) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int baseline;
        int iMax;
        int iMax2;
        int i;
        if (vi0Var == null) {
            return;
        }
        if (vi0Var.T() == 8 && !vi0Var.h0()) {
            ep_a.e = 0;
            ep_a.f = 0;
            ep_a.g = 0;
            return;
        }
        if (vi0Var.I() == null) {
            return;
        }
        vi0$b vi0_b = ep_a.a;
        vi0$b vi0_b2 = ep_a.b;
        int i2 = ep_a.c;
        int i3 = ep_a.d;
        int i4 = this.b + this.c;
        int i5 = this.d;
        View view = (View) vi0Var.q();
        int[] iArr = ConstraintLayout$a.a;
        int i6 = iArr[vi0_b.ordinal()];
        if (i6 == 1) {
            iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(i2, 1073741824);
        } else if (i6 == 2) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i5, -2);
        } else if (i6 == 3) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i5 + vi0Var.z(), -1);
        } else if (i6 != 4) {
            iMakeMeasureSpec = 0;
        } else {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i5, -2);
            boolean z = vi0Var.w == 1;
            int i7 = ep_a.j;
            if (i7 == ep$a.l || i7 == ep$a.m) {
                boolean z2 = view.getMeasuredHeight() == vi0Var.v();
                if (ep_a.j == ep$a.m || !z || ((z && z2) || vi0Var.l0())) {
                    iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(vi0Var.U(), 1073741824);
                }
            }
        }
        int i8 = iArr[vi0_b2.ordinal()];
        if (i8 == 1) {
            iMakeMeasureSpec2 = View$MeasureSpec.makeMeasureSpec(i3, 1073741824);
        } else if (i8 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i4, -2);
        } else if (i8 == 3) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i4 + vi0Var.S(), -1);
        } else if (i8 != 4) {
            iMakeMeasureSpec2 = 0;
        } else {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i4, -2);
            boolean z3 = vi0Var.x == 1;
            int i9 = ep_a.j;
            if (i9 == ep$a.l || i9 == ep$a.m) {
                boolean z4 = view.getMeasuredWidth() == vi0Var.U();
                if (ep_a.j == ep$a.m || !z3 || ((z3 && z4) || vi0Var.m0())) {
                    iMakeMeasureSpec2 = View$MeasureSpec.makeMeasureSpec(vi0Var.v(), 1073741824);
                }
            }
        }
        wi0 wi0Var = (wi0) vi0Var.I();
        if (wi0Var != null && bn3.b(ConstraintLayout.a(this.h), 256) && view.getMeasuredWidth() == vi0Var.U() && view.getMeasuredWidth() < wi0Var.U() && view.getMeasuredHeight() == vi0Var.v() && view.getMeasuredHeight() < wi0Var.v() && view.getBaseline() == vi0Var.n() && !vi0Var.k0() && d(vi0Var.A(), iMakeMeasureSpec, vi0Var.U()) && d(vi0Var.B(), iMakeMeasureSpec2, vi0Var.v())) {
            ep_a.e = vi0Var.U();
            ep_a.f = vi0Var.v();
            ep_a.g = vi0Var.n();
            return;
        }
        vi0$b vi0_b3 = vi0$b.MATCH_CONSTRAINT;
        boolean z5 = vi0_b == vi0_b3;
        boolean z6 = vi0_b2 == vi0_b3;
        vi0$b vi0_b4 = vi0$b.MATCH_PARENT;
        boolean z7 = vi0_b2 == vi0_b4 || vi0_b2 == vi0$b.FIXED;
        boolean z8 = vi0_b == vi0_b4 || vi0_b == vi0$b.FIXED;
        boolean z9 = z5 && vi0Var.d0 > BitmapDescriptorFactory.HUE_RED;
        boolean z10 = z6 && vi0Var.d0 > BitmapDescriptorFactory.HUE_RED;
        if (view == null) {
            return;
        }
        ConstraintLayout$b constraintLayout$b = (ConstraintLayout$b) view.getLayoutParams();
        int i10 = ep_a.j;
        if (i10 != ep$a.l && i10 != ep$a.m && z5 && vi0Var.w == 0 && z6 && vi0Var.x == 0) {
            i = -1;
            iMax2 = 0;
            baseline = 0;
            iMax = 0;
        } else {
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            vi0Var.R0(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            baseline = view.getBaseline();
            int i11 = vi0Var.z;
            iMax = i11 > 0 ? Math.max(i11, measuredWidth) : measuredWidth;
            int i12 = vi0Var.A;
            if (i12 > 0) {
                iMax = Math.min(i12, iMax);
            }
            int i13 = vi0Var.C;
            iMax2 = i13 > 0 ? Math.max(i13, measuredHeight) : measuredHeight;
            boolean z11 = z8;
            int i14 = vi0Var.D;
            if (i14 > 0) {
                iMax2 = Math.min(i14, iMax2);
            }
            if (!bn3.b(ConstraintLayout.a(this.h), 1)) {
                if (z9 && z7) {
                    iMax = (int) ((iMax2 * vi0Var.d0) + 0.5f);
                } else if (z10 && z11) {
                    iMax2 = (int) ((iMax / vi0Var.d0) + 0.5f);
                }
            }
            if (measuredWidth != iMax || measuredHeight != iMax2) {
                if (measuredWidth != iMax) {
                    iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                }
                if (measuredHeight != iMax2) {
                    iMakeMeasureSpec2 = View$MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                vi0Var.R0(iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax = view.getMeasuredWidth();
                iMax2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
            }
            i = -1;
        }
        boolean z12 = baseline != i;
        ep_a.i = (iMax == ep_a.c && iMax2 == ep_a.d) ? false : true;
        if (constraintLayout$b.g0) {
            z12 = true;
        }
        if (z12 && baseline != -1 && vi0Var.n() != baseline) {
            ep_a.i = true;
        }
        ep_a.e = iMax;
        ep_a.f = iMax2;
        ep_a.h = z12;
        ep_a.g = baseline;
    }

    public void c(int i, int i2, int i3, int i4, int i5, int i6) {
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = i;
        this.g = i2;
    }

    public final boolean d(int i, int i2, int i3) {
        if (i == i2) {
            return true;
        }
        int mode = View$MeasureSpec.getMode(i);
        View$MeasureSpec.getSize(i);
        int mode2 = View$MeasureSpec.getMode(i2);
        int size = View$MeasureSpec.getSize(i2);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
        }
        return false;
    }
}

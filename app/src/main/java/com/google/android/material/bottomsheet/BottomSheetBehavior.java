package com.google.android.material.bottomsheet;

import android.R$attr;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import com.huawei.agconnect.exception.AGCServerException;
import defpackage.ab5$a;
import defpackage.ch5;
import defpackage.h24;
import defpackage.i04;
import defpackage.m24;
import defpackage.o24;
import defpackage.og4;
import defpackage.s04;
import defpackage.ss2;
import defpackage.ts2;
import defpackage.vk0;
import defpackage.xm5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BottomSheetBehavior<V extends View> extends vk0 {
    public static final int X = m24.e;
    public boolean A;
    public final BottomSheetBehavior$e B;
    public ValueAnimator C;
    public int D;
    public int E;
    public int F;
    public float G;
    public int H;
    public float I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public float O;
    public int P;
    public int Q;
    public int R;
    public WeakReference S;
    public WeakReference T;
    public final ArrayList U;
    public final SparseIntArray V;
    public final ab5$a W;
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public int e;
    public int f;
    public boolean g;
    public int h;
    public int i;
    public ts2 j;
    public ColorStateList k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public int x;
    public boolean y;
    public og4 z;

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.a = 0;
        this.b = true;
        this.c = false;
        this.l = -1;
        this.m = -1;
        this.B = new BottomSheetBehavior$e(this, null);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = 4;
        this.N = 4;
        this.O = 0.1f;
        this.U = new ArrayList();
        this.V = new SparseIntArray();
        this.W = new BottomSheetBehavior$c(this);
        this.i = context.getResources().getDimensionPixelSize(s04.m);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o24.n);
        if (typedArrayObtainStyledAttributes.hasValue(o24.r)) {
            this.k = ss2.b(context, typedArrayObtainStyledAttributes, o24.r);
        }
        if (typedArrayObtainStyledAttributes.hasValue(o24.J)) {
            this.z = og4.b(context, attributeSet, i04.d, X).m();
        }
        i(context);
        j();
        this.I = typedArrayObtainStyledAttributes.getDimension(o24.q, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(o24.o)) {
            y(typedArrayObtainStyledAttributes.getDimensionPixelSize(o24.o, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(o24.p)) {
            x(typedArrayObtainStyledAttributes.getDimensionPixelSize(o24.p, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(o24.x);
        if (typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) {
            z(typedArrayObtainStyledAttributes.getDimensionPixelSize(o24.x, -1));
        } else {
            z(i);
        }
        w(typedArrayObtainStyledAttributes.getBoolean(o24.w, false));
        u(typedArrayObtainStyledAttributes.getBoolean(o24.B, false));
        t(typedArrayObtainStyledAttributes.getBoolean(o24.u, true));
        D(typedArrayObtainStyledAttributes.getBoolean(o24.A, false));
        r(typedArrayObtainStyledAttributes.getBoolean(o24.s, true));
        B(typedArrayObtainStyledAttributes.getInt(o24.y, 0));
        v(typedArrayObtainStyledAttributes.getFloat(o24.v, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(o24.t);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            s(typedArrayObtainStyledAttributes.getDimensionPixelOffset(o24.t, 0));
        } else {
            s(typedValuePeekValue2.data);
        }
        C(typedArrayObtainStyledAttributes.getInt(o24.z, AGCServerException.UNKNOW_EXCEPTION));
        this.p = typedArrayObtainStyledAttributes.getBoolean(o24.F, false);
        this.q = typedArrayObtainStyledAttributes.getBoolean(o24.G, false);
        this.r = typedArrayObtainStyledAttributes.getBoolean(o24.H, false);
        this.s = typedArrayObtainStyledAttributes.getBoolean(o24.I, true);
        this.t = typedArrayObtainStyledAttributes.getBoolean(o24.C, false);
        this.u = typedArrayObtainStyledAttributes.getBoolean(o24.D, false);
        this.v = typedArrayObtainStyledAttributes.getBoolean(o24.E, false);
        this.y = typedArrayObtainStyledAttributes.getBoolean(o24.K, true);
        typedArrayObtainStyledAttributes.recycle();
        this.d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static /* synthetic */ void a(BottomSheetBehavior bottomSheetBehavior, View view, int i, boolean z) {
        bottomSheetBehavior.G(view, i, z);
    }

    public static /* synthetic */ ts2 b(BottomSheetBehavior bottomSheetBehavior) {
        return bottomSheetBehavior.j;
    }

    public final void A(int i, boolean z) {
        boolean z2 = this.g;
        if (i == -1) {
            if (z2) {
                return;
            } else {
                this.g = true;
            }
        } else {
            if (!z2 && this.f == i) {
                return;
            }
            this.g = false;
            this.f = Math.max(0, i);
        }
        L(z);
    }

    public void B(int i) {
        this.a = i;
    }

    public void C(int i) {
        this.e = i;
    }

    public void D(boolean z) {
        this.K = z;
    }

    public void E(int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!this.J && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i2 = (i == 6 && this.b && l(i) <= this.E) ? 3 : i;
        WeakReference weakReference = this.S;
        if (weakReference == null || weakReference.get() == null) {
            F(i);
        } else {
            View view = (View) this.S.get();
            q(view, new BottomSheetBehavior$a(this, view, i2));
        }
    }

    public void F(int i) {
        if (this.M == i) {
            return;
        }
        this.M = i;
        if (i == 4 || i == 3 || i == 6 || (this.J && i == 5)) {
            this.N = i;
        }
        WeakReference weakReference = this.S;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            K(true);
        } else if (i == 6 || i == 5 || i == 4) {
            K(false);
        }
        J(i, true);
        if (this.U.size() <= 0) {
            H();
        } else {
            ch5.a(this.U.get(0));
            throw null;
        }
    }

    public final void G(View view, int i, boolean z) {
        l(i);
        F(i);
    }

    public final void H() {
        WeakReference weakReference = this.S;
        if (weakReference != null) {
            I((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.T;
        if (weakReference2 != null) {
            I((View) weakReference2.get(), 1);
        }
    }

    public final void I(View view, int i) {
        if (view == null) {
            return;
        }
        g(view, i);
        if (!this.b && this.M != 6) {
            this.V.put(i, c(view, h24.a, 6));
        }
        if (this.J && n() && this.M != 5) {
            p(view, f2$a.y, 5);
        }
        int i2 = this.M;
        if (i2 == 3) {
            p(view, f2$a.x, this.b ? 4 : 6);
            return;
        }
        if (i2 == 4) {
            p(view, f2$a.w, this.b ? 3 : 6);
        } else {
            if (i2 != 6) {
                return;
            }
            p(view, f2$a.x, 4);
            p(view, f2$a.w, 3);
        }
    }

    public final void J(int i, boolean z) {
        boolean zM;
        ValueAnimator valueAnimator;
        if (i == 2 || this.A == (zM = m()) || this.j == null) {
            return;
        }
        this.A = zM;
        if (!z || (valueAnimator = this.C) == null) {
            ValueAnimator valueAnimator2 = this.C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.C.cancel();
            }
            this.j.P(this.A ? 0.0f : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.C.reverse();
            return;
        }
        float f = zM ? 0.0f : 1.0f;
        this.C.setFloatValues(1.0f - f, f);
        this.C.start();
    }

    public final void K(boolean z) {
        WeakReference weakReference = this.S;
        if (weakReference == null) {
            return;
        }
        ((View) weakReference.get()).getParent();
    }

    public final void L(boolean z) {
        View view;
        if (this.S != null) {
            d();
            if (this.M != 4 || (view = (View) this.S.get()) == null) {
                return;
            }
            if (z) {
                E(4);
            } else {
                view.requestLayout();
            }
        }
    }

    public final int c(View view, int i, int i2) {
        return va5.c(view, view.getResources().getString(i), h(i2));
    }

    public final void d() {
        int iF = f();
        boolean z = this.b;
        int i = this.R;
        if (z) {
            this.H = Math.max(i - iF, this.E);
        } else {
            this.H = i - iF;
        }
    }

    public final void e() {
        this.F = (int) (this.R * (1.0f - this.G));
    }

    public final int f() {
        int iMin;
        int i;
        int i2;
        if (this.g) {
            iMin = Math.min(Math.max(this.h, this.R - ((this.Q * 9) / 16)), this.P);
            i = this.w;
        } else {
            if (!this.o && !this.p && (i2 = this.n) > 0) {
                return Math.max(this.f, i2 + this.i);
            }
            iMin = this.f;
            i = this.w;
        }
        return iMin + i;
    }

    public final void g(View view, int i) {
        if (view == null) {
            return;
        }
        va5.X(view, 524288);
        va5.X(view, 262144);
        va5.X(view, 1048576);
        int i2 = this.V.get(i, -1);
        if (i2 != -1) {
            va5.X(view, i2);
            this.V.delete(i);
        }
    }

    public final i2 h(int i) {
        return new BottomSheetBehavior$d(this, i);
    }

    public final void i(Context context) {
        if (this.z == null) {
            return;
        }
        ts2 ts2Var = new ts2(this.z);
        this.j = ts2Var;
        ts2Var.E(context);
        ColorStateList colorStateList = this.k;
        if (colorStateList != null) {
            this.j.O(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.colorBackground, typedValue, true);
        this.j.setTint(typedValue.data);
    }

    public final void j() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.C.addUpdateListener(new BottomSheetBehavior$b(this));
    }

    public int k() {
        if (this.b) {
            return this.E;
        }
        return Math.max(this.D, this.s ? 0 : this.x);
    }

    public final int l(int i) {
        if (i == 3) {
            return k();
        }
        if (i == 4) {
            return this.H;
        }
        if (i == 5) {
            return this.R;
        }
        if (i == 6) {
            return this.F;
        }
        a.a("Invalid state to get top offset: ", i);
        return 0;
    }

    public final boolean m() {
        if (this.M == 3) {
            return this.y || k() == 0;
        }
        return false;
    }

    public boolean n() {
        return true;
    }

    public final boolean o(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && va5.N(view);
    }

    public final void p(View view, f2$a f2_a, int i) {
        va5.Z(view, f2_a, (CharSequence) null, h(i));
    }

    public final void q(View view, Runnable runnable) {
        if (o(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    public void r(boolean z) {
        this.L = z;
    }

    public void s(int i) {
        if (i < 0) {
            xm5.a("offset must be greater than or equal to 0");
        } else {
            this.D = i;
            J(this.M, true);
        }
    }

    public void t(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        if (this.S != null) {
            d();
        }
        F((this.b && this.M == 6) ? 3 : this.M);
        J(this.M, true);
        H();
    }

    public void u(boolean z) {
        this.o = z;
    }

    public void v(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            xm5.a("ratio must be a float value between 0 and 1");
            return;
        }
        this.G = f;
        if (this.S != null) {
            e();
        }
    }

    public void w(boolean z) {
        if (this.J != z) {
            this.J = z;
            if (!z && this.M == 5) {
                E(4);
            }
            H();
        }
    }

    public void x(int i) {
        this.m = i;
    }

    public void y(int i) {
        this.l = i;
    }

    public void z(int i) {
        A(i, false);
    }

    public BottomSheetBehavior() {
        this.a = 0;
        this.b = true;
        this.c = false;
        this.l = -1;
        this.m = -1;
        this.B = new BottomSheetBehavior$e(this, null);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = 4;
        this.N = 4;
        this.O = 0.1f;
        this.U = new ArrayList();
        this.V = new SparseIntArray();
        this.W = new BottomSheetBehavior$c(this);
    }
}

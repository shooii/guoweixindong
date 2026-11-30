package com.google.android.material.sidesheet;

import android.R$attr;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import defpackage.ab5;
import defpackage.ab5$a;
import defpackage.ch5;
import defpackage.h24;
import defpackage.lh4;
import defpackage.m24;
import defpackage.m84;
import defpackage.mh4;
import defpackage.o24;
import defpackage.og4;
import defpackage.ss2;
import defpackage.ts2;
import defpackage.vk0;
import defpackage.yg4;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SideSheetBehavior<V extends View> extends vk0 {
    public static final int s = h24.i;
    public static final int t = m24.g;
    public yg4 a;
    public float b;
    public ts2 c;
    public ColorStateList d;
    public og4 e;
    public final SideSheetBehavior$b f;
    public float g;
    public boolean h;
    public int i;
    public int j;
    public float k;
    public int l;
    public int m;
    public WeakReference n;
    public WeakReference o;
    public int p;
    public final Set q;
    public final ab5$a r;

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = new SideSheetBehavior$b(this);
        this.h = true;
        this.i = 5;
        this.j = 5;
        this.k = 0.1f;
        this.p = -1;
        this.q = new LinkedHashSet();
        this.r = new SideSheetBehavior$a(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o24.j1);
        if (typedArrayObtainStyledAttributes.hasValue(o24.l1)) {
            this.d = ss2.b(context, typedArrayObtainStyledAttributes, o24.l1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(o24.o1)) {
            this.e = og4.b(context, attributeSet, 0, t).m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(o24.n1)) {
            r(typedArrayObtainStyledAttributes.getResourceId(o24.n1, -1));
        }
        h(context);
        this.g = typedArrayObtainStyledAttributes.getDimension(o24.k1, -1.0f);
        s(typedArrayObtainStyledAttributes.getBoolean(o24.m1, true));
        typedArrayObtainStyledAttributes.recycle();
        t(j());
        this.b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static /* synthetic */ boolean a(SideSheetBehavior sideSheetBehavior, int i, View view, i2$a i2_a) {
        sideSheetBehavior.u(i);
        return true;
    }

    public static /* synthetic */ void b(SideSheetBehavior sideSheetBehavior, int i) {
        View view = (View) sideSheetBehavior.n.get();
        if (view != null) {
            sideSheetBehavior.w(view, i, false);
        }
    }

    public static /* synthetic */ int c(SideSheetBehavior sideSheetBehavior) {
        return sideSheetBehavior.i;
    }

    public static /* synthetic */ WeakReference d(SideSheetBehavior sideSheetBehavior) {
        return sideSheetBehavior.n;
    }

    public static /* synthetic */ ab5 e(SideSheetBehavior sideSheetBehavior) {
        sideSheetBehavior.getClass();
        return null;
    }

    private i2 g(int i) {
        return new lh4(this, i);
    }

    private void h(Context context) {
        if (this.e == null) {
            return;
        }
        ts2 ts2Var = new ts2(this.e);
        this.c = ts2Var;
        ts2Var.E(context);
        ColorStateList colorStateList = this.d;
        if (colorStateList != null) {
            this.c.O(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.colorBackground, typedValue, true);
        this.c.setTint(typedValue.data);
    }

    private void p(View view, f2$a f2_a, int i) {
        va5.Z(view, f2_a, (CharSequence) null, g(i));
    }

    private void q(View view, Runnable runnable) {
        if (o(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void w(View view, int i, boolean z) {
        if (!this.a.d(view, i, z)) {
            v(i);
        } else {
            v(2);
            this.f.b(i);
        }
    }

    private void x() {
        View view;
        WeakReference weakReference = this.n;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        va5.X(view, 262144);
        va5.X(view, 1048576);
        if (this.i != 5) {
            p(view, f2$a.y, 5);
        }
        if (this.i != 3) {
            p(view, f2$a.w, 3);
        }
    }

    public final void f() {
        WeakReference weakReference = this.o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.o = null;
    }

    public int i() {
        return this.l;
    }

    public final int j() {
        return 0;
    }

    public int k() {
        return this.a.a();
    }

    public int l(int i) {
        if (i == 3) {
            return k();
        }
        if (i == 5) {
            return this.a.b();
        }
        a.a("Invalid state to get outward edge offset: ", i);
        return 0;
    }

    public int m() {
        return this.m;
    }

    public ab5 n() {
        return null;
    }

    public final boolean o(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && va5.N(view);
    }

    public void r(int i) {
        this.p = i;
        f();
        WeakReference weakReference = this.n;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i == -1 || !va5.O(view)) {
                return;
            }
            view.requestLayout();
        }
    }

    public void s(boolean z) {
        this.h = z;
    }

    public final void t(int i) {
        yg4 yg4Var = this.a;
        if (yg4Var == null || yg4Var.c() != i) {
            if (i == 0) {
                this.a = new m84(this);
            } else {
                ym5.a("Invalid sheet edge position value: ", i, ". Must be 0");
            }
        }
    }

    public void u(int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        WeakReference weakReference = this.n;
        if (weakReference == null || weakReference.get() == null) {
            v(i);
        } else {
            q((View) this.n.get(), new mh4(this, i));
        }
    }

    public void v(int i) {
        View view;
        if (this.i == i) {
            return;
        }
        this.i = i;
        if (i == 3 || i == 5) {
            this.j = i;
        }
        WeakReference weakReference = this.n;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        y(view);
        Iterator it = this.q.iterator();
        if (it.hasNext()) {
            ch5.a(it.next());
            throw null;
        }
        x();
    }

    public final void y(View view) {
        int i = this.i == 5 ? 4 : 0;
        if (view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    public SideSheetBehavior() {
        this.f = new SideSheetBehavior$b(this);
        this.h = true;
        this.i = 5;
        this.j = 5;
        this.k = 0.1f;
        this.p = -1;
        this.q = new LinkedHashSet();
        this.r = new SideSheetBehavior$a(this);
    }
}

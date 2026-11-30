package androidx.recyclerview.widget;

import android.R$attr;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.d61;
import defpackage.e44;
import defpackage.f44;
import defpackage.g44;
import defpackage.h04;
import defpackage.hw3;
import defpackage.ik5;
import defpackage.jm0;
import defpackage.pv3;
import defpackage.r04;
import defpackage.s13;
import defpackage.va5;
import defpackage.y1;
import defpackage.y15;
import defpackage.y24;
import defpackage.y33;
import defpackage.za5;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView extends ViewGroup {
    public static final int[] D0 = {R$attr.nestedScrollingEnabled};
    public static final float E0 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final boolean F0 = false;
    public static final boolean G0 = true;
    public static final boolean H0 = true;
    public static final boolean I0 = true;
    public static final boolean J0 = false;
    public static final boolean K0 = false;
    public static final Class[] L0;
    public static final Interpolator M0;
    public static final RecyclerView$c0 N0;
    public int A;
    public int A0;
    public boolean B;
    public int B0;
    public final AccessibilityManager C;
    public final q$b C0;
    public List D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public RecyclerView$l I;
    public EdgeEffect J;
    public EdgeEffect K;
    public EdgeEffect L;
    public EdgeEffect M;
    public RecyclerView$m N;
    public int O;
    public int P;
    public VelocityTracker Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public RecyclerView$s W;
    public final float a;
    public final RecyclerView$y b;
    public final RecyclerView$w c;
    public final int c0;
    public RecyclerView$z d;
    public final int d0;
    public a e;
    public float e0;
    public b f;
    public float f0;
    public final q g;
    public boolean g0;
    public boolean h;
    public final RecyclerView$e0 h0;
    public final Runnable i;
    public f i0;
    public final Rect j;
    public f$b j0;
    public final Rect k;
    public final RecyclerView$b0 k0;
    public final RectF l;
    public RecyclerView$u l0;
    public RecyclerView$h m;
    public List m0;
    public RecyclerView$p n;
    public boolean n0;
    public final List o;
    public boolean o0;
    public final ArrayList p;
    public RecyclerView$m$a p0;
    public final ArrayList q;
    public boolean q0;
    public RecyclerView$t r;
    public l r0;
    public boolean s;
    public final int[] s0;
    public boolean t;
    public y33 t0;
    public boolean u;
    public final int[] u0;
    public boolean v;
    public final int[] v0;
    public int w;
    public final int[] w0;
    public boolean x;
    public final List x0;
    public boolean y;
    public Runnable y0;
    public boolean z;
    public boolean z0;

    static {
        Class cls = Integer.TYPE;
        L0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        M0 = new RecyclerView$c();
        N0 = new RecyclerView$c0();
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new RecyclerView$y(this);
        this.c = new RecyclerView$w(this);
        this.g = new q();
        this.i = new RecyclerView$a(this);
        this.j = new Rect();
        this.k = new Rect();
        this.l = new RectF();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.w = 0;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = 0;
        this.I = N0;
        this.N = new c();
        this.O = 0;
        this.P = -1;
        this.e0 = Float.MIN_VALUE;
        this.f0 = Float.MIN_VALUE;
        this.g0 = true;
        this.h0 = new RecyclerView$e0(this);
        this.j0 = I0 ? new f$b() : null;
        this.k0 = new RecyclerView$b0();
        this.n0 = false;
        this.o0 = false;
        this.p0 = new RecyclerView$n(this);
        this.q0 = false;
        this.s0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new int[2];
        this.w0 = new int[2];
        this.x0 = new ArrayList();
        this.y0 = new RecyclerView$b(this);
        this.A0 = 0;
        this.B0 = 0;
        this.C0 = new RecyclerView$d(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.V = viewConfiguration.getScaledTouchSlop();
        this.e0 = za5.e(viewConfiguration, context);
        this.f0 = za5.h(viewConfiguration, context);
        this.c0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.d0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.N.v(this.p0);
        s0();
        u0();
        t0();
        if (va5.v(this) == 0) {
            va5.l0(this, 1);
        }
        this.C = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new l(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y24.a, i, 0);
        va5.b0(this, context, y24.a, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(y24.j);
        if (typedArrayObtainStyledAttributes.getInt(y24.d, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.h = typedArrayObtainStyledAttributes.getBoolean(y24.c, true);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(y24.e, false);
        this.u = z;
        if (z) {
            v0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(y24.h), typedArrayObtainStyledAttributes.getDrawable(y24.i), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(y24.f), typedArrayObtainStyledAttributes.getDrawable(y24.g));
        }
        typedArrayObtainStyledAttributes.recycle();
        y(context, string, attributeSet, i, 0);
        int[] iArr = D0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        va5.b0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i, 0);
        boolean z2 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z2);
        pv3.d(this, true);
    }

    public static RecyclerView Y(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewY = Y(viewGroup.getChildAt(i));
            if (recyclerViewY != null) {
                return recyclerViewY;
            }
        }
        return null;
    }

    public static /* synthetic */ void b(RecyclerView recyclerView, View view, int i, ViewGroup$LayoutParams viewGroup$LayoutParams) {
        recyclerView.attachViewToParent(view, i, viewGroup$LayoutParams);
    }

    public static /* synthetic */ void c(RecyclerView recyclerView, int i) {
        recyclerView.detachViewFromParent(i);
    }

    public static /* synthetic */ boolean d(RecyclerView recyclerView) {
        return recyclerView.awakenScrollBars();
    }

    public static /* synthetic */ void e(RecyclerView recyclerView, int i, int i2) {
        recyclerView.setMeasuredDimension(i, i2);
    }

    private y33 getScrollingChildHelper() {
        y33 y33Var = this.t0;
        if (y33Var != null) {
            return y33Var;
        }
        y33 y33Var2 = new y33(this);
        this.t0 = y33Var2;
        return y33Var2;
    }

    public static RecyclerView$f0 j0(View view) {
        if (view == null) {
            return null;
        }
        return ((RecyclerView$q) view.getLayoutParams()).a;
    }

    public static void k0(View view, Rect rect) {
        RecyclerView$q recyclerView$q = (RecyclerView$q) view.getLayoutParams();
        Rect rect2 = recyclerView$q.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup$MarginLayoutParams) recyclerView$q).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup$MarginLayoutParams) recyclerView$q).topMargin, view.getRight() + rect2.right + ((ViewGroup$MarginLayoutParams) recyclerView$q).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup$MarginLayoutParams) recyclerView$q).bottomMargin);
    }

    public static void r(RecyclerView$f0 recyclerView$f0) {
        WeakReference weakReference = recyclerView$f0.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == recyclerView$f0.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            recyclerView$f0.b = null;
        }
    }

    public final boolean A(int i, int i2) {
        X(this.s0);
        int[] iArr = this.s0;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    public void A0(int i) {
        if (this.n == null) {
            return;
        }
        setScrollState(2);
        this.n.x1(i);
        awakenScrollBars();
    }

    public final boolean A1(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect == null || d61.b(edgeEffect) == BitmapDescriptorFactory.HUE_RED || canScrollHorizontally(-1)) {
            z = false;
        } else {
            d61.d(this.J, BitmapDescriptorFactory.HUE_RED, 1.0f - (motionEvent.getY() / getHeight()));
            z = true;
        }
        EdgeEffect edgeEffect2 = this.L;
        if (edgeEffect2 != null && d61.b(edgeEffect2) != BitmapDescriptorFactory.HUE_RED && !canScrollHorizontally(1)) {
            d61.d(this.L, BitmapDescriptorFactory.HUE_RED, motionEvent.getY() / getHeight());
            z = true;
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null && d61.b(edgeEffect3) != BitmapDescriptorFactory.HUE_RED && !canScrollVertically(-1)) {
            d61.d(this.K, BitmapDescriptorFactory.HUE_RED, motionEvent.getX() / getWidth());
            z = true;
        }
        EdgeEffect edgeEffect4 = this.M;
        if (edgeEffect4 == null || d61.b(edgeEffect4) == BitmapDescriptorFactory.HUE_RED || canScrollVertically(1)) {
            return z;
        }
        d61.d(this.M, BitmapDescriptorFactory.HUE_RED, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public void B(View view) {
        RecyclerView$f0 recyclerView$f0J0 = j0(view);
        J0(view);
        RecyclerView$h recyclerView$h = this.m;
        if (recyclerView$h != null && recyclerView$f0J0 != null) {
            recyclerView$h.t(recyclerView$f0J0);
        }
        List list = this.D;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((RecyclerView$r) this.D.get(size)).b(view);
            }
        }
    }

    public void B0() {
        int iJ = this.f.j();
        for (int i = 0; i < iJ; i++) {
            ((RecyclerView$q) this.f.i(i).getLayoutParams()).c = true;
        }
        this.c.s();
    }

    public void B1(boolean z) {
        int i = this.w;
        if (i < 1) {
            this.w = 1;
            i = 1;
        }
        if (!z && !this.y) {
            this.x = false;
        }
        if (i == 1) {
            if (z && this.x && !this.y && this.n != null && this.m != null) {
                E();
            }
            if (!this.y) {
                this.x = false;
            }
        }
        this.w--;
    }

    public void C(View view) {
        RecyclerView$f0 recyclerView$f0J0 = j0(view);
        K0(view);
        RecyclerView$h recyclerView$h = this.m;
        if (recyclerView$h != null && recyclerView$f0J0 != null) {
            recyclerView$h.u(recyclerView$f0J0);
        }
        List list = this.D;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((RecyclerView$r) this.D.get(size)).a(view);
            }
        }
    }

    public void C0() {
        int iJ = this.f.j();
        for (int i = 0; i < iJ; i++) {
            RecyclerView$f0 recyclerView$f0J0 = j0(this.f.i(i));
            if (recyclerView$f0J0 != null && !recyclerView$f0J0.K()) {
                recyclerView$f0J0.b(6);
            }
        }
        B0();
        this.c.t();
    }

    public void C1(int i) {
        getScrollingChildHelper().r(i);
    }

    public final void D() {
        int i = this.A;
        this.A = 0;
        if (i == 0 || !x0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        y1.b(accessibilityEventObtain, i);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    public final void D0(int i, int i2, MotionEvent motionEvent, int i3) {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.y) {
            return;
        }
        int[] iArr = this.w0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zK = recyclerView$p.k();
        boolean zL = this.n.l();
        int i4 = zL ? (zK ? 1 : 0) | 2 : zK ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iZ0 = i - Z0(i, height);
        int iA1 = i2 - a1(i2, width);
        z1(i4, i3);
        if (I(zK ? iZ0 : 0, zL ? iA1 : 0, this.w0, this.u0, i3)) {
            int[] iArr2 = this.w0;
            iZ0 -= iArr2[0];
            iA1 -= iArr2[1];
        }
        m1(zK ? iZ0 : 0, zL ? iA1 : 0, motionEvent, i3);
        f fVar = this.i0;
        if (fVar != null && (iZ0 != 0 || iA1 != 0)) {
            fVar.f(this, iZ0, iA1);
        }
        C1(i3);
    }

    public void D1() {
        setScrollState(0);
        E1();
    }

    public void E() {
        if (this.m == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.n == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.k0.j = false;
        boolean z = this.z0 && !(this.A0 == getWidth() && this.B0 == getHeight());
        this.A0 = 0;
        this.B0 = 0;
        this.z0 = false;
        if (this.k0.e == 1) {
            F();
            this.n.z1(this);
            G();
        } else if (this.e.q() || z || this.n.o0() != getWidth() || this.n.W() != getHeight()) {
            this.n.z1(this);
            G();
        } else {
            this.n.z1(this);
        }
        H();
    }

    public void E0(int i) {
        int iG = this.f.g();
        for (int i2 = 0; i2 < iG; i2++) {
            this.f.f(i2).offsetLeftAndRight(i);
        }
    }

    public final void E1() {
        this.h0.f();
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null) {
            recyclerView$p.K1();
        }
    }

    public final void F() {
        this.k0.a(1);
        T(this.k0);
        this.k0.j = false;
        y1();
        this.g.f();
        L0();
        T0();
        k1();
        RecyclerView$b0 recyclerView$b0 = this.k0;
        recyclerView$b0.i = recyclerView$b0.k && this.o0;
        this.o0 = false;
        this.n0 = false;
        recyclerView$b0.h = recyclerView$b0.l;
        recyclerView$b0.f = this.m.g();
        X(this.s0);
        if (this.k0.k) {
            int iG = this.f.g();
            for (int i = 0; i < iG; i++) {
                RecyclerView$f0 recyclerView$f0J0 = j0(this.f.f(i));
                if (!recyclerView$f0J0.K() && (!recyclerView$f0J0.u() || this.m.k())) {
                    this.g.e(recyclerView$f0J0, this.N.t(this.k0, recyclerView$f0J0, RecyclerView$m.e(recyclerView$f0J0), recyclerView$f0J0.p()));
                    if (this.k0.i && recyclerView$f0J0.z() && !recyclerView$f0J0.w() && !recyclerView$f0J0.K() && !recyclerView$f0J0.u()) {
                        this.g.c(f0(recyclerView$f0J0), recyclerView$f0J0);
                    }
                }
            }
        }
        if (this.k0.l) {
            l1();
            RecyclerView$b0 recyclerView$b1 = this.k0;
            boolean z = recyclerView$b1.g;
            recyclerView$b1.g = false;
            this.n.X0(this.c, recyclerView$b1);
            this.k0.g = z;
            for (int i2 = 0; i2 < this.f.g(); i2++) {
                RecyclerView$f0 recyclerView$f0J1 = j0(this.f.f(i2));
                if (!recyclerView$f0J1.K() && !this.g.i(recyclerView$f0J1)) {
                    int iE = RecyclerView$m.e(recyclerView$f0J1);
                    boolean zQ = recyclerView$f0J1.q(8192);
                    if (!zQ) {
                        iE |= 4096;
                    }
                    RecyclerView$m$b recyclerView$m$bT = this.N.t(this.k0, recyclerView$f0J1, iE, recyclerView$f0J1.p());
                    if (zQ) {
                        W0(recyclerView$f0J1, recyclerView$m$bT);
                    } else {
                        this.g.a(recyclerView$f0J1, recyclerView$m$bT);
                    }
                }
            }
            s();
        } else {
            s();
        }
        M0();
        B1(false);
        this.k0.e = 2;
    }

    public void F0(int i) {
        int iG = this.f.g();
        for (int i2 = 0; i2 < iG; i2++) {
            this.f.f(i2).offsetTopAndBottom(i);
        }
    }

    public void F1(int i, int i2, Object obj) {
        int i3;
        int iJ = this.f.j();
        int i4 = i + i2;
        for (int i5 = 0; i5 < iJ; i5++) {
            View viewI = this.f.i(i5);
            RecyclerView$f0 recyclerView$f0J0 = j0(viewI);
            if (recyclerView$f0J0 != null && !recyclerView$f0J0.K() && (i3 = recyclerView$f0J0.c) >= i && i3 < i4) {
                recyclerView$f0J0.b(2);
                recyclerView$f0J0.a(obj);
                ((RecyclerView$q) viewI.getLayoutParams()).c = true;
            }
        }
        this.c.R(i, i2);
    }

    public final void G() {
        y1();
        L0();
        this.k0.a(6);
        this.e.j();
        this.k0.f = this.m.g();
        this.k0.d = 0;
        if (this.d != null && this.m.d()) {
            Parcelable parcelable = this.d.c;
            if (parcelable != null) {
                this.n.c1(parcelable);
            }
            this.d = null;
        }
        RecyclerView$b0 recyclerView$b0 = this.k0;
        recyclerView$b0.h = false;
        this.n.X0(this.c, recyclerView$b0);
        RecyclerView$b0 recyclerView$b1 = this.k0;
        recyclerView$b1.g = false;
        recyclerView$b1.k = recyclerView$b1.k && this.N != null;
        recyclerView$b1.e = 4;
        M0();
        B1(false);
    }

    public void G0(int i, int i2) {
        int iJ = this.f.j();
        for (int i3 = 0; i3 < iJ; i3++) {
            RecyclerView$f0 recyclerView$f0J0 = j0(this.f.i(i3));
            if (recyclerView$f0J0 != null && !recyclerView$f0J0.K() && recyclerView$f0J0.c >= i) {
                recyclerView$f0J0.B(i2, false);
                this.k0.g = true;
            }
        }
        this.c.v(i, i2);
        requestLayout();
    }

    public final void H() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        this.k0.a(4);
        y1();
        L0();
        RecyclerView$b0 recyclerView$b0 = this.k0;
        recyclerView$b0.e = 1;
        if (recyclerView$b0.k) {
            int iG = this.f.g() - 1;
            while (iG >= 0) {
                RecyclerView$f0 recyclerView$f0J0 = j0(this.f.f(iG));
                if (recyclerView$f0J0.K()) {
                    recyclerView2 = this;
                } else {
                    long jF0 = this.f0(recyclerView$f0J0);
                    RecyclerView$m$b recyclerView$m$bS = this.N.s(this.k0, recyclerView$f0J0);
                    RecyclerView$f0 recyclerView$f0G = this.g.g(jF0);
                    if (recyclerView$f0G == null || recyclerView$f0G.K()) {
                        recyclerView2 = this;
                        recyclerView2.g.d(recyclerView$f0J0, recyclerView$m$bS);
                    } else {
                        boolean zH = this.g.h(recyclerView$f0G);
                        boolean zH2 = this.g.h(recyclerView$f0J0);
                        if (zH && recyclerView$f0G == recyclerView$f0J0) {
                            this.g.d(recyclerView$f0J0, recyclerView$m$bS);
                        } else {
                            RecyclerView$m$b recyclerView$m$bN = this.g.n(recyclerView$f0G);
                            this.g.d(recyclerView$f0J0, recyclerView$m$bS);
                            RecyclerView$m$b recyclerView$m$bM = this.g.m(recyclerView$f0J0);
                            if (recyclerView$m$bN == null) {
                                this.p0(jF0, recyclerView$f0J0, recyclerView$f0G);
                            } else {
                                recyclerView2 = this;
                                recyclerView2.m(recyclerView$f0G, recyclerView$f0J0, recyclerView$m$bN, recyclerView$m$bM, zH, zH2);
                            }
                        }
                        recyclerView2 = this;
                    }
                }
                iG--;
                this = recyclerView2;
            }
            recyclerView = this;
            recyclerView.g.o(recyclerView.C0);
        } else {
            recyclerView = this;
        }
        recyclerView.n.l1(recyclerView.c);
        RecyclerView$b0 recyclerView$b1 = recyclerView.k0;
        recyclerView$b1.c = recyclerView$b1.f;
        recyclerView.E = false;
        recyclerView.F = false;
        recyclerView$b1.k = false;
        recyclerView$b1.l = false;
        recyclerView.n.h = false;
        ArrayList arrayList = recyclerView.c.b;
        if (arrayList != null) {
            arrayList.clear();
        }
        RecyclerView$p recyclerView$p = recyclerView.n;
        if (recyclerView$p.n) {
            recyclerView$p.m = 0;
            recyclerView$p.n = false;
            recyclerView.c.P();
        }
        recyclerView.n.Y0(recyclerView.k0);
        recyclerView.M0();
        recyclerView.B1(false);
        recyclerView.g.f();
        int[] iArr = recyclerView.s0;
        if (recyclerView.A(iArr[0], iArr[1])) {
            recyclerView.L(0, 0);
        }
        recyclerView.X0();
        recyclerView.i1();
    }

    public void H0(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int iJ = this.f.j();
        if (i < i2) {
            i5 = -1;
            i4 = i;
            i3 = i2;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i7 = 0; i7 < iJ; i7++) {
            RecyclerView$f0 recyclerView$f0J0 = j0(this.f.i(i7));
            if (recyclerView$f0J0 != null && (i6 = recyclerView$f0J0.c) >= i4 && i6 <= i3) {
                if (i6 == i) {
                    recyclerView$f0J0.B(i2 - i, false);
                } else {
                    recyclerView$f0J0.B(i5, false);
                }
                this.k0.g = true;
            }
        }
        this.c.w(i, i2);
        requestLayout();
    }

    public boolean I(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().d(i, i2, iArr, iArr2, i3);
    }

    public void I0(int i, int i2, boolean z) {
        int i3 = i + i2;
        int iJ = this.f.j();
        for (int i4 = 0; i4 < iJ; i4++) {
            RecyclerView$f0 recyclerView$f0J0 = j0(this.f.i(i4));
            if (recyclerView$f0J0 != null && !recyclerView$f0J0.K()) {
                int i5 = recyclerView$f0J0.c;
                if (i5 >= i3) {
                    recyclerView$f0J0.B(-i2, z);
                    this.k0.g = true;
                } else if (i5 >= i) {
                    recyclerView$f0J0.i(i - 1, -i2, z);
                    this.k0.g = true;
                }
            }
        }
        this.c.x(i, i2, z);
        requestLayout();
    }

    public final void J(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().e(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public void K(int i) {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null) {
            recyclerView$p.e1(i);
        }
        P0(i);
        RecyclerView$u recyclerView$u = this.l0;
        if (recyclerView$u != null) {
            recyclerView$u.a(this, i);
        }
        List list = this.m0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((RecyclerView$u) this.m0.get(size)).a(this, i);
            }
        }
    }

    public void L(int i, int i2) {
        this.H++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        Q0(i, i2);
        RecyclerView$u recyclerView$u = this.l0;
        if (recyclerView$u != null) {
            recyclerView$u.b(this, i, i2);
        }
        List list = this.m0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((RecyclerView$u) this.m0.get(size)).b(this, i, i2);
            }
        }
        this.H--;
    }

    public void L0() {
        this.G++;
    }

    public void M() {
        int i;
        int size = this.x0.size();
        while (true) {
            size--;
            List list = this.x0;
            if (size < 0) {
                list.clear();
                return;
            }
            RecyclerView$f0 recyclerView$f0 = (RecyclerView$f0) list.get(size);
            if (recyclerView$f0.a.getParent() == this && !recyclerView$f0.K() && (i = recyclerView$f0.q) != -1) {
                va5.l0(recyclerView$f0.a, i);
                recyclerView$f0.q = -1;
            }
        }
    }

    public void M0() {
        N0(true);
    }

    public final boolean N(MotionEvent motionEvent) {
        RecyclerView$t recyclerView$t = this.r;
        if (recyclerView$t == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return W(motionEvent);
        }
        recyclerView$t.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.r = null;
        }
        return true;
    }

    public void N0(boolean z) {
        int i = this.G - 1;
        this.G = i;
        if (i < 1) {
            this.G = 0;
            if (z) {
                D();
                M();
            }
        }
    }

    public void O() {
        if (this.M != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.I.a(this, 3);
        this.M = edgeEffectA;
        if (this.h) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void O0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.P) {
            int i = actionIndex == 0 ? 1 : 0;
            this.P = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.T = x;
            this.R = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.U = y;
            this.S = y;
        }
    }

    public void P() {
        if (this.J != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.I.a(this, 0);
        this.J = edgeEffectA;
        if (this.h) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void Q() {
        if (this.L != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.I.a(this, 2);
        this.L = edgeEffectA;
        if (this.h) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void R() {
        if (this.K != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.I.a(this, 1);
        this.K = edgeEffectA;
        if (this.h) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void R0() {
        if (this.q0 || !this.s) {
            return;
        }
        va5.V(this, this.y0);
        this.q0 = true;
    }

    public String S() {
        return " " + super.toString() + ", adapter:" + this.m + ", layout:" + this.n + ", context:" + getContext();
    }

    public final boolean S0() {
        return this.N != null && this.n.L1();
    }

    public final void T(RecyclerView$b0 recyclerView$b0) {
        if (getScrollState() != 2) {
            recyclerView$b0.p = 0;
            recyclerView$b0.q = 0;
        } else {
            OverScroller overScroller = this.h0.c;
            recyclerView$b0.p = overScroller.getFinalX() - overScroller.getCurrX();
            recyclerView$b0.q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    public final void T0() {
        boolean z;
        if (this.E) {
            this.e.v();
            if (this.F) {
                this.n.S0(this);
            }
        }
        boolean zS0 = S0();
        a aVar = this.e;
        if (zS0) {
            aVar.t();
        } else {
            aVar.j();
        }
        boolean z2 = this.n0 || this.o0;
        this.k0.k = this.v && this.N != null && ((z = this.E) || z2 || this.n.h) && (!z || this.m.k());
        RecyclerView$b0 recyclerView$b0 = this.k0;
        recyclerView$b0.l = recyclerView$b0.k && z2 && !this.E && S0();
    }

    public View U(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public void U0(boolean z) {
        this.F = z | this.F;
        this.E = true;
        C0();
    }

    public RecyclerView$f0 V(View view) {
        View viewU = U(view);
        if (viewU == null) {
            return null;
        }
        return i0(viewU);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    public final void V0(float f, float f2, float f3, float f4) {
        boolean z;
        boolean z2 = true;
        if (f2 >= BitmapDescriptorFactory.HUE_RED) {
            if (f2 > BitmapDescriptorFactory.HUE_RED) {
                Q();
                d61.d(this.L, f2 / getWidth(), f3 / getHeight());
            } else {
                z = false;
            }
            if (f4 < BitmapDescriptorFactory.HUE_RED) {
                R();
                d61.d(this.K, (-f4) / getHeight(), f / getWidth());
            } else if (f4 > BitmapDescriptorFactory.HUE_RED) {
                O();
                d61.d(this.M, f4 / getHeight(), 1.0f - (f / getWidth()));
            } else {
                z2 = z;
            }
            if (z2 && f2 == BitmapDescriptorFactory.HUE_RED && f4 == BitmapDescriptorFactory.HUE_RED) {
                return;
            }
            va5.U(this);
        }
        P();
        d61.d(this.J, (-f2) / getWidth(), 1.0f - (f3 / getHeight()));
        z = true;
        if (f4 < BitmapDescriptorFactory.HUE_RED) {
            R();
            d61.d(this.K, (-f4) / getHeight(), f / getWidth());
        } else if (f4 > BitmapDescriptorFactory.HUE_RED) {
            O();
            d61.d(this.M, f4 / getHeight(), 1.0f - (f / getWidth()));
        } else {
            z2 = z;
        }
        if (z2) {
        }
        va5.U(this);
    }

    public final boolean W(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.q.size();
        for (int i = 0; i < size; i++) {
            RecyclerView$t recyclerView$t = (RecyclerView$t) this.q.get(i);
            if (recyclerView$t.b(this, motionEvent) && action != 3) {
                this.r = recyclerView$t;
                return true;
            }
        }
        return false;
    }

    public void W0(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b) {
        recyclerView$f0.G(0, 8192);
        if (this.k0.i && recyclerView$f0.z() && !recyclerView$f0.w() && !recyclerView$f0.K()) {
            this.g.c(f0(recyclerView$f0), recyclerView$f0);
        }
        this.g.e(recyclerView$f0, recyclerView$m$b);
    }

    public final void X(int[] iArr) {
        int iG = this.f.g();
        if (iG == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iG; i3++) {
            RecyclerView$f0 recyclerView$f0J0 = j0(this.f.f(i3));
            if (!recyclerView$f0J0.K()) {
                int iN = recyclerView$f0J0.n();
                if (iN < i) {
                    i = iN;
                }
                if (iN > i2) {
                    i2 = iN;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final void X0() {
        View viewFindViewById;
        if (!this.g0 || this.m == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!K0 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f.n(focusedChild)) {
                    return;
                }
            } else if (this.f.g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewZ = null;
        RecyclerView$f0 recyclerView$f0B0 = (this.k0.n == -1 || !this.m.k()) ? null : b0(this.k0.n);
        if (recyclerView$f0B0 != null && !this.f.n(recyclerView$f0B0.a) && recyclerView$f0B0.a.hasFocusable()) {
            viewZ = recyclerView$f0B0.a;
        } else if (this.f.g() > 0) {
            viewZ = Z();
        }
        if (viewZ != null) {
            int i = this.k0.o;
            if (i != -1 && (viewFindViewById = viewZ.findViewById(i)) != null && viewFindViewById.isFocusable()) {
                viewZ = viewFindViewById;
            }
            viewZ.requestFocus();
        }
    }

    public final void Y0() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.J.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.K;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.L;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect4 = this.M;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.M.isFinished();
        }
        if (zIsFinished) {
            va5.U(this);
        }
    }

    public final View Z() {
        RecyclerView$f0 recyclerView$f0A0;
        RecyclerView$b0 recyclerView$b0 = this.k0;
        int i = recyclerView$b0.m;
        if (i == -1) {
            i = 0;
        }
        int iB = recyclerView$b0.b();
        for (int i2 = i; i2 < iB; i2++) {
            RecyclerView$f0 recyclerView$f0A1 = a0(i2);
            if (recyclerView$f0A1 == null) {
                break;
            }
            if (recyclerView$f0A1.a.hasFocusable()) {
                return recyclerView$f0A1.a;
            }
        }
        int iMin = Math.min(iB, i);
        do {
            iMin--;
            if (iMin < 0 || (recyclerView$f0A0 = a0(iMin)) == null) {
                return null;
            }
        } while (!recyclerView$f0A0.a.hasFocusable());
        return recyclerView$f0A0.a;
    }

    public final int Z0(int i, float f) {
        float height = f / getHeight();
        float width = i / getWidth();
        EdgeEffect edgeEffect = this.J;
        float f2 = BitmapDescriptorFactory.HUE_RED;
        if (edgeEffect == null || d61.b(edgeEffect) == BitmapDescriptorFactory.HUE_RED) {
            EdgeEffect edgeEffect2 = this.L;
            if (edgeEffect2 != null && d61.b(edgeEffect2) != BitmapDescriptorFactory.HUE_RED) {
                boolean zCanScrollHorizontally = canScrollHorizontally(1);
                EdgeEffect edgeEffect3 = this.L;
                if (zCanScrollHorizontally) {
                    edgeEffect3.onRelease();
                } else {
                    float fD = d61.d(edgeEffect3, width, height);
                    if (d61.b(this.L) == BitmapDescriptorFactory.HUE_RED) {
                        this.L.onRelease();
                    }
                    f2 = fD;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollHorizontally2 = canScrollHorizontally(-1);
            EdgeEffect edgeEffect4 = this.J;
            if (zCanScrollHorizontally2) {
                edgeEffect4.onRelease();
            } else {
                float f3 = -d61.d(edgeEffect4, -width, 1.0f - height);
                if (d61.b(this.J) == BitmapDescriptorFactory.HUE_RED) {
                    this.J.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getWidth());
    }

    public void a(int i, int i2) {
        if (i < 0) {
            P();
            if (this.J.isFinished()) {
                this.J.onAbsorb(-i);
            }
        } else if (i > 0) {
            Q();
            if (this.L.isFinished()) {
                this.L.onAbsorb(i);
            }
        }
        if (i2 < 0) {
            R();
            if (this.K.isFinished()) {
                this.K.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            O();
            if (this.M.isFinished()) {
                this.M.onAbsorb(i2);
            }
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        va5.U(this);
    }

    public RecyclerView$f0 a0(int i) {
        RecyclerView$f0 recyclerView$f0 = null;
        if (this.E) {
            return null;
        }
        int iJ = this.f.j();
        for (int i2 = 0; i2 < iJ; i2++) {
            RecyclerView$f0 recyclerView$f0J0 = j0(this.f.i(i2));
            if (recyclerView$f0J0 != null && !recyclerView$f0J0.w() && e0(recyclerView$f0J0) == i) {
                if (!this.f.n(recyclerView$f0J0.a)) {
                    return recyclerView$f0J0;
                }
                recyclerView$f0 = recyclerView$f0J0;
            }
        }
        return recyclerView$f0;
    }

    public final int a1(int i, float f) {
        float width = f / getWidth();
        float height = i / getHeight();
        EdgeEffect edgeEffect = this.K;
        float f2 = BitmapDescriptorFactory.HUE_RED;
        if (edgeEffect == null || d61.b(edgeEffect) == BitmapDescriptorFactory.HUE_RED) {
            EdgeEffect edgeEffect2 = this.M;
            if (edgeEffect2 != null && d61.b(edgeEffect2) != BitmapDescriptorFactory.HUE_RED) {
                boolean zCanScrollVertically = canScrollVertically(1);
                EdgeEffect edgeEffect3 = this.M;
                if (zCanScrollVertically) {
                    edgeEffect3.onRelease();
                } else {
                    float fD = d61.d(edgeEffect3, height, 1.0f - width);
                    if (d61.b(this.M) == BitmapDescriptorFactory.HUE_RED) {
                        this.M.onRelease();
                    }
                    f2 = fD;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollVertically2 = canScrollVertically(-1);
            EdgeEffect edgeEffect4 = this.K;
            if (zCanScrollVertically2) {
                edgeEffect4.onRelease();
            } else {
                float f3 = -d61.d(edgeEffect4, -height, width);
                if (d61.b(this.K) == BitmapDescriptorFactory.HUE_RED) {
                    this.K.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i, int i2) {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p == null || !recyclerView$p.F0(this, arrayList, i, i2)) {
            super.addFocusables(arrayList, i, i2);
        }
    }

    public RecyclerView$f0 b0(long j) {
        RecyclerView$h recyclerView$h = this.m;
        RecyclerView$f0 recyclerView$f0 = null;
        if (recyclerView$h != null && recyclerView$h.k()) {
            int iJ = this.f.j();
            for (int i = 0; i < iJ; i++) {
                RecyclerView$f0 recyclerView$f0J0 = j0(this.f.i(i));
                if (recyclerView$f0J0 != null && !recyclerView$f0J0.w() && recyclerView$f0J0.l() == j) {
                    if (!this.f.n(recyclerView$f0J0.a)) {
                        return recyclerView$f0J0;
                    }
                    recyclerView$f0 = recyclerView$f0J0;
                }
            }
        }
        return recyclerView$f0;
    }

    public void b1() {
        RecyclerView$m recyclerView$m = this.N;
        if (recyclerView$m != null) {
            recyclerView$m.k();
        }
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null) {
            recyclerView$p.k1(this.c);
            this.n.l1(this.c);
        }
        this.c.c();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    public RecyclerView$f0 c0(int i, boolean z) {
        int iJ = this.f.j();
        RecyclerView$f0 recyclerView$f0 = null;
        for (int i2 = 0; i2 < iJ; i2++) {
            RecyclerView$f0 recyclerView$f0J0 = j0(this.f.i(i2));
            if (recyclerView$f0J0 != null && !recyclerView$f0J0.w()) {
                if (z) {
                    if (recyclerView$f0J0.c != i) {
                        continue;
                    } else {
                        if (this.f.n(recyclerView$f0J0.a)) {
                            return recyclerView$f0J0;
                        }
                        recyclerView$f0 = recyclerView$f0J0;
                    }
                } else if (recyclerView$f0J0.n() != i) {
                    continue;
                } else {
                    if (this.f.n(recyclerView$f0J0.a)) {
                        return recyclerView$f0J0;
                    }
                    recyclerView$f0 = recyclerView$f0J0;
                }
            }
        }
        return recyclerView$f0;
    }

    public boolean c1(View view) {
        y1();
        boolean zR = this.f.r(view);
        if (zR) {
            RecyclerView$f0 recyclerView$f0J0 = j0(view);
            this.c.O(recyclerView$f0J0);
            this.c.H(recyclerView$f0J0);
        }
        B1(!zR);
        return zR;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return (viewGroup$LayoutParams instanceof RecyclerView$q) && this.n.m((RecyclerView$q) viewGroup$LayoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null && recyclerView$p.k()) {
            return this.n.q(this.k0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null && recyclerView$p.k()) {
            return this.n.r(this.k0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null && recyclerView$p.k()) {
            return this.n.s(this.k0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null && recyclerView$p.l()) {
            return this.n.t(this.k0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null && recyclerView$p.l()) {
            return this.n.u(this.k0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null && recyclerView$p.l()) {
            return this.n.v(this.k0);
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public boolean d0(int i, int i2) {
        int iMax;
        int i3;
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.y) {
            return false;
        }
        int iK = recyclerView$p.k();
        boolean zL = this.n.l();
        if (iK == 0 || Math.abs(i) < this.c0) {
            i = 0;
        }
        if (!zL || Math.abs(i2) < this.c0) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return false;
        }
        if (i == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.J;
            if (edgeEffect == null || d61.b(edgeEffect) == BitmapDescriptorFactory.HUE_RED) {
                EdgeEffect edgeEffect2 = this.L;
                if (edgeEffect2 == null || d61.b(edgeEffect2) == BitmapDescriptorFactory.HUE_RED) {
                    iMax = 0;
                } else if (r1(this.L, i, getWidth())) {
                    this.L.onAbsorb(i);
                    i = 0;
                }
            } else {
                int i4 = -i;
                if (r1(this.J, i4, getWidth())) {
                    this.J.onAbsorb(i4);
                    i = 0;
                }
            }
            iMax = i;
            i = 0;
        }
        if (i2 == 0) {
            i3 = i2;
            i2 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.K;
            if (edgeEffect3 == null || d61.b(edgeEffect3) == BitmapDescriptorFactory.HUE_RED) {
                EdgeEffect edgeEffect4 = this.M;
                if (edgeEffect4 == null || d61.b(edgeEffect4) == BitmapDescriptorFactory.HUE_RED) {
                    i3 = i2;
                    i2 = 0;
                } else if (r1(this.M, i2, getHeight())) {
                    this.M.onAbsorb(i2);
                    i2 = 0;
                }
            } else {
                int i5 = -i2;
                if (r1(this.K, i5, getHeight())) {
                    this.K.onAbsorb(i5);
                    i2 = 0;
                }
            }
            i3 = 0;
        }
        if (iMax != 0 || i2 != 0) {
            int i6 = this.d0;
            iMax = Math.max(-i6, Math.min(iMax, i6));
            int i7 = this.d0;
            i2 = Math.max(-i7, Math.min(i2, i7));
            this.h0.b(iMax, i2);
        }
        if (i == 0 && i3 == 0) {
            return (iMax == 0 && i2 == 0) ? false : true;
        }
        float f = i;
        float f2 = i3;
        if (!dispatchNestedPreFling(f, f2)) {
            boolean z = iK != 0 || zL;
            dispatchNestedFling(f, f2, z);
            RecyclerView$s recyclerView$s = this.W;
            if (recyclerView$s != null && recyclerView$s.a(i, i3)) {
                return true;
            }
            if (z) {
                if (zL) {
                    iK = (iK == true ? 1 : 0) | 2;
                }
                z1(iK, 1);
                int i8 = this.d0;
                int iMax2 = Math.max(-i8, Math.min(i, i8));
                int i9 = this.d0;
                this.h0.b(iMax2, Math.max(-i9, Math.min(i3, i9)));
                return true;
            }
        }
        return false;
    }

    public void d1(RecyclerView$o recyclerView$o) {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null) {
            recyclerView$p.g("Cannot remove item decoration during a scroll  or layout");
        }
        this.p.remove(recyclerView$o);
        if (this.p.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        B0();
        requestLayout();
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().b(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().f(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        int size = this.p.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((RecyclerView$o) this.p.get(i)).i(canvas, this, this.k0);
        }
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, BitmapDescriptorFactory.HUE_RED);
            EdgeEffect edgeEffect2 = this.J;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.K;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.L;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.L;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.M;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.h) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.M;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.N == null || this.p.size() <= 0 || !this.N.p()) ? z : true) {
            va5.U(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public int e0(RecyclerView$f0 recyclerView$f0) {
        if (recyclerView$f0.q(524) || !recyclerView$f0.t()) {
            return -1;
        }
        return this.e.e(recyclerView$f0.c);
    }

    public void e1(RecyclerView$t recyclerView$t) {
        this.q.remove(recyclerView$t);
        if (this.r == recyclerView$t) {
            this.r = null;
        }
    }

    public final void f(RecyclerView$f0 recyclerView$f0) {
        View view = recyclerView$f0.a;
        boolean z = view.getParent() == this;
        this.c.O(i0(view));
        if (recyclerView$f0.y()) {
            this.f.c(view, -1, view.getLayoutParams(), true);
            return;
        }
        b bVar = this.f;
        if (z) {
            bVar.k(view);
        } else {
            bVar.b(view, true);
        }
    }

    public long f0(RecyclerView$f0 recyclerView$f0) {
        return this.m.k() ? recyclerView$f0.l() : recyclerView$f0.c;
    }

    public void f1(RecyclerView$u recyclerView$u) {
        List list = this.m0;
        if (list != null) {
            list.remove(recyclerView$u);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        View viewJ0;
        boolean z;
        View viewQ0 = this.n.Q0(view, i);
        if (viewQ0 != null) {
            return viewQ0;
        }
        boolean z2 = (this.m == null || this.n == null || y0() || this.y) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z2 && (i == 2 || i == 1)) {
            if (this.n.l()) {
                int i2 = i == 2 ? 130 : 33;
                z = focusFinder.findNextFocus(this, view, i2) == null;
                if (J0) {
                    i = i2;
                }
            } else {
                z = false;
            }
            if (!z && this.n.k()) {
                int i3 = (this.n.Z() == 1) ^ (i == 2) ? 66 : 17;
                boolean z3 = focusFinder.findNextFocus(this, view, i3) == null;
                if (J0) {
                    i = i3;
                }
                z = z3;
            }
            if (z) {
                x();
                if (U(view) == null) {
                    return null;
                }
                y1();
                this.n.J0(view, i, this.c, this.k0);
                B1(false);
            }
            viewJ0 = focusFinder.findNextFocus(this, view, i);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i);
            if (viewFindNextFocus == null && z2) {
                x();
                if (U(view) == null) {
                    return null;
                }
                y1();
                viewJ0 = this.n.J0(view, i, this.c, this.k0);
                B1(false);
            } else {
                viewJ0 = viewFindNextFocus;
            }
        }
        if (viewJ0 == null || viewJ0.hasFocusable()) {
            return z0(view, viewJ0, i) ? viewJ0 : super.focusSearch(view, i);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i);
        }
        h1(viewJ0, null);
        return view;
    }

    public void g(RecyclerView$o recyclerView$o) {
        h(recyclerView$o, -1);
    }

    public int g0(View view) {
        RecyclerView$f0 recyclerView$f0J0 = j0(view);
        if (recyclerView$f0J0 != null) {
            return recyclerView$f0J0.j();
        }
        return -1;
    }

    public void g1() {
        RecyclerView$f0 recyclerView$f0;
        int iG = this.f.g();
        for (int i = 0; i < iG; i++) {
            View viewF = this.f.f(i);
            RecyclerView$f0 recyclerView$f0I0 = i0(viewF);
            if (recyclerView$f0I0 != null && (recyclerView$f0 = recyclerView$f0I0.i) != null) {
                View view = recyclerView$f0.a;
                int left = viewF.getLeft();
                int top = viewF.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup$LayoutParams generateDefaultLayoutParams() {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null) {
            return recyclerView$p.D();
        }
        ik5.a("RecyclerView has no LayoutManager", S());
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup$LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null) {
            return recyclerView$p.E(getContext(), attributeSet);
        }
        ik5.a("RecyclerView has no LayoutManager", S());
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public RecyclerView$h getAdapter() {
        return this.m;
    }

    @Override // android.view.View
    public int getBaseline() {
        RecyclerView$p recyclerView$p = this.n;
        return recyclerView$p != null ? recyclerView$p.G() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.h;
    }

    public l getCompatAccessibilityDelegate() {
        return this.r0;
    }

    public RecyclerView$l getEdgeEffectFactory() {
        return this.I;
    }

    public RecyclerView$m getItemAnimator() {
        return this.N;
    }

    public int getItemDecorationCount() {
        return this.p.size();
    }

    public RecyclerView$p getLayoutManager() {
        return this.n;
    }

    public int getMaxFlingVelocity() {
        return this.d0;
    }

    public int getMinFlingVelocity() {
        return this.c0;
    }

    public long getNanoTime() {
        if (I0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public RecyclerView$s getOnFlingListener() {
        return this.W;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.g0;
    }

    public RecyclerView$v getRecycledViewPool() {
        return this.c.i();
    }

    public int getScrollState() {
        return this.O;
    }

    public void h(RecyclerView$o recyclerView$o, int i) {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null) {
            recyclerView$p.g("Cannot add item decoration during a scroll  or layout");
        }
        if (this.p.isEmpty()) {
            setWillNotDraw(false);
        }
        ArrayList arrayList = this.p;
        if (i < 0) {
            arrayList.add(recyclerView$o);
        } else {
            arrayList.add(i, recyclerView$o);
        }
        B0();
        requestLayout();
    }

    public int h0(View view) {
        RecyclerView$f0 recyclerView$f0J0 = j0(view);
        if (recyclerView$f0J0 != null) {
            return recyclerView$f0J0.n();
        }
        return -1;
    }

    public final void h1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.j.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup$LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof RecyclerView$q) {
            RecyclerView$q recyclerView$q = (RecyclerView$q) layoutParams;
            if (!recyclerView$q.c) {
                Rect rect = recyclerView$q.b;
                Rect rect2 = this.j;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.j);
            offsetRectIntoDescendantCoords(view, this.j);
        }
        this.n.s1(this, view, this.j, !this.v, view2 == null);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public void i(RecyclerView$r recyclerView$r) {
        List arrayList = this.D;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.D = arrayList;
        }
        arrayList.add(recyclerView$r);
    }

    public RecyclerView$f0 i0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return j0(view);
        }
        jm0.a("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final void i1() {
        RecyclerView$b0 recyclerView$b0 = this.k0;
        recyclerView$b0.n = -1L;
        recyclerView$b0.m = -1;
        recyclerView$b0.o = -1;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.s;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.y;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public void j(RecyclerView$t recyclerView$t) {
        this.q.add(recyclerView$t);
    }

    public final void j1() {
        VelocityTracker velocityTracker = this.Q;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        C1(0);
        Y0();
    }

    public void k(RecyclerView$u recyclerView$u) {
        List arrayList = this.m0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.m0 = arrayList;
        }
        arrayList.add(recyclerView$u);
    }

    public final void k1() {
        int iJ;
        View focusedChild = (this.g0 && hasFocus() && this.m != null) ? getFocusedChild() : null;
        RecyclerView$f0 recyclerView$f0V = focusedChild != null ? V(focusedChild) : null;
        if (recyclerView$f0V == null) {
            i1();
            return;
        }
        this.k0.n = this.m.k() ? recyclerView$f0V.l() : -1L;
        RecyclerView$b0 recyclerView$b0 = this.k0;
        if (this.E) {
            iJ = -1;
        } else {
            iJ = recyclerView$f0V.w() ? recyclerView$f0V.d : recyclerView$f0V.j();
        }
        recyclerView$b0.m = iJ;
        this.k0.o = l0(recyclerView$f0V.a);
    }

    public void l(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2) {
        recyclerView$f0.H(false);
        if (this.N.a(recyclerView$f0, recyclerView$m$b, recyclerView$m$b2)) {
            R0();
        }
    }

    public final int l0(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    public void l1() {
        int iJ = this.f.j();
        for (int i = 0; i < iJ; i++) {
            RecyclerView$f0 recyclerView$f0J0 = j0(this.f.i(i));
            if (!recyclerView$f0J0.K()) {
                recyclerView$f0J0.F();
            }
        }
    }

    public final void m(RecyclerView$f0 recyclerView$f0, RecyclerView$f0 recyclerView$f1, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2, boolean z, boolean z2) {
        recyclerView$f0.H(false);
        if (z) {
            f(recyclerView$f0);
        }
        if (recyclerView$f0 != recyclerView$f1) {
            if (z2) {
                f(recyclerView$f1);
            }
            recyclerView$f0.h = recyclerView$f1;
            f(recyclerView$f0);
            this.c.O(recyclerView$f0);
            recyclerView$f1.H(false);
            recyclerView$f1.i = recyclerView$f0;
        }
        if (this.N.b(recyclerView$f0, recyclerView$f1, recyclerView$m$b, recyclerView$m$b2)) {
            R0();
        }
    }

    public final String m0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    public boolean m1(int i, int i2, MotionEvent motionEvent, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        x();
        if (this.m != null) {
            int[] iArr = this.w0;
            iArr[0] = 0;
            iArr[1] = 0;
            n1(i, i2, iArr);
            int[] iArr2 = this.w0;
            int i8 = iArr2[0];
            int i9 = iArr2[1];
            i6 = i - i8;
            i7 = i2 - i9;
            i5 = i9;
            i4 = i8;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.p.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.w0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        J(i4, i5, i6, i7, this.u0, i3, iArr3);
        int[] iArr4 = this.w0;
        int i10 = iArr4[0];
        int i11 = i6 - i10;
        int i12 = iArr4[1];
        int i13 = i7 - i12;
        boolean z = (i10 == 0 && i12 == 0) ? false : true;
        int i14 = this.T;
        int[] iArr5 = this.u0;
        int i15 = iArr5[0];
        this.T = i14 - i15;
        int i16 = this.U;
        int i17 = iArr5[1];
        this.U = i16 - i17;
        int[] iArr6 = this.v0;
        iArr6[0] = iArr6[0] + i15;
        iArr6[1] = iArr6[1] + i17;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !s13.a(motionEvent, 8194)) {
                V0(motionEvent.getX(), i11, motionEvent.getY(), i13);
            }
            t(i, i2);
        }
        if (i4 != 0 || i5 != 0) {
            L(i4, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z && i4 == 0 && i5 == 0) ? false : true;
    }

    public void n(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2) {
        f(recyclerView$f0);
        recyclerView$f0.H(false);
        if (this.N.c(recyclerView$f0, recyclerView$m$b, recyclerView$m$b2)) {
            R0();
        }
    }

    public Rect n0(View view) {
        RecyclerView$q recyclerView$q = (RecyclerView$q) view.getLayoutParams();
        if (!recyclerView$q.c) {
            return recyclerView$q.b;
        }
        if (this.k0.e() && (recyclerView$q.b() || recyclerView$q.d())) {
            return recyclerView$q.b;
        }
        Rect rect = recyclerView$q.b;
        rect.set(0, 0, 0, 0);
        int size = this.p.size();
        for (int i = 0; i < size; i++) {
            this.j.set(0, 0, 0, 0);
            ((RecyclerView$o) this.p.get(i)).e(this.j, view, this, this.k0);
            int i2 = rect.left;
            Rect rect2 = this.j;
            rect.left = i2 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        recyclerView$q.c = false;
        return rect;
    }

    public void n1(int i, int i2, int[] iArr) {
        y1();
        L0();
        y15.a("RV Scroll");
        T(this.k0);
        int iW1 = i != 0 ? this.n.w1(i, this.c, this.k0) : 0;
        int iY1 = i2 != 0 ? this.n.y1(i2, this.c, this.k0) : 0;
        y15.b();
        g1();
        M0();
        B1(false);
        if (iArr != null) {
            iArr[0] = iW1;
            iArr[1] = iY1;
        }
    }

    public void o(String str) {
        if (y0()) {
            if (str == null) {
                ik5.a("Cannot call this method while RecyclerView is computing a layout or scrolling", S());
                return;
            } else {
                uk5.a(str);
                return;
            }
        }
        if (this.H > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + S()));
        }
    }

    public final float o0(int i) {
        double dLog = Math.log((Math.abs(i) * 0.35f) / (this.a * 0.015f));
        float f = E0;
        return (float) (((double) (this.a * 0.015f)) * Math.exp((((double) f) / (((double) f) - 1.0d)) * dLog));
    }

    public void o1(int i) {
        if (this.y) {
            return;
        }
        D1();
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            recyclerView$p.x1(i);
            awakenScrollBars();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.G = 0;
        this.s = true;
        this.v = this.v && !isLayoutRequested();
        this.c.z();
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null) {
            recyclerView$p.z(this);
        }
        this.q0 = false;
        if (I0) {
            ThreadLocal threadLocal = f.e;
            f fVar = (f) threadLocal.get();
            this.i0 = fVar;
            if (fVar == null) {
                this.i0 = new f();
                Display displayS = va5.s(this);
                if (isInEditMode() || displayS == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayS.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                f fVar2 = this.i0;
                fVar2.c = (long) (1.0E9f / refreshRate);
                threadLocal.set(fVar2);
            }
            this.i0.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        f fVar;
        super.onDetachedFromWindow();
        RecyclerView$m recyclerView$m = this.N;
        if (recyclerView$m != null) {
            recyclerView$m.k();
        }
        D1();
        this.s = false;
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null) {
            recyclerView$p.A(this, this.c);
        }
        this.x0.clear();
        removeCallbacks(this.y0);
        this.g.j();
        this.c.A();
        pv3.b(this);
        if (!I0 || (fVar = this.i0) == null) {
            return;
        }
        fVar.j(this);
        this.i0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.p.size();
        for (int i = 0; i < size; i++) {
            ((RecyclerView$o) this.p.get(i)).g(canvas, this, this.k0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if (this.n != null && !this.y && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.n.l() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.n.k() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.n.l()) {
                    f = -axisValue2;
                } else if (this.n.k()) {
                    axisValue = axisValue2;
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f = 0.0f;
                axisValue = 0.0f;
            }
            if (f != BitmapDescriptorFactory.HUE_RED || axisValue != BitmapDescriptorFactory.HUE_RED) {
                D0((int) (axisValue * this.e0), (int) (f * this.f0), motionEvent, 1);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.y) {
            return false;
        }
        this.r = null;
        if (W(motionEvent)) {
            q();
            return true;
        }
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p == null) {
            return false;
        }
        boolean zK = recyclerView$p.k();
        boolean zL = this.n.l();
        VelocityTracker velocityTrackerObtain = this.Q;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.Q = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.z) {
                this.z = false;
            }
            this.P = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.T = x;
            this.R = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.U = y;
            this.S = y;
            if (A1(motionEvent) || this.O == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                C1(1);
            }
            int[] iArr = this.v0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i = zK;
            if (zL) {
                i = (zK ? 1 : 0) | 2;
            }
            z1(i, 0);
        } else if (actionMasked == 1) {
            this.Q.clear();
            C1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.P);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.P + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.O != 1) {
                int i2 = x2 - this.R;
                int i3 = y2 - this.S;
                if (!zK || Math.abs(i2) <= this.V) {
                    z = false;
                } else {
                    this.T = x2;
                    z = true;
                }
                if (zL && Math.abs(i3) > this.V) {
                    this.U = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            q();
        } else if (actionMasked == 5) {
            this.P = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.T = x3;
            this.R = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.U = y3;
            this.S = y3;
        } else if (actionMasked == 6) {
            O0(motionEvent);
        }
        return this.O == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        y15.a("RV OnLayout");
        E();
        y15.b();
        this.v = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p == null) {
            z(i, i2);
            return;
        }
        boolean z = false;
        if (recyclerView$p.s0()) {
            int mode = View$MeasureSpec.getMode(i);
            int mode2 = View$MeasureSpec.getMode(i2);
            this.n.Z0(this.c, this.k0, i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.z0 = z;
            if (z || this.m == null) {
                return;
            }
            if (this.k0.e == 1) {
                F();
            }
            this.n.A1(i, i2);
            this.k0.j = true;
            G();
            this.n.D1(i, i2);
            if (this.n.G1()) {
                this.n.A1(View$MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View$MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.k0.j = true;
                G();
                this.n.D1(i, i2);
            }
            this.A0 = getMeasuredWidth();
            this.B0 = getMeasuredHeight();
            return;
        }
        if (this.t) {
            this.n.Z0(this.c, this.k0, i, i2);
            return;
        }
        if (this.B) {
            y1();
            L0();
            T0();
            M0();
            RecyclerView$b0 recyclerView$b0 = this.k0;
            if (recyclerView$b0.l) {
                recyclerView$b0.h = true;
            } else {
                this.e.j();
                this.k0.h = false;
            }
            this.B = false;
            B1(false);
        } else if (this.k0.l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        RecyclerView$h recyclerView$h = this.m;
        RecyclerView$b0 recyclerView$b1 = this.k0;
        if (recyclerView$h != null) {
            recyclerView$b1.f = recyclerView$h.g();
        } else {
            recyclerView$b1.f = 0;
        }
        y1();
        this.n.Z0(this.c, this.k0, i, i2);
        B1(false);
        this.k0.h = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (y0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof RecyclerView$z)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        RecyclerView$z recyclerView$z = (RecyclerView$z) parcelable;
        this.d = recyclerView$z;
        super.onRestoreInstanceState(recyclerView$z.a());
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        RecyclerView$z recyclerView$z = new RecyclerView$z(super.onSaveInstanceState());
        RecyclerView$z recyclerView$z2 = this.d;
        if (recyclerView$z2 != null) {
            recyclerView$z.b(recyclerView$z2);
            return recyclerView$z;
        }
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null) {
            recyclerView$z.c = recyclerView$p.d1();
            return recyclerView$z;
        }
        recyclerView$z.c = null;
        return recyclerView$z;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        w0();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00da A[PHI: r1
  0x00da: PHI (r1v45 int) = (r1v25 int), (r1v49 int) binds: [B:41:0x00c5, B:46:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.y || this.z) {
            return false;
        }
        if (N(motionEvent)) {
            q();
            return true;
        }
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p == null) {
            return false;
        }
        boolean zK = recyclerView$p.k();
        boolean zL = this.n.l();
        if (this.Q == null) {
            this.Q = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.v0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.v0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.Q.addMovement(motionEventObtain);
                this.Q.computeCurrentVelocity(1000, this.d0);
                float f = zK ? -this.Q.getXVelocity(this.P) : 0.0f;
                float f2 = zL ? -this.Q.getYVelocity(this.P) : 0.0f;
                if ((f == BitmapDescriptorFactory.HUE_RED && f2 == BitmapDescriptorFactory.HUE_RED) || !d0((int) f, (int) f2)) {
                    setScrollState(0);
                }
                j1();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.P);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.P + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.T - x;
                int iMax2 = this.U - y;
                if (this.O != 1) {
                    if (zK) {
                        int i = this.V;
                        iMax = iMax > 0 ? Math.max(0, iMax - i) : Math.min(0, iMax + i);
                        if (iMax != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (zL) {
                        int i2 = this.V;
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - i2) : Math.min(0, iMax2 + i2);
                        if (iMax2 != 0) {
                            z = true;
                        }
                    }
                    if (z) {
                        setScrollState(1);
                    }
                }
                if (this.O == 1) {
                    int[] iArr3 = this.w0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    int iZ0 = iMax - Z0(iMax, motionEvent.getY());
                    int iA1 = iMax2 - a1(iMax2, motionEvent.getX());
                    if (I(zK ? iZ0 : 0, zL ? iA1 : 0, this.w0, this.u0, 0)) {
                        int[] iArr4 = this.w0;
                        iZ0 -= iArr4[0];
                        iA1 -= iArr4[1];
                        int[] iArr5 = this.v0;
                        int i3 = iArr5[0];
                        int[] iArr6 = this.u0;
                        iArr5[0] = i3 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.u0;
                    this.T = x - iArr7[0];
                    this.U = y - iArr7[1];
                    if (m1(zK ? iZ0 : 0, zL ? iA1 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    f fVar = this.i0;
                    if (fVar != null && (iZ0 != 0 || iA1 != 0)) {
                        fVar.f(this, iZ0, iA1);
                    }
                }
            } else if (actionMasked == 3) {
                q();
            } else if (actionMasked == 5) {
                this.P = motionEvent.getPointerId(actionIndex);
                int x2 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.T = x2;
                this.R = x2;
                int y2 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.U = y2;
                this.S = y2;
            } else if (actionMasked == 6) {
                O0(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.P = motionEvent.getPointerId(0);
        int x3 = (int) (motionEvent.getX() + 0.5f);
        this.T = x3;
        this.R = x3;
        int y3 = (int) (motionEvent.getY() + 0.5f);
        this.U = y3;
        this.S = y3;
        int i4 = zK;
        if (zL) {
            i4 = (zK ? 1 : 0) | 2;
        }
        z1(i4, 0);
        this.Q.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    public boolean p(RecyclerView$f0 recyclerView$f0) {
        RecyclerView$m recyclerView$m = this.N;
        return recyclerView$m == null || recyclerView$m.g(recyclerView$f0, recyclerView$f0.p());
    }

    public final void p0(long j, RecyclerView$f0 recyclerView$f0, RecyclerView$f0 recyclerView$f1) {
        int iG = this.f.g();
        for (int i = 0; i < iG; i++) {
            RecyclerView$f0 recyclerView$f0J0 = j0(this.f.f(i));
            if (recyclerView$f0J0 != recyclerView$f0 && f0(recyclerView$f0J0) == j) {
                RecyclerView$h recyclerView$h = this.m;
                if (recyclerView$h == null || !recyclerView$h.k()) {
                    StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb.append(recyclerView$f0J0);
                    sb.append(" \n View Holder 2:");
                    sb.append(recyclerView$f0);
                    e44.a(sb, S());
                    return;
                }
                StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb2.append(recyclerView$f0J0);
                sb2.append(" \n View Holder 2:");
                sb2.append(recyclerView$f0);
                e44.a(sb2, S());
                return;
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + recyclerView$f1 + " cannot be found but it is necessary for " + recyclerView$f0 + S());
    }

    public final void p1(RecyclerView$h recyclerView$h, boolean z, boolean z2) {
        RecyclerView$h recyclerView$h2 = this.m;
        if (recyclerView$h2 != null) {
            recyclerView$h2.y(this.b);
            this.m.r(this);
        }
        if (!z || z2) {
            b1();
        }
        this.e.v();
        RecyclerView$h recyclerView$h3 = this.m;
        this.m = recyclerView$h;
        if (recyclerView$h != null) {
            recyclerView$h.w(this.b);
            recyclerView$h.n(this);
        }
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null) {
            recyclerView$p.E0(recyclerView$h3, this.m);
        }
        this.c.y(recyclerView$h3, this.m, z);
        this.k0.g = true;
    }

    public final void q() {
        j1();
        setScrollState(0);
    }

    public boolean q0() {
        return !this.v || this.E || this.e.p();
    }

    public boolean q1(RecyclerView$f0 recyclerView$f0, int i) {
        if (!y0()) {
            va5.l0(recyclerView$f0.a, i);
            return true;
        }
        recyclerView$f0.q = i;
        this.x0.add(recyclerView$f0);
        return false;
    }

    public final boolean r0() {
        int iG = this.f.g();
        for (int i = 0; i < iG; i++) {
            RecyclerView$f0 recyclerView$f0J0 = j0(this.f.f(i));
            if (recyclerView$f0J0 != null && !recyclerView$f0J0.K() && recyclerView$f0J0.z()) {
                return true;
            }
        }
        return false;
    }

    public final boolean r1(EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        return o0(-i) < d61.b(edgeEffect) * ((float) i2);
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z) {
        RecyclerView$f0 recyclerView$f0J0 = j0(view);
        if (recyclerView$f0J0 != null) {
            if (recyclerView$f0J0.y()) {
                recyclerView$f0J0.f();
            } else if (!recyclerView$f0J0.K()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + recyclerView$f0J0 + S());
            }
        }
        view.clearAnimation();
        C(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.n.b1(this, this.k0, view, view2) && view2 != null) {
            h1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.n.r1(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.q.size();
        for (int i = 0; i < size; i++) {
            ((RecyclerView$t) this.q.get(i)).c(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.w != 0 || this.y) {
            this.x = true;
        } else {
            super.requestLayout();
        }
    }

    public void s() {
        int iJ = this.f.j();
        for (int i = 0; i < iJ; i++) {
            RecyclerView$f0 recyclerView$f0J0 = j0(this.f.i(i));
            if (!recyclerView$f0J0.K()) {
                recyclerView$f0J0.c();
            }
        }
        this.c.d();
    }

    public void s0() {
        this.e = new a(new RecyclerView$f(this));
    }

    public boolean s1(AccessibilityEvent accessibilityEvent) {
        if (!y0()) {
            return false;
        }
        int iA = accessibilityEvent != null ? y1.a(accessibilityEvent) : 0;
        this.A |= iA != 0 ? iA : 0;
        return true;
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.y) {
            return;
        }
        boolean zK = recyclerView$p.k();
        boolean zL = this.n.l();
        if (zK || zL) {
            if (!zK) {
                i = 0;
            }
            if (!zL) {
                i2 = 0;
            }
            m1(i, i2, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (s1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(l lVar) {
        this.r0 = lVar;
        va5.d0(this, lVar);
    }

    public void setAdapter(RecyclerView$h recyclerView$h) {
        setLayoutFrozen(false);
        p1(recyclerView$h, false, true);
        U0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(RecyclerView$k recyclerView$k) {
        if (recyclerView$k == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.h) {
            w0();
        }
        this.h = z;
        super.setClipToPadding(z);
        if (this.v) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(RecyclerView$l recyclerView$l) {
        hw3.g(recyclerView$l);
        this.I = recyclerView$l;
        w0();
    }

    public void setHasFixedSize(boolean z) {
        this.t = z;
    }

    public void setItemAnimator(RecyclerView$m recyclerView$m) {
        RecyclerView$m recyclerView$m2 = this.N;
        if (recyclerView$m2 != null) {
            recyclerView$m2.k();
            this.N.v(null);
        }
        this.N = recyclerView$m;
        if (recyclerView$m != null) {
            recyclerView$m.v(this.p0);
        }
    }

    public void setItemViewCacheSize(int i) {
        this.c.L(i);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(RecyclerView$p recyclerView$p) {
        if (recyclerView$p == this.n) {
            return;
        }
        D1();
        if (this.n != null) {
            RecyclerView$m recyclerView$m = this.N;
            if (recyclerView$m != null) {
                recyclerView$m.k();
            }
            this.n.k1(this.c);
            this.n.l1(this.c);
            this.c.c();
            if (this.s) {
                this.n.A(this, this.c);
            }
            this.n.E1(null);
            this.n = null;
        } else {
            this.c.c();
        }
        this.f.o();
        this.n = recyclerView$p;
        if (recyclerView$p != null) {
            if (recyclerView$p.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(recyclerView$p);
                qn5.a(sb, " is already attached to a RecyclerView:", recyclerView$p.b.S());
                return;
            } else {
                recyclerView$p.E1(this);
                if (this.s) {
                    this.n.z(this);
                }
            }
        }
        this.c.P();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            xm5.a("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().m(z);
    }

    public void setOnFlingListener(RecyclerView$s recyclerView$s) {
        this.W = recyclerView$s;
    }

    @Deprecated
    public void setOnScrollListener(RecyclerView$u recyclerView$u) {
        this.l0 = recyclerView$u;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.g0 = z;
    }

    public void setRecycledViewPool(RecyclerView$v recyclerView$v) {
        this.c.J(recyclerView$v);
    }

    public void setScrollState(int i) {
        if (i == this.O) {
            return;
        }
        this.O = i;
        if (i != 2) {
            E1();
        }
        K(i);
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.V = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.V = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(RecyclerView$d0 recyclerView$d0) {
        this.c.K(recyclerView$d0);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().o(i);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.y) {
            o("Do not suppressLayout in layout or scroll");
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0));
                this.y = true;
                this.z = true;
                D1();
                return;
            }
            this.y = false;
            if (this.x && this.n != null && this.m != null) {
                requestLayout();
            }
            this.x = false;
        }
    }

    public void t(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.J.onRelease();
            zIsFinished = this.J.isFinished();
        }
        EdgeEffect edgeEffect2 = this.L;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.L.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.K.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.M;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.M.onRelease();
            zIsFinished |= this.M.isFinished();
        }
        if (zIsFinished) {
            va5.U(this);
        }
    }

    public final void t0() {
        if (va5.w(this) == 0) {
            va5.n0(this, 8);
        }
    }

    public void t1(int i, int i2) {
        u1(i, i2, null);
    }

    public int u(int i) {
        return v(i, this.J, this.L, getWidth());
    }

    public final void u0() {
        this.f = new b(new RecyclerView$e(this));
    }

    public void u1(int i, int i2, Interpolator interpolator) {
        v1(i, i2, interpolator, Integer.MIN_VALUE);
    }

    public final int v(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i2) {
        if (i > 0 && edgeEffect != null && d61.b(edgeEffect) != BitmapDescriptorFactory.HUE_RED) {
            int iRound = Math.round(((-i2) / 4.0f) * d61.d(edgeEffect, ((-i) * 4.0f) / i2, 0.5f));
            if (iRound != i) {
                edgeEffect.finish();
            }
            return i - iRound;
        }
        if (i >= 0 || edgeEffect2 == null || d61.b(edgeEffect2) == BitmapDescriptorFactory.HUE_RED) {
            return i;
        }
        float f = i2;
        int iRound2 = Math.round((f / 4.0f) * d61.d(edgeEffect2, (i * 4.0f) / f, 0.5f));
        if (iRound2 != i) {
            edgeEffect2.finish();
        }
        return i - iRound2;
    }

    public void v0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            yt.a("Trying to set fast scroller without both required drawables.", S());
        } else {
            Resources resources = getContext().getResources();
            new e(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(r04.a), resources.getDimensionPixelSize(r04.c), resources.getDimensionPixelOffset(r04.b));
        }
    }

    public void v1(int i, int i2, Interpolator interpolator, int i3) {
        w1(i, i2, interpolator, i3, false);
    }

    public int w(int i) {
        return v(i, this.K, this.M, getHeight());
    }

    public void w0() {
        this.M = null;
        this.K = null;
        this.L = null;
        this.J = null;
    }

    public void w1(int i, int i2, Interpolator interpolator, int i3, boolean z) {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.y) {
            return;
        }
        if (!recyclerView$p.k()) {
            i = 0;
        }
        if (!this.n.l()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (i3 != Integer.MIN_VALUE && i3 <= 0) {
            scrollBy(i, i2);
            return;
        }
        if (z) {
            int i4 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i4 |= 2;
            }
            z1(i4, 1);
        }
        this.h0.e(i, i2, i3, interpolator);
    }

    public void x() {
        if (!this.v || this.E) {
            y15.a("RV FullInvalidate");
            E();
            y15.b();
            return;
        }
        if (this.e.p()) {
            if (!this.e.o(4) || this.e.o(11)) {
                if (this.e.p()) {
                    y15.a("RV FullInvalidate");
                    E();
                    y15.b();
                    return;
                }
                return;
            }
            y15.a("RV PartialInvalidate");
            y1();
            L0();
            this.e.t();
            if (!this.x) {
                if (r0()) {
                    E();
                } else {
                    this.e.i();
                }
            }
            B1(true);
            M0();
            y15.b();
        }
    }

    public boolean x0() {
        AccessibilityManager accessibilityManager = this.C;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public void x1(int i) {
        if (this.y) {
            return;
        }
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            recyclerView$p.I1(this, this.k0, i);
        }
    }

    public final void y(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strM0 = m0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strM0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(RecyclerView$p.class);
                try {
                    constructor = clsAsSubclass.getConstructor(L0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)};
                } catch (NoSuchMethodException e) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e2) {
                        e2.initCause(e);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strM0, e2);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((RecyclerView$p) constructor.newInstance(objArr));
            } catch (ClassCastException e3) {
                g44.a(attributeSet.getPositionDescription(), ": Class is not a LayoutManager ", strM0, e3);
            } catch (ClassNotFoundException e4) {
                g44.a(attributeSet.getPositionDescription(), ": Unable to find LayoutManager ", strM0, e4);
            } catch (IllegalAccessException e5) {
                g44.a(attributeSet.getPositionDescription(), ": Cannot access non-public constructor ", strM0, e5);
            } catch (InstantiationException e6) {
                g44.a(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", strM0, e6);
            } catch (InvocationTargetException e7) {
                g44.a(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", strM0, e7);
            }
        }
    }

    public boolean y0() {
        return this.G > 0;
    }

    public void y1() {
        int i = this.w + 1;
        this.w = i;
        if (i != 1 || this.y) {
            return;
        }
        this.x = false;
    }

    public void z(int i, int i2) {
        setMeasuredDimension(RecyclerView$p.n(i, getPaddingLeft() + getPaddingRight(), va5.z(this)), RecyclerView$p.n(i2, getPaddingTop() + getPaddingBottom(), va5.y(this)));
    }

    public final boolean z0(View view, View view2, int i) {
        int i2;
        int i3;
        int i4;
        if (view2 == null || view2 == this || view2 == view || U(view2) == null) {
            return false;
        }
        if (view == null || U(view) == null) {
            return true;
        }
        this.j.set(0, 0, view.getWidth(), view.getHeight());
        this.k.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.j);
        offsetDescendantRectToMyCoords(view2, this.k);
        byte b = -1;
        int i5 = this.n.Z() == 1 ? -1 : 1;
        Rect rect = this.j;
        int i6 = rect.left;
        Rect rect2 = this.k;
        int i7 = rect2.left;
        if ((i6 < i7 || (i2 = rect.right) <= i7) && (i2 = rect.right) < rect2.right) {
            i3 = 1;
        } else {
            int i8 = rect2.right;
            i3 = ((i2 > i8 || i6 >= i8) && i6 > i7) ? -1 : 0;
        }
        int i9 = rect.top;
        int i10 = rect2.top;
        if ((i9 < i10 || (i4 = rect.bottom) <= i10) && (i4 = rect.bottom) < rect2.bottom) {
            b = 1;
        } else {
            int i11 = rect2.bottom;
            if ((i4 <= i11 && i9 < i11) || i9 <= i10) {
                b = 0;
            }
        }
        if (i == 1) {
            return b < 0 || (b == 0 && i3 * i5 < 0);
        }
        if (i == 2) {
            return b > 0 || (b == 0 && i3 * i5 > 0);
        }
        if (i == 17) {
            return i3 < 0;
        }
        if (i == 33) {
            return b < 0;
        }
        if (i == 66) {
            return i3 > 0;
        }
        if (i == 130) {
            return b > 0;
        }
        f44.a("Invalid direction: ", i, S());
        return false;
    }

    public boolean z1(int i, int i2) {
        return getScrollingChildHelper().p(i, i2);
    }

    public void J0(View view) {
    }

    public void K0(View view) {
    }

    public void P0(int i) {
    }

    @Deprecated
    public void setRecyclerListener(RecyclerView$x recyclerView$x) {
    }

    @Override // android.view.ViewGroup
    public ViewGroup$LayoutParams generateLayoutParams(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        RecyclerView$p recyclerView$p = this.n;
        if (recyclerView$p != null) {
            return recyclerView$p.F(viewGroup$LayoutParams);
        }
        ik5.a("RecyclerView has no LayoutManager", S());
        return null;
    }

    public void Q0(int i, int i2) {
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h04.a);
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}

package defpackage;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.ContextMenu$ContextMenuInfo;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View$OnCreateContextMenuListener;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.lifecycle.e;
import androidx.lifecycle.g;
import androidx.lifecycle.g$a;
import androidx.lifecycle.g$b;
import androidx.lifecycle.j;
import androidx.lifecycle.l;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import androidx.lifecycle.w$a;
import androidx.lifecycle.w$c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ws1 implements ComponentCallbacks, View$OnCreateContextMenuListener, uk2, ob5, e, yb4 {
    public static final Object e0 = new Object();
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean G;
    public ViewGroup H;
    public View I;
    public boolean J;
    public ws1$j L;
    public Handler M;
    public boolean O;
    public LayoutInflater P;
    public boolean Q;
    public String R;
    public j T;
    public ju1 U;
    public w$c W;
    public vb4 X;
    public int Y;
    public Bundle b;
    public SparseArray c;
    public Bundle d;
    public Boolean e;
    public Bundle g;
    public ws1 h;
    public int j;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public qt1 t;
    public ht1 u;
    public ws1 w;
    public int x;
    public int y;
    public String z;
    public int a = -1;
    public String f = UUID.randomUUID().toString();
    public String i = null;
    public Boolean k = null;
    public qt1 v = new rt1();
    public boolean F = true;
    public boolean K = true;
    public Runnable N = new ws1$b(this);
    public g$b S = g$b.RESUMED;
    public f33 V = new f33();
    public final AtomicInteger Z = new AtomicInteger();
    public final ArrayList c0 = new ArrayList();
    public final ws1$m d0 = new ws1$c(this);

    public ws1() {
        b0();
    }

    public static /* synthetic */ void d(ws1 ws1Var) {
        ws1Var.U.d(ws1Var.d);
        ws1Var.d = null;
    }

    public static ws1 d0(Context context, String str, Bundle bundle) {
        try {
            ws1 ws1Var = (ws1) gt1.d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return ws1Var;
            }
            bundle.setClassLoader(ws1Var.getClass().getClassLoader());
            ws1Var.C1(bundle);
            return ws1Var;
        } catch (IllegalAccessException e) {
            us1.a(str, ": make sure class name exists, is public, and has an empty constructor that is public", e);
            return null;
        } catch (InstantiationException e2) {
            us1.a(str, ": make sure class name exists, is public, and has an empty constructor that is public", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            us1.a(str, ": could not find Fragment constructor", e3);
            return null;
        } catch (InvocationTargetException e4) {
            us1.a(str, ": calling Fragment constructor caused an exception", e4);
            return null;
        }
    }

    public Object A() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return null;
        }
        return ws1_j.l;
    }

    public void A0() {
        this.G = true;
    }

    public final void A1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.c;
        if (sparseArray != null) {
            this.I.restoreHierarchyState(sparseArray);
            this.c = null;
        }
        this.G = false;
        T0(bundle);
        if (!this.G) {
            ts1.a(this, " did not call through to super.onViewStateRestored()");
        } else if (this.I != null) {
            this.U.a(g$a.ON_CREATE);
        }
    }

    public tg4 B() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return null;
        }
        ws1_j.getClass();
        return null;
    }

    public void B0() {
        this.G = true;
    }

    public void B1(int i, int i2, int i3, int i4) {
        if (this.L == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        h().c = i;
        h().d = i2;
        h().e = i3;
        h().f = i4;
    }

    public View C() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return null;
        }
        return ws1_j.s;
    }

    public LayoutInflater C0(Bundle bundle) {
        return G(bundle);
    }

    public void C1(Bundle bundle) {
        if (this.t == null || !k0()) {
            this.g = bundle;
        } else {
            uk5.a("Fragment already added and state has been saved");
        }
    }

    public final qt1 D() {
        return this.t;
    }

    public void D1(View view) {
        h().s = view;
    }

    public final Object E() {
        ht1 ht1Var = this.u;
        if (ht1Var == null) {
            return null;
        }
        return ht1Var.q();
    }

    public void E0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.G = true;
    }

    public void E1(ws1$n ws1_n) {
        Bundle bundle;
        if (this.t != null) {
            uk5.a("Fragment already added");
            return;
        }
        if (ws1_n == null || (bundle = ws1_n.a) == null) {
            bundle = null;
        }
        this.b = bundle;
    }

    public final LayoutInflater F() {
        LayoutInflater layoutInflater = this.P;
        return layoutInflater == null ? e1(null) : layoutInflater;
    }

    public void F0(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.G = true;
        ht1 ht1Var = this.u;
        Activity activityH = ht1Var == null ? null : ht1Var.h();
        if (activityH != null) {
            this.G = false;
            E0(activityH, attributeSet, bundle);
        }
    }

    public void F1(boolean z) {
        if (this.F != z) {
            this.F = z;
            if (this.E && e0() && !f0()) {
                this.u.y();
            }
        }
    }

    public LayoutInflater G(Bundle bundle) {
        ht1 ht1Var = this.u;
        if (ht1Var == null) {
            uk5.a("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        LayoutInflater layoutInflaterR = ht1Var.r();
        jj2.a(layoutInflaterR, this.v.u0());
        return layoutInflaterR;
    }

    public void G1(int i) {
        if (this.L == null && i == 0) {
            return;
        }
        h();
        this.L.g = i;
    }

    public final int H() {
        g$b g_b = this.S;
        return (g_b == g$b.INITIALIZED || this.w == null) ? g_b.ordinal() : Math.min(g_b.ordinal(), this.w.H());
    }

    public boolean H0(MenuItem menuItem) {
        return false;
    }

    public void H1(boolean z) {
        if (this.L == null) {
            return;
        }
        h().b = z;
    }

    public int I() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return 0;
        }
        return ws1_j.g;
    }

    public void I1(float f) {
        h().r = f;
    }

    public final ws1 J() {
        return this.w;
    }

    public void J0() {
        this.G = true;
    }

    public void J1(ArrayList arrayList, ArrayList arrayList2) {
        h();
        ws1$j ws1_j = this.L;
        ws1_j.h = arrayList;
        ws1_j.i = arrayList2;
    }

    public final qt1 K() {
        qt1 qt1Var = this.t;
        if (qt1Var != null) {
            return qt1Var;
        }
        em2.a("Fragment ", this, " not associated with a fragment manager.");
        return null;
    }

    public void K1(Intent intent) {
        L1(intent, null);
    }

    public boolean L() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return false;
        }
        return ws1_j.b;
    }

    public void L1(Intent intent, Bundle bundle) {
        ht1 ht1Var = this.u;
        if (ht1Var != null) {
            ht1Var.v(this, intent, -1, bundle);
        } else {
            em2.a("Fragment ", this, " not attached to Activity");
        }
    }

    public int M() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return 0;
        }
        return ws1_j.e;
    }

    public void M1(Intent intent, int i, Bundle bundle) {
        if (this.u != null) {
            K().O0(this, intent, i, bundle);
        } else {
            em2.a("Fragment ", this, " not attached to Activity");
        }
    }

    public int N() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return 0;
        }
        return ws1_j.f;
    }

    public void N1() {
        if (this.L == null || !h().t) {
            return;
        }
        if (this.u == null) {
            h().t = false;
        } else if (Looper.myLooper() != this.u.l().getLooper()) {
            this.u.l().postAtFrontOfQueue(new ws1$d(this));
        } else {
            e(true);
        }
    }

    public float O() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return 1.0f;
        }
        return ws1_j.r;
    }

    public void O0() {
        this.G = true;
    }

    public Object P() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return null;
        }
        Object obj = ws1_j.m;
        return obj == e0 ? A() : obj;
    }

    public final Resources Q() {
        return w1().getResources();
    }

    public void Q0() {
        this.G = true;
    }

    public Object R() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return null;
        }
        Object obj = ws1_j.k;
        return obj == e0 ? x() : obj;
    }

    public void R0() {
        this.G = true;
    }

    public Object S() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return null;
        }
        return ws1_j.n;
    }

    public Object T() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return null;
        }
        Object obj = ws1_j.o;
        return obj == e0 ? S() : obj;
    }

    public void T0(Bundle bundle) {
        this.G = true;
    }

    public ArrayList U() {
        ArrayList arrayList;
        ws1$j ws1_j = this.L;
        return (ws1_j == null || (arrayList = ws1_j.h) == null) ? new ArrayList() : arrayList;
    }

    public void U0(Bundle bundle) {
        this.v.Q0();
        this.a = 3;
        this.G = false;
        n0(bundle);
        if (!this.G) {
            ts1.a(this, " did not call through to super.onActivityCreated()");
        } else {
            z1();
            this.v.v();
        }
    }

    public ArrayList V() {
        ArrayList arrayList;
        ws1$j ws1_j = this.L;
        return (ws1_j == null || (arrayList = ws1_j.i) == null) ? new ArrayList() : arrayList;
    }

    public void V0() {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ws1$m) obj).a();
        }
        this.c0.clear();
        this.v.k(this.u, f(), this);
        this.a = 0;
        this.G = false;
        q0(this.u.k());
        if (!this.G) {
            ts1.a(this, " did not call through to super.onAttach()");
        } else {
            this.t.F(this);
            this.v.w();
        }
    }

    public final String W(int i) {
        return Q().getString(i);
    }

    public void W0(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public final ws1 X(boolean z) {
        String str;
        if (z) {
            bu1.g(this);
        }
        ws1 ws1Var = this.h;
        if (ws1Var != null) {
            return ws1Var;
        }
        qt1 qt1Var = this.t;
        if (qt1Var == null || (str = this.i) == null) {
            return null;
        }
        return qt1Var.c0(str);
    }

    public boolean X0(MenuItem menuItem) {
        if (this.A) {
            return false;
        }
        if (s0(menuItem)) {
            return true;
        }
        return this.v.y(menuItem);
    }

    public View Y() {
        return this.I;
    }

    public void Y0(Bundle bundle) {
        this.v.Q0();
        this.a = 1;
        this.G = false;
        this.T.a(new ws1$g(this));
        t0(bundle);
        this.Q = true;
        if (this.G) {
            this.T.h(g$a.ON_CREATE);
        } else {
            ts1.a(this, " did not call through to super.onCreate()");
        }
    }

    public uk2 Z() {
        ju1 ju1Var = this.U;
        if (ju1Var != null) {
            return ju1Var;
        }
        em2.a("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()");
        return null;
    }

    public boolean Z0(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.A) {
            return false;
        }
        if (this.E && this.F) {
            w0(menu, menuInflater);
            z = true;
        }
        return this.v.A(menu, menuInflater) | z;
    }

    public l a0() {
        return this.V;
    }

    public void a1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.v.Q0();
        this.r = true;
        this.U = new ju1(this, i(), new vs1(this));
        View viewX0 = x0(layoutInflater, viewGroup, bundle);
        this.I = viewX0;
        ju1 ju1Var = this.U;
        if (viewX0 == null) {
            if (ju1Var.c()) {
                uk5.a("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            } else {
                this.U = null;
                return;
            }
        }
        ju1Var.b();
        if (qt1.G0(3)) {
            Objects.toString(this.I);
            toString();
        }
        gc5.a(this.I, this.U);
        jc5.a(this.I, this.U);
        ic5.a(this.I, this.U);
        this.V.n(this.U);
    }

    public final void b0() {
        this.T = new j(this);
        this.X = vb4.a(this);
        this.W = null;
        if (this.c0.contains(this.d0)) {
            return;
        }
        u1(this.d0);
    }

    public void b1() {
        this.v.B();
        this.T.h(g$a.ON_DESTROY);
        this.a = 0;
        this.G = false;
        this.Q = false;
        y0();
        if (this.G) {
            return;
        }
        ts1.a(this, " did not call through to super.onDestroy()");
    }

    public void c0() {
        b0();
        this.R = this.f;
        this.f = UUID.randomUUID().toString();
        this.l = false;
        this.m = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.s = 0;
        this.t = null;
        this.v = new rt1();
        this.u = null;
        this.x = 0;
        this.y = 0;
        this.z = null;
        this.A = false;
        this.B = false;
    }

    public void c1() {
        this.v.C();
        if (this.I != null && this.U.getLifecycle().b().isAtLeast(g$b.CREATED)) {
            this.U.a(g$a.ON_DESTROY);
        }
        this.a = 1;
        this.G = false;
        A0();
        if (!this.G) {
            ts1.a(this, " did not call through to super.onDestroyView()");
        } else {
            tm2.b(this).c();
            this.r = false;
        }
    }

    public void d1() {
        this.a = -1;
        this.G = false;
        B0();
        this.P = null;
        if (!this.G) {
            ts1.a(this, " did not call through to super.onDetach()");
        } else {
            if (this.v.F0()) {
                return;
            }
            this.v.B();
            this.v = new rt1();
        }
    }

    public void e(boolean z) {
        ViewGroup viewGroup;
        qt1 qt1Var;
        ws1$j ws1_j = this.L;
        if (ws1_j != null) {
            ws1_j.t = false;
        }
        if (this.I == null || (viewGroup = this.H) == null || (qt1Var = this.t) == null) {
            return;
        }
        sk4 sk4VarP = sk4.p(viewGroup, qt1Var);
        sk4VarP.r();
        if (z) {
            this.u.l().post(new ws1$e(this, sk4VarP));
        } else {
            sk4VarP.i();
        }
        Handler handler = this.M;
        if (handler != null) {
            handler.removeCallbacks(this.N);
            this.M = null;
        }
    }

    public final boolean e0() {
        return this.u != null && this.l;
    }

    public LayoutInflater e1(Bundle bundle) {
        LayoutInflater layoutInflaterC0 = C0(bundle);
        this.P = layoutInflaterC0;
        return layoutInflaterC0;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public dt1 f() {
        return new ws1$f(this);
    }

    public final boolean f0() {
        if (this.A) {
            return true;
        }
        qt1 qt1Var = this.t;
        return qt1Var != null && qt1Var.J0(this.w);
    }

    public void f1() {
        onLowMemory();
    }

    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.x));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.y));
        printWriter.print(" mTag=");
        printWriter.println(this.z);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.a);
        printWriter.print(" mWho=");
        printWriter.print(this.f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.s);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.l);
        printWriter.print(" mRemoving=");
        printWriter.print(this.m);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.o);
        printWriter.print(" mInLayout=");
        printWriter.println(this.p);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.A);
        printWriter.print(" mDetached=");
        printWriter.print(this.B);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.F);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.E);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.C);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.K);
        if (this.t != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.t);
        }
        if (this.u != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.u);
        }
        if (this.w != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.w);
        }
        if (this.g != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.g);
        }
        if (this.b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.b);
        }
        if (this.c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.c);
        }
        if (this.d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.d);
        }
        ws1 ws1VarX = X(false);
        if (ws1VarX != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(ws1VarX);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.j);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(L());
        if (w() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(w());
        }
        if (z() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(z());
        }
        if (M() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(M());
        }
        if (N() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(N());
        }
        if (this.H != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.H);
        }
        if (this.I != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.I);
        }
        if (s() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(s());
        }
        if (v() != null) {
            tm2.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.v + ":");
        this.v.U(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public final boolean g0() {
        return this.s > 0;
    }

    public void g1(boolean z) {
        G0(z);
    }

    @Override // defpackage.uk2
    public g getLifecycle() {
        return this.T;
    }

    public final ws1$j h() {
        ws1$j ws1_j = this.L;
        if (ws1_j != null) {
            return ws1_j;
        }
        ws1$j ws1_j2 = new ws1$j();
        this.L = ws1_j2;
        return ws1_j2;
    }

    public final boolean h0() {
        if (!this.F) {
            return false;
        }
        qt1 qt1Var = this.t;
        return qt1Var == null || qt1Var.K0(this.w);
    }

    public boolean h1(MenuItem menuItem) {
        if (this.A) {
            return false;
        }
        if (this.E && this.F && H0(menuItem)) {
            return true;
        }
        return this.v.H(menuItem);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @Override // defpackage.ob5
    public nb5 i() {
        if (this.t == null) {
            uk5.a("Can't access ViewModels from detached fragment");
            return null;
        }
        if (H() != g$b.INITIALIZED.ordinal()) {
            return this.t.B0(this);
        }
        uk5.a("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        return null;
    }

    public boolean i0() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return false;
        }
        return ws1_j.t;
    }

    public void i1(Menu menu) {
        if (this.A) {
            return;
        }
        if (this.E && this.F) {
            I0(menu);
        }
        this.v.I(menu);
    }

    @Override // defpackage.yb4
    public final tb4 j() {
        return this.X.b();
    }

    public final boolean j0() {
        return this.m;
    }

    public void j1() {
        this.v.K();
        if (this.I != null) {
            this.U.a(g$a.ON_PAUSE);
        }
        this.T.h(g$a.ON_PAUSE);
        this.a = 6;
        this.G = false;
        J0();
        if (this.G) {
            return;
        }
        ts1.a(this, " did not call through to super.onPause()");
    }

    public ws1 k(String str) {
        return str.equals(this.f) ? this : this.v.g0(str);
    }

    public final boolean k0() {
        qt1 qt1Var = this.t;
        if (qt1Var == null) {
            return false;
        }
        return qt1Var.N0();
    }

    public void k1(boolean z) {
        K0(z);
    }

    public String l() {
        return "fragment_" + this.f + "_rq#" + this.Z.getAndIncrement();
    }

    public final boolean l0() {
        View view;
        return (!e0() || f0() || (view = this.I) == null || view.getWindowToken() == null || this.I.getVisibility() != 0) ? false : true;
    }

    public boolean l1(Menu menu) {
        boolean z = false;
        if (this.A) {
            return false;
        }
        if (this.E && this.F) {
            L0(menu);
            z = true;
        }
        return this.v.M(menu) | z;
    }

    public final bt1 m() {
        ht1 ht1Var = this.u;
        if (ht1Var == null) {
            return null;
        }
        return (bt1) ht1Var.h();
    }

    public void m0() {
        this.v.Q0();
    }

    public void m1() {
        boolean zL0 = this.t.L0(this);
        Boolean bool = this.k;
        if (bool == null || bool.booleanValue() != zL0) {
            this.k = Boolean.valueOf(zL0);
            M0(zL0);
            this.v.N();
        }
    }

    public boolean n() {
        Boolean bool;
        ws1$j ws1_j = this.L;
        if (ws1_j == null || (bool = ws1_j.q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void n0(Bundle bundle) {
        this.G = true;
    }

    public void n1() {
        this.v.Q0();
        this.v.Y(true);
        this.a = 7;
        this.G = false;
        O0();
        if (!this.G) {
            ts1.a(this, " did not call through to super.onResume()");
            return;
        }
        j jVar = this.T;
        g$a g_a = g$a.ON_RESUME;
        jVar.h(g_a);
        if (this.I != null) {
            this.U.a(g_a);
        }
        this.v.O();
    }

    public boolean o() {
        Boolean bool;
        ws1$j ws1_j = this.L;
        if (ws1_j == null || (bool = ws1_j.p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void o0(int i, int i2, Intent intent) {
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void o1(Bundle bundle) {
        P0(bundle);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.G = true;
    }

    @Override // android.view.View$OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu$ContextMenuInfo contextMenu$ContextMenuInfo) {
        v1().onCreateContextMenu(contextMenu, view, contextMenu$ContextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.G = true;
    }

    public void p0(Activity activity) {
        this.G = true;
    }

    public void p1() {
        this.v.Q0();
        this.v.Y(true);
        this.a = 5;
        this.G = false;
        Q0();
        if (!this.G) {
            ts1.a(this, " did not call through to super.onStart()");
            return;
        }
        j jVar = this.T;
        g$a g_a = g$a.ON_START;
        jVar.h(g_a);
        if (this.I != null) {
            this.U.a(g_a);
        }
        this.v.P();
    }

    @Override // androidx.lifecycle.e
    public w$c q() {
        Application application = null;
        if (this.t == null) {
            uk5.a("Can't access ViewModels from detached fragment");
            return null;
        }
        w$c w_c = this.W;
        if (w_c != null) {
            return w_c;
        }
        for (Context applicationContext = w1().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
        }
        if (application == null && qt1.G0(3)) {
            Objects.toString(w1().getApplicationContext());
        }
        u uVar = new u(application, this, t());
        this.W = uVar;
        return uVar;
    }

    public void q0(Context context) {
        this.G = true;
        ht1 ht1Var = this.u;
        Activity activityH = ht1Var == null ? null : ht1Var.h();
        if (activityH != null) {
            this.G = false;
            p0(activityH);
        }
    }

    public void q1() {
        this.v.R();
        if (this.I != null) {
            this.U.a(g$a.ON_STOP);
        }
        this.T.h(g$a.ON_STOP);
        this.a = 4;
        this.G = false;
        R0();
        if (this.G) {
            return;
        }
        ts1.a(this, " did not call through to super.onStop()");
    }

    @Override // androidx.lifecycle.e
    public kl0 r() {
        Application application;
        Context applicationContext = w1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && qt1.G0(3)) {
            Objects.toString(w1().getApplicationContext());
        }
        e33 e33Var = new e33();
        if (application != null) {
            e33Var.c(w$a.h, application);
        }
        e33Var.c(t.a, this);
        e33Var.c(t.b, this);
        if (t() != null) {
            e33Var.c(t.c, t());
        }
        return e33Var;
    }

    public void r1() {
        Bundle bundle = this.b;
        S0(this.I, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.v.S();
    }

    public View s() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return null;
        }
        return ws1_j.a;
    }

    public boolean s0(MenuItem menuItem) {
        return false;
    }

    public final d3 s1(x2 x2Var, dw1 dw1Var, w2 w2Var) {
        if (this.a > 1) {
            em2.a("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
            return null;
        }
        AtomicReference atomicReference = new AtomicReference();
        u1(new ws1$i(this, dw1Var, atomicReference, x2Var, w2Var));
        return new ws1$a(this, atomicReference, x2Var);
    }

    public void startActivityForResult(Intent intent, int i) {
        M1(intent, i, null);
    }

    public final Bundle t() {
        return this.g;
    }

    public void t0(Bundle bundle) {
        this.G = true;
        y1();
        if (this.v.M0(1)) {
            return;
        }
        this.v.z();
    }

    public final d3 t1(x2 x2Var, w2 w2Var) {
        return s1(x2Var, new ws1$h(this), w2Var);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f);
        if (this.x != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.x));
        }
        if (this.z != null) {
            sb.append(" tag=");
            sb.append(this.z);
        }
        sb.append(")");
        return sb.toString();
    }

    public final qt1 u() {
        if (this.u != null) {
            return this.v;
        }
        em2.a("Fragment ", this, " has not been attached yet.");
        return null;
    }

    public Animation u0(int i, boolean z, int i2) {
        return null;
    }

    public final void u1(ws1$m ws1_m) {
        if (this.a >= 0) {
            ws1_m.a();
        } else {
            this.c0.add(ws1_m);
        }
    }

    public Context v() {
        ht1 ht1Var = this.u;
        if (ht1Var == null) {
            return null;
        }
        return ht1Var.k();
    }

    public Animator v0(int i, boolean z, int i2) {
        return null;
    }

    public final bt1 v1() {
        bt1 bt1VarM = m();
        if (bt1VarM != null) {
            return bt1VarM;
        }
        em2.a("Fragment ", this, " not attached to an activity.");
        return null;
    }

    public int w() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return 0;
        }
        return ws1_j.c;
    }

    public final Context w1() {
        Context contextV = v();
        if (contextV != null) {
            return contextV;
        }
        em2.a("Fragment ", this, " not attached to a context.");
        return null;
    }

    public Object x() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return null;
        }
        return ws1_j.j;
    }

    public View x0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = this.Y;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    public final View x1() {
        View viewY = Y();
        if (viewY != null) {
            return viewY;
        }
        em2.a("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView().");
        return null;
    }

    public tg4 y() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return null;
        }
        ws1_j.getClass();
        return null;
    }

    public void y0() {
        this.G = true;
    }

    public void y1() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.v.d1(bundle);
        this.v.z();
    }

    public int z() {
        ws1$j ws1_j = this.L;
        if (ws1_j == null) {
            return 0;
        }
        return ws1_j.d;
    }

    public final void z1() {
        if (qt1.G0(3)) {
            toString();
        }
        if (this.I != null) {
            Bundle bundle = this.b;
            A1(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.b = null;
    }

    public void z0() {
    }

    public void D0(boolean z) {
    }

    public void G0(boolean z) {
    }

    public void I0(Menu menu) {
    }

    public void K0(boolean z) {
    }

    public void L0(Menu menu) {
    }

    public void M0(boolean z) {
    }

    public void P0(Bundle bundle) {
    }

    public void r0(ws1 ws1Var) {
    }

    public void S0(View view, Bundle bundle) {
    }

    public void w0(Menu menu, MenuInflater menuInflater) {
    }

    public void N0(int i, String[] strArr, int[] iArr) {
    }
}

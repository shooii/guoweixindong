package defpackage;

import android.app.Activity;
import android.content.res.Resources$NotFoundException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yt1 {
    public final jt1 a;
    public final zt1 b;
    public final ws1 c;
    public boolean d = false;
    public int e = -1;

    public yt1(jt1 jt1Var, zt1 zt1Var, ClassLoader classLoader, gt1 gt1Var, Bundle bundle) {
        this.a = jt1Var;
        this.b = zt1Var;
        ws1 ws1VarA = ((wt1) bundle.getParcelable("state")).a(gt1Var, classLoader);
        this.c = ws1VarA;
        ws1VarA.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        ws1VarA.C1(bundle2);
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + ws1VarA);
        }
    }

    public void a() {
        if (qt1.G0(3)) {
            Objects.toString(this.c);
        }
        Bundle bundle = this.c.b;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.c.U0(bundle2);
        this.a.a(this.c, bundle2, false);
    }

    public void b() {
        ws1 ws1VarI0 = qt1.i0(this.c.H);
        ws1 ws1VarJ = this.c.J();
        if (ws1VarI0 != null && !ws1VarI0.equals(ws1VarJ)) {
            ws1 ws1Var = this.c;
            bu1.i(ws1Var, ws1VarI0, ws1Var.y);
        }
        int iJ = this.b.j(this.c);
        ws1 ws1Var2 = this.c;
        ws1Var2.H.addView(ws1Var2.I, iJ);
    }

    public void c() {
        if (qt1.G0(3)) {
            Objects.toString(this.c);
        }
        ws1 ws1Var = this.c;
        ws1 ws1Var2 = ws1Var.h;
        yt1 yt1VarN = null;
        if (ws1Var2 != null) {
            yt1 yt1VarN2 = this.b.n(ws1Var2.f);
            ws1 ws1Var3 = this.c;
            if (yt1VarN2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(ws1Var3);
                ws1 ws1Var4 = this.c.h;
                sb.append(" declared target fragment ");
                sb.append(ws1Var4);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            ws1Var3.i = ws1Var3.h.f;
            ws1Var3.h = null;
            yt1VarN = yt1VarN2;
        } else {
            String str = ws1Var.i;
            if (str != null && (yt1VarN = this.b.n(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(this.c);
                String str2 = this.c.i;
                sb2.append(" declared target fragment ");
                sb2.append(str2);
                sb2.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb2.toString());
            }
        }
        if (yt1VarN != null) {
            yt1VarN.m();
        }
        ws1 ws1Var5 = this.c;
        ws1Var5.u = ws1Var5.t.t0();
        ws1 ws1Var6 = this.c;
        ws1Var6.w = ws1Var6.t.w0();
        this.a.g(this.c, false);
        this.c.V0();
        this.a.b(this.c, false);
    }

    public int d() {
        ws1 ws1Var = this.c;
        if (ws1Var.t == null) {
            return ws1Var.a;
        }
        int iMin = this.e;
        int i = yt1$b.a[ws1Var.S.ordinal()];
        if (i != 1) {
            if (i == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i != 3) {
                iMin = i != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        ws1 ws1Var2 = this.c;
        if (ws1Var2.o) {
            boolean z = ws1Var2.p;
            int i2 = this.e;
            if (z) {
                iMin = Math.max(i2, 2);
                View view = this.c.I;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = i2 < 4 ? Math.min(iMin, ws1Var2.a) : Math.min(iMin, 1);
            }
        }
        if (!this.c.l) {
            iMin = Math.min(iMin, 1);
        }
        ws1 ws1Var3 = this.c;
        ViewGroup viewGroup = ws1Var3.H;
        sk4$c$a sk4_c_aN = viewGroup != null ? sk4.p(viewGroup, ws1Var3.K()).n(this) : null;
        if (sk4_c_aN == sk4$c$a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (sk4_c_aN == sk4$c$a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            ws1 ws1Var4 = this.c;
            if (ws1Var4.m) {
                iMin = ws1Var4.g0() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        ws1 ws1Var5 = this.c;
        if (ws1Var5.J && ws1Var5.a < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.c);
        }
        return iMin;
    }

    public void e() {
        if (qt1.G0(3)) {
            Objects.toString(this.c);
        }
        Bundle bundle = this.c.b;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        ws1 ws1Var = this.c;
        if (ws1Var.Q) {
            ws1Var.a = 1;
            ws1Var.y1();
        } else {
            this.a.h(ws1Var, bundle2, false);
            this.c.Y0(bundle2);
            this.a.c(this.c, bundle2, false);
        }
    }

    public void f() {
        String resourceName;
        if (this.c.o) {
            return;
        }
        if (qt1.G0(3)) {
            Objects.toString(this.c);
        }
        Bundle bundle = this.c.b;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterE1 = this.c.e1(bundle2);
        ws1 ws1Var = this.c;
        ViewGroup viewGroup2 = ws1Var.H;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = ws1Var.y;
            if (i != 0) {
                if (i == -1) {
                    s84.a("Cannot create fragment ", this.c, " for a container view with no id");
                    return;
                }
                viewGroup = (ViewGroup) ws1Var.t.o0().d(this.c.y);
                if (viewGroup == null) {
                    ws1 ws1Var2 = this.c;
                    if (!ws1Var2.q) {
                        try {
                            resourceName = ws1Var2.Q().getResourceName(this.c.y);
                        } catch (Resources$NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.c.y) + " (" + resourceName + ") for fragment " + this.c);
                    }
                } else if (!(viewGroup instanceof et1)) {
                    bu1.h(this.c, viewGroup);
                }
            }
        }
        ws1 ws1Var3 = this.c;
        ws1Var3.H = viewGroup;
        ws1Var3.a1(layoutInflaterE1, viewGroup, bundle2);
        if (this.c.I != null) {
            if (qt1.G0(3)) {
                Objects.toString(this.c);
            }
            this.c.I.setSaveFromParentEnabled(false);
            ws1 ws1Var4 = this.c;
            ws1Var4.I.setTag(m14.a, ws1Var4);
            if (viewGroup != null) {
                b();
            }
            ws1 ws1Var5 = this.c;
            if (ws1Var5.A) {
                ws1Var5.I.setVisibility(8);
            }
            boolean zN = va5.N(this.c.I);
            ws1 ws1Var6 = this.c;
            if (zN) {
                va5.a0(ws1Var6.I);
            } else {
                View view = ws1Var6.I;
                view.addOnAttachStateChangeListener(new yt1$a(this, view));
            }
            this.c.r1();
            jt1 jt1Var = this.a;
            ws1 ws1Var7 = this.c;
            jt1Var.m(ws1Var7, ws1Var7.I, bundle2, false);
            int visibility = this.c.I.getVisibility();
            this.c.I1(this.c.I.getAlpha());
            ws1 ws1Var8 = this.c;
            if (ws1Var8.H != null && visibility == 0) {
                View viewFindFocus = ws1Var8.I.findFocus();
                if (viewFindFocus != null) {
                    this.c.D1(viewFindFocus);
                    if (qt1.G0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.c);
                    }
                }
                this.c.I.setAlpha(BitmapDescriptorFactory.HUE_RED);
            }
        }
        this.c.a = 2;
    }

    public void g() {
        ws1 ws1VarF;
        if (qt1.G0(3)) {
            Objects.toString(this.c);
        }
        ws1 ws1Var = this.c;
        boolean zIsChangingConfigurations = true;
        boolean z = ws1Var.m && !ws1Var.g0();
        if (z) {
            ws1 ws1Var2 = this.c;
            if (!ws1Var2.n) {
                this.b.B(ws1Var2.f, null);
            }
        }
        if (!z && !this.b.p().m(this.c)) {
            String str = this.c.i;
            if (str != null && (ws1VarF = this.b.f(str)) != null && ws1VarF.C) {
                this.c.h = ws1VarF;
            }
            this.c.a = 0;
            return;
        }
        ht1 ht1Var = this.c.u;
        if (ht1Var instanceof ob5) {
            zIsChangingConfigurations = this.b.p().j();
        } else if (ht1Var.k() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) ht1Var.k()).isChangingConfigurations();
        }
        if ((z && !this.c.n) || zIsChangingConfigurations) {
            this.b.p().b(this.c, false);
        }
        this.c.b1();
        this.a.d(this.c, false);
        for (yt1 yt1Var : this.b.k()) {
            if (yt1Var != null) {
                ws1 ws1VarK = yt1Var.k();
                if (this.c.f.equals(ws1VarK.i)) {
                    ws1VarK.h = this.c;
                    ws1VarK.i = null;
                }
            }
        }
        ws1 ws1Var3 = this.c;
        String str2 = ws1Var3.i;
        if (str2 != null) {
            ws1Var3.h = this.b.f(str2);
        }
        this.b.s(this);
    }

    public void h() {
        View view;
        if (qt1.G0(3)) {
            Objects.toString(this.c);
        }
        ws1 ws1Var = this.c;
        ViewGroup viewGroup = ws1Var.H;
        if (viewGroup != null && (view = ws1Var.I) != null) {
            viewGroup.removeView(view);
        }
        this.c.c1();
        this.a.n(this.c, false);
        ws1 ws1Var2 = this.c;
        ws1Var2.H = null;
        ws1Var2.I = null;
        ws1Var2.U = null;
        ws1Var2.V.n(null);
        this.c.p = false;
    }

    public void i() {
        if (qt1.G0(3)) {
            Objects.toString(this.c);
        }
        this.c.d1();
        this.a.e(this.c, false);
        ws1 ws1Var = this.c;
        ws1Var.a = -1;
        ws1Var.u = null;
        ws1Var.w = null;
        ws1Var.t = null;
        if ((!ws1Var.m || ws1Var.g0()) && !this.b.p().m(this.c)) {
            return;
        }
        if (qt1.G0(3)) {
            Objects.toString(this.c);
        }
        this.c.c0();
    }

    public void j() {
        ws1 ws1Var = this.c;
        if (ws1Var.o && ws1Var.p && !ws1Var.r) {
            if (qt1.G0(3)) {
                Objects.toString(this.c);
            }
            Bundle bundle = this.c.b;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            ws1 ws1Var2 = this.c;
            ws1Var2.a1(ws1Var2.e1(bundle2), null, bundle2);
            View view = this.c.I;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                ws1 ws1Var3 = this.c;
                ws1Var3.I.setTag(m14.a, ws1Var3);
                ws1 ws1Var4 = this.c;
                if (ws1Var4.A) {
                    ws1Var4.I.setVisibility(8);
                }
                this.c.r1();
                jt1 jt1Var = this.a;
                ws1 ws1Var5 = this.c;
                jt1Var.m(ws1Var5, ws1Var5.I, bundle2, false);
                this.c.a = 2;
            }
        }
    }

    public ws1 k() {
        return this.c;
    }

    public final boolean l(View view) {
        if (view == this.c.I) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.c.I) {
                return true;
            }
        }
        return false;
    }

    public void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.d) {
            if (qt1.G0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z = false;
            while (true) {
                int iD = d();
                ws1 ws1Var = this.c;
                int i = ws1Var.a;
                if (iD == i) {
                    if (!z && i == -1 && ws1Var.m && !ws1Var.g0() && !this.c.n) {
                        if (qt1.G0(3)) {
                            Objects.toString(this.c);
                        }
                        this.b.p().b(this.c, true);
                        this.b.s(this);
                        if (qt1.G0(3)) {
                            Objects.toString(this.c);
                        }
                        this.c.c0();
                    }
                    ws1 ws1Var2 = this.c;
                    if (ws1Var2.O) {
                        if (ws1Var2.I != null && (viewGroup = ws1Var2.H) != null) {
                            sk4 sk4VarP = sk4.p(viewGroup, ws1Var2.K());
                            if (this.c.A) {
                                sk4VarP.e(this);
                            } else {
                                sk4VarP.g(this);
                            }
                        }
                        ws1 ws1Var3 = this.c;
                        qt1 qt1Var = ws1Var3.t;
                        if (qt1Var != null) {
                            qt1Var.E0(ws1Var3);
                        }
                        ws1 ws1Var4 = this.c;
                        ws1Var4.O = false;
                        ws1Var4.D0(ws1Var4.A);
                        this.c.v.G();
                    }
                    return;
                }
                if (iD <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (ws1Var.n && this.b.q(ws1Var.f) == null) {
                                this.b.B(this.c.f, r());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.c.a = 1;
                            break;
                        case 2:
                            ws1Var.p = false;
                            ws1Var.a = 2;
                            break;
                        case 3:
                            if (qt1.G0(3)) {
                                Objects.toString(this.c);
                            }
                            ws1 ws1Var5 = this.c;
                            if (ws1Var5.n) {
                                this.b.B(ws1Var5.f, r());
                            } else if (ws1Var5.I != null && ws1Var5.c == null) {
                                s();
                            }
                            ws1 ws1Var6 = this.c;
                            if (ws1Var6.I != null && (viewGroup2 = ws1Var6.H) != null) {
                                sk4.p(viewGroup2, ws1Var6.K()).f(this);
                            }
                            this.c.a = 3;
                            break;
                        case 4:
                            v();
                            break;
                        case 5:
                            ws1Var.a = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (ws1Var.I != null && (viewGroup3 = ws1Var.H) != null) {
                                sk4.p(viewGroup3, ws1Var.K()).d(sk4$c$b.from(this.c.I.getVisibility()), this);
                            }
                            this.c.a = 4;
                            break;
                        case 5:
                            u();
                            break;
                        case 6:
                            ws1Var.a = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z = true;
            }
        } finally {
            this.d = false;
        }
    }

    public void n() {
        if (qt1.G0(3)) {
            Objects.toString(this.c);
        }
        this.c.j1();
        this.a.f(this.c, false);
    }

    public void o(ClassLoader classLoader) {
        Bundle bundle = this.c.b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.c.b.getBundle("savedInstanceState") == null) {
            this.c.b.putBundle("savedInstanceState", new Bundle());
        }
        ws1 ws1Var = this.c;
        ws1Var.c = ws1Var.b.getSparseParcelableArray("viewState");
        ws1 ws1Var2 = this.c;
        ws1Var2.d = ws1Var2.b.getBundle("viewRegistryState");
        wt1 wt1Var = (wt1) this.c.b.getParcelable("state");
        if (wt1Var != null) {
            ws1 ws1Var3 = this.c;
            ws1Var3.i = wt1Var.l;
            ws1Var3.j = wt1Var.m;
            Boolean bool = ws1Var3.e;
            if (bool != null) {
                ws1Var3.K = bool.booleanValue();
                this.c.e = null;
            } else {
                ws1Var3.K = wt1Var.n;
            }
        }
        ws1 ws1Var4 = this.c;
        if (ws1Var4.K) {
            return;
        }
        ws1Var4.J = true;
    }

    public void p() {
        if (qt1.G0(3)) {
            Objects.toString(this.c);
        }
        View viewC = this.c.C();
        if (viewC != null && l(viewC)) {
            boolean zRequestFocus = viewC.requestFocus();
            if (qt1.G0(2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(viewC);
                sb.append(" ");
                sb.append(zRequestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.c);
                sb.append(" resulting in focused view ");
                sb.append(this.c.I.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.c.D1(null);
        this.c.n1();
        this.a.i(this.c, false);
        this.b.B(this.c.f, null);
        ws1 ws1Var = this.c;
        ws1Var.b = null;
        ws1Var.c = null;
        ws1Var.d = null;
    }

    public ws1$n q() {
        if (this.c.a > -1) {
            return new ws1$n(r());
        }
        return null;
    }

    public Bundle r() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        ws1 ws1Var = this.c;
        if (ws1Var.a == -1 && (bundle = ws1Var.b) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new wt1(this.c));
        if (this.c.a > -1) {
            Bundle bundle3 = new Bundle();
            this.c.o1(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.a.j(this.c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.c.X.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleF1 = this.c.v.f1();
            if (!bundleF1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleF1);
            }
            if (this.c.I != null) {
                s();
            }
            SparseArray<? extends Parcelable> sparseArray = this.c.c;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.c.d;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.c.g;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public void s() {
        if (this.c.I == null) {
            return;
        }
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.c + " with view " + this.c.I);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.c.I.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.c.c = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.c.U.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.c.d = bundle;
    }

    public void t(int i) {
        this.e = i;
    }

    public void u() {
        if (qt1.G0(3)) {
            Objects.toString(this.c);
        }
        this.c.p1();
        this.a.k(this.c, false);
    }

    public void v() {
        if (qt1.G0(3)) {
            Objects.toString(this.c);
        }
        this.c.q1();
        this.a.l(this.c, false);
    }

    public yt1(jt1 jt1Var, zt1 zt1Var, ws1 ws1Var) {
        this.a = jt1Var;
        this.b = zt1Var;
        this.c = ws1Var;
    }

    public yt1(jt1 jt1Var, zt1 zt1Var, ws1 ws1Var, Bundle bundle) {
        this.a = jt1Var;
        this.b = zt1Var;
        this.c = ws1Var;
        ws1Var.c = null;
        ws1Var.d = null;
        ws1Var.s = 0;
        ws1Var.p = false;
        ws1Var.l = false;
        ws1 ws1Var2 = ws1Var.h;
        ws1Var.i = ws1Var2 != null ? ws1Var2.f : null;
        ws1Var.h = null;
        ws1Var.b = bundle;
        ws1Var.g = bundle.getBundle("arguments");
    }
}

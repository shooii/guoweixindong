package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater$Factory2;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.g$b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class qt1 {
    public static boolean S = false;
    public d3 D;
    public d3 E;
    public d3 F;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public ArrayList M;
    public ArrayList N;
    public ArrayList O;
    public tt1 P;
    public bu1$c Q;
    public boolean b;
    public ArrayList d;
    public ArrayList e;
    public fl3 g;
    public ArrayList m;
    public ht1 v;
    public dt1 w;
    public ws1 x;
    public ws1 y;
    public final ArrayList a = new ArrayList();
    public final zt1 c = new zt1();
    public final it1 f = new it1(this);
    public final el3 h = new qt1$b(this, false);
    public final AtomicInteger i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());
    public final Map k = Collections.synchronizedMap(new HashMap());
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final jt1 n = new jt1(this);
    public final CopyOnWriteArrayList o = new CopyOnWriteArrayList();
    public final yj0 p = new lt1(this);
    public final yj0 q = new mt1(this);
    public final yj0 r = new nt1(this);
    public final yj0 s = new ot1(this);
    public final bx2 t = new qt1$c(this);
    public int u = -1;
    public gt1 z = null;
    public gt1 A = new qt1$d(this);
    public uk4 B = null;
    public uk4 C = new qt1$e(this);
    public ArrayDeque G = new ArrayDeque();
    public Runnable R = new qt1$f(this);

    public static ws1 A0(View view) {
        Object tag = view.getTag(m14.a);
        if (tag instanceof ws1) {
            return (ws1) tag;
        }
        return null;
    }

    public static boolean G0(int i) {
        return S || Log.isLoggable("FragmentManager", i);
    }

    public static /* synthetic */ void a(qt1 qt1Var, Integer num) {
        if (qt1Var.I0() && num.intValue() == 80) {
            qt1Var.D(false);
        }
    }

    public static void a0(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        while (i < i2) {
            cm cmVar = (cm) arrayList.get(i);
            if (((Boolean) arrayList2.get(i)).booleanValue()) {
                cmVar.t(-1);
                cmVar.y();
            } else {
                cmVar.t(1);
                cmVar.x();
            }
            i++;
        }
    }

    public static /* synthetic */ Bundle b(qt1 qt1Var) {
        return qt1Var.f1();
    }

    public static /* synthetic */ void c(qt1 qt1Var, jt3 jt3Var) {
        if (qt1Var.I0()) {
            qt1Var.L(jt3Var.a(), false);
        }
    }

    public static /* synthetic */ void d(qt1 qt1Var, a33 a33Var) {
        if (qt1Var.I0()) {
            qt1Var.E(a33Var.a(), false);
        }
    }

    public static /* synthetic */ void e(qt1 qt1Var, Configuration configuration) {
        if (qt1Var.I0()) {
            qt1Var.x(configuration, false);
        }
    }

    public static int e1(int i) {
        if (i == 4097) {
            return 8194;
        }
        if (i == 8194) {
            return 4097;
        }
        if (i == 8197) {
            return 4100;
        }
        if (i != 4099) {
            return i != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    public static /* synthetic */ zt1 f(qt1 qt1Var) {
        return qt1Var.c;
    }

    public static qt1 h0(View view) {
        bt1 bt1Var;
        ws1 ws1VarI0 = i0(view);
        if (ws1VarI0 != null) {
            if (ws1VarI0.e0()) {
                return ws1VarI0.u();
            }
            kt1.a("The Fragment ", ws1VarI0, " that owns View ", view, " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            return null;
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                bt1Var = null;
                break;
            }
            if (context instanceof bt1) {
                bt1Var = (bt1) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (bt1Var != null) {
            return bt1Var.c0();
        }
        em2.a("View ", view, " is not within a subclass of FragmentActivity.");
        return null;
    }

    public static ws1 i0(View view) {
        while (view != null) {
            ws1 ws1VarA0 = A0(view);
            if (ws1VarA0 != null) {
                return ws1VarA0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    public boolean A(Menu menu, MenuInflater menuInflater) {
        if (this.u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (ws1 ws1Var : this.c.o()) {
            if (ws1Var != null && K0(ws1Var) && ws1Var.Z0(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(ws1Var);
                z = true;
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                ws1 ws1Var2 = (ws1) this.e.get(i);
                if (arrayList == null || !arrayList.contains(ws1Var2)) {
                    ws1Var2.z0();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public void B() {
        this.K = true;
        Y(true);
        V();
        q();
        Q(-1);
        Object obj = this.v;
        if (obj instanceof nm3) {
            ((nm3) obj).u(this.q);
        }
        Object obj2 = this.v;
        if (obj2 instanceof sl3) {
            ((sl3) obj2).x(this.p);
        }
        Object obj3 = this.v;
        if (obj3 instanceof am3) {
            ((am3) obj3).n(this.r);
        }
        Object obj4 = this.v;
        if (obj4 instanceof em3) {
            ((em3) obj4).z(this.s);
        }
        Object obj5 = this.v;
        if ((obj5 instanceof uw2) && this.x == null) {
            ((uw2) obj5).w(this.t);
        }
        this.v = null;
        this.w = null;
        this.x = null;
        if (this.g != null) {
            this.h.h();
            this.g = null;
        }
        d3 d3Var = this.D;
        if (d3Var != null) {
            d3Var.c();
            this.E.c();
            this.F.c();
        }
    }

    public nb5 B0(ws1 ws1Var) {
        return this.P.i(ws1Var);
    }

    public void C() {
        Q(1);
    }

    public void C0() {
        Y(true);
        if (this.h.g()) {
            U0();
        } else {
            this.g.k();
        }
    }

    public void D(boolean z) {
        if (z && (this.v instanceof nm3)) {
            o1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (ws1 ws1Var : this.c.o()) {
            if (ws1Var != null) {
                ws1Var.f1();
                if (z) {
                    ws1Var.v.D(true);
                }
            }
        }
    }

    public void D0(ws1 ws1Var) {
        if (G0(2)) {
            Log.v("FragmentManager", "hide: " + ws1Var);
        }
        if (ws1Var.A) {
            return;
        }
        ws1Var.A = true;
        ws1Var.O = true ^ ws1Var.O;
        l1(ws1Var);
    }

    public void E(boolean z, boolean z2) {
        if (z2 && (this.v instanceof am3)) {
            o1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (ws1 ws1Var : this.c.o()) {
            if (ws1Var != null) {
                ws1Var.g1(z);
                if (z2) {
                    ws1Var.v.E(z, true);
                }
            }
        }
    }

    public void E0(ws1 ws1Var) {
        if (ws1Var.l && H0(ws1Var)) {
            this.H = true;
        }
    }

    public void F(ws1 ws1Var) {
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((ut1) it.next()).a(this, ws1Var);
        }
    }

    public boolean F0() {
        return this.K;
    }

    public void G() {
        for (ws1 ws1Var : this.c.l()) {
            if (ws1Var != null) {
                ws1Var.D0(ws1Var.f0());
                ws1Var.v.G();
            }
        }
    }

    public boolean H(MenuItem menuItem) {
        if (this.u < 1) {
            return false;
        }
        for (ws1 ws1Var : this.c.o()) {
            if (ws1Var != null && ws1Var.h1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean H0(ws1 ws1Var) {
        return (ws1Var.E && ws1Var.F) || ws1Var.v.n();
    }

    public void I(Menu menu) {
        if (this.u < 1) {
            return;
        }
        for (ws1 ws1Var : this.c.o()) {
            if (ws1Var != null) {
                ws1Var.i1(menu);
            }
        }
    }

    public final boolean I0() {
        ws1 ws1Var = this.x;
        if (ws1Var == null) {
            return true;
        }
        return ws1Var.e0() && this.x.K().I0();
    }

    public final void J(ws1 ws1Var) {
        if (ws1Var == null || !ws1Var.equals(c0(ws1Var.f))) {
            return;
        }
        ws1Var.m1();
    }

    public boolean J0(ws1 ws1Var) {
        if (ws1Var == null) {
            return false;
        }
        return ws1Var.f0();
    }

    public void K() {
        Q(5);
    }

    public boolean K0(ws1 ws1Var) {
        if (ws1Var == null) {
            return true;
        }
        return ws1Var.h0();
    }

    public void L(boolean z, boolean z2) {
        if (z2 && (this.v instanceof em3)) {
            o1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (ws1 ws1Var : this.c.o()) {
            if (ws1Var != null) {
                ws1Var.k1(z);
                if (z2) {
                    ws1Var.v.L(z, true);
                }
            }
        }
    }

    public boolean L0(ws1 ws1Var) {
        if (ws1Var == null) {
            return true;
        }
        qt1 qt1Var = ws1Var.t;
        return ws1Var.equals(qt1Var.x0()) && L0(qt1Var.x);
    }

    public boolean M(Menu menu) {
        boolean z = false;
        if (this.u < 1) {
            return false;
        }
        for (ws1 ws1Var : this.c.o()) {
            if (ws1Var != null && K0(ws1Var) && ws1Var.l1(menu)) {
                z = true;
            }
        }
        return z;
    }

    public boolean M0(int i) {
        return this.u >= i;
    }

    public void N() {
        q1();
        J(this.y);
    }

    public boolean N0() {
        return this.I || this.J;
    }

    public void O() {
        this.I = false;
        this.J = false;
        this.P.l(false);
        Q(7);
    }

    public void O0(ws1 ws1Var, Intent intent, int i, Bundle bundle) {
        if (this.D == null) {
            this.v.v(ws1Var, intent, i, bundle);
            return;
        }
        this.G.addLast(new qt1$l(ws1Var.f, i));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.D.a(intent);
    }

    public void P() {
        this.I = false;
        this.J = false;
        this.P.l(false);
        Q(5);
    }

    public void P0(int i, boolean z) {
        ht1 ht1Var;
        if (this.v == null && i != -1) {
            uk5.a("No activity");
            return;
        }
        if (z || i != this.u) {
            this.u = i;
            this.c.t();
            n1();
            if (this.H && (ht1Var = this.v) != null && this.u == 7) {
                ht1Var.y();
                this.H = false;
            }
        }
    }

    public final void Q(int i) {
        try {
            this.b = true;
            this.c.d(i);
            P0(i, false);
            Iterator it = r().iterator();
            while (it.hasNext()) {
                ((sk4) it.next()).l();
            }
            this.b = false;
            Y(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public void Q0() {
        if (this.v == null) {
            return;
        }
        this.I = false;
        this.J = false;
        this.P.l(false);
        for (ws1 ws1Var : this.c.o()) {
            if (ws1Var != null) {
                ws1Var.m0();
            }
        }
    }

    public void R() {
        this.J = true;
        this.P.l(true);
        Q(4);
    }

    public void R0(et1 et1Var) {
        View view;
        for (yt1 yt1Var : this.c.k()) {
            ws1 ws1VarK = yt1Var.k();
            if (ws1VarK.y == et1Var.getId() && (view = ws1VarK.I) != null && view.getParent() == null) {
                ws1VarK.H = et1Var;
                yt1Var.b();
            }
        }
    }

    public void S() {
        Q(2);
    }

    public void S0(yt1 yt1Var) {
        ws1 ws1VarK = yt1Var.k();
        if (ws1VarK.J) {
            if (this.b) {
                this.L = true;
            } else {
                ws1VarK.J = false;
                yt1Var.m();
            }
        }
    }

    public final void T() {
        if (this.L) {
            this.L = false;
            n1();
        }
    }

    public void T0(int i, int i2, boolean z) {
        if (i >= 0) {
            W(new qt1$n(this, null, i, i2), z);
        } else {
            a.a("Bad id: ", i);
        }
    }

    public void U(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i = 0; i < size2; i++) {
                ws1 ws1Var = (ws1) this.e.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(ws1Var.toString());
            }
        }
        ArrayList arrayList2 = this.d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i2 = 0; i2 < size; i2++) {
                cm cmVar = (cm) this.d.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(cmVar.toString());
                cmVar.v(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            try {
                int size3 = this.a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i3 = 0; i3 < size3; i3++) {
                        qt1$m qt1_m = (qt1$m) this.a.get(i3);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i3);
                        printWriter.print(": ");
                        printWriter.println(qt1_m);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.w);
        if (this.x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.I);
        printWriter.print(" mStopped=");
        printWriter.print(this.J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.K);
        if (this.H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.H);
        }
    }

    public boolean U0() {
        return W0(null, -1, 0);
    }

    public final void V() {
        Iterator it = r().iterator();
        while (it.hasNext()) {
            ((sk4) it.next()).l();
        }
    }

    public boolean V0(int i, int i2) {
        if (i >= 0) {
            return W0(null, i, i2);
        }
        a.a("Bad id: ", i);
        return false;
    }

    public void W(qt1$m qt1_m, boolean z) {
        if (!z) {
            if (this.v == null) {
                if (this.K) {
                    uk5.a("FragmentManager has been destroyed");
                    return;
                } else {
                    uk5.a("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            o();
        }
        synchronized (this.a) {
            try {
                if (this.v == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(qt1_m);
                    h1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean W0(String str, int i, int i2) {
        Y(false);
        X(true);
        ws1 ws1Var = this.y;
        if (ws1Var != null && i < 0 && str == null && ws1Var.u().U0()) {
            return true;
        }
        boolean zX0 = X0(this.M, this.N, str, i, i2);
        if (zX0) {
            this.b = true;
            try {
                b1(this.M, this.N);
                p();
            } catch (Throwable th) {
                p();
                throw th;
            }
        }
        q1();
        T();
        this.c.b();
        return zX0;
    }

    public final void X(boolean z) {
        if (this.b) {
            uk5.a("FragmentManager is already executing transactions");
            return;
        }
        if (this.v == null) {
            if (this.K) {
                uk5.a("FragmentManager has been destroyed");
                return;
            } else {
                uk5.a("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.v.l().getLooper()) {
            uk5.a("Must be called from main thread of fragment host");
            return;
        }
        if (!z) {
            o();
        }
        if (this.M == null) {
            this.M = new ArrayList();
            this.N = new ArrayList();
        }
    }

    public boolean X0(ArrayList arrayList, ArrayList arrayList2, String str, int i, int i2) {
        int iD0 = d0(str, i, (i2 & 1) != 0);
        if (iD0 < 0) {
            return false;
        }
        for (int size = this.d.size() - 1; size >= iD0; size--) {
            arrayList.add((cm) this.d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public boolean Y(boolean z) {
        X(z);
        boolean z2 = false;
        while (l0(this.M, this.N)) {
            z2 = true;
            this.b = true;
            try {
                b1(this.M, this.N);
                p();
            } catch (Throwable th) {
                p();
                throw th;
            }
        }
        q1();
        T();
        this.c.b();
        return z2;
    }

    public void Y0(Bundle bundle, String str, ws1 ws1Var) {
        if (ws1Var.t != this) {
            o1(new IllegalStateException("Fragment " + ws1Var + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, ws1Var.f);
    }

    public void Z(qt1$m qt1_m, boolean z) {
        if (z && (this.v == null || this.K)) {
            return;
        }
        X(z);
        if (qt1_m.a(this.M, this.N)) {
            this.b = true;
            try {
                b1(this.M, this.N);
                p();
            } catch (Throwable th) {
                p();
                throw th;
            }
        }
        q1();
        T();
        this.c.b();
    }

    public void Z0(qt1$k qt1_k, boolean z) {
        this.n.o(qt1_k, z);
    }

    public void a1(ws1 ws1Var) {
        if (G0(2)) {
            Log.v("FragmentManager", "remove: " + ws1Var + " nesting=" + ws1Var.s);
        }
        boolean zG0 = ws1Var.g0();
        if (ws1Var.B && zG0) {
            return;
        }
        this.c.u(ws1Var);
        if (H0(ws1Var)) {
            this.H = true;
        }
        ws1Var.m = true;
        l1(ws1Var);
    }

    public final void b0(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        ArrayList arrayList3;
        boolean z = ((cm) arrayList.get(i)).r;
        ArrayList arrayList4 = this.O;
        if (arrayList4 == null) {
            this.O = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.O.addAll(this.c.o());
        ws1 ws1VarX0 = x0();
        boolean z2 = false;
        for (int i3 = i; i3 < i2; i3++) {
            cm cmVar = (cm) arrayList.get(i3);
            boolean zBooleanValue = ((Boolean) arrayList2.get(i3)).booleanValue();
            ArrayList arrayList5 = this.O;
            ws1VarX0 = !zBooleanValue ? cmVar.z(arrayList5, ws1VarX0) : cmVar.C(arrayList5, ws1VarX0);
            z2 = z2 || cmVar.i;
        }
        this.O.clear();
        if (!z && this.u >= 1) {
            for (int i4 = i; i4 < i2; i4++) {
                ArrayList arrayList6 = ((cm) arrayList.get(i4)).c;
                int size = arrayList6.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList6.get(i5);
                    i5++;
                    ws1 ws1Var = ((du1$a) obj).b;
                    if (ws1Var != null && ws1Var.t != null) {
                        this.c.r(t(ws1Var));
                    }
                }
            }
        }
        a0(arrayList, arrayList2, i, i2);
        boolean zBooleanValue2 = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
        if (z2 && (arrayList3 = this.m) != null && !arrayList3.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList.get(i6);
                i6++;
                linkedHashSet.addAll(k0((cm) obj2));
            }
            ArrayList arrayList7 = this.m;
            int size3 = arrayList7.size();
            int i7 = 0;
            while (i7 < size3) {
                Object obj3 = arrayList7.get(i7);
                i7++;
                ch5.a(obj3);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
            ArrayList arrayList8 = this.m;
            int size4 = arrayList8.size();
            int i8 = 0;
            while (i8 < size4) {
                Object obj4 = arrayList8.get(i8);
                i8++;
                ch5.a(obj4);
                Iterator it2 = linkedHashSet.iterator();
                if (it2.hasNext()) {
                    throw null;
                }
            }
        }
        for (int i9 = i; i9 < i2; i9++) {
            cm cmVar2 = (cm) arrayList.get(i9);
            if (zBooleanValue2) {
                for (int size5 = cmVar2.c.size() - 1; size5 >= 0; size5--) {
                    ws1 ws1Var2 = ((du1$a) cmVar2.c.get(size5)).b;
                    if (ws1Var2 != null) {
                        t(ws1Var2).m();
                    }
                }
            } else {
                ArrayList arrayList9 = cmVar2.c;
                int size6 = arrayList9.size();
                int i10 = 0;
                while (i10 < size6) {
                    Object obj5 = arrayList9.get(i10);
                    i10++;
                    ws1 ws1Var3 = ((du1$a) obj5).b;
                    if (ws1Var3 != null) {
                        t(ws1Var3).m();
                    }
                }
            }
        }
        P0(this.u, true);
        for (sk4 sk4Var : s(arrayList, i, i2)) {
            sk4Var.t(zBooleanValue2);
            sk4Var.r();
            sk4Var.i();
        }
        while (i < i2) {
            cm cmVar3 = (cm) arrayList.get(i);
            if (((Boolean) arrayList2.get(i)).booleanValue() && cmVar3.v >= 0) {
                cmVar3.v = -1;
            }
            cmVar3.B();
            i++;
        }
        if (z2) {
            c1();
        }
    }

    public final void b1(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            uk5.a("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((cm) arrayList.get(i)).r) {
                if (i2 != i) {
                    b0(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((cm) arrayList.get(i2)).r) {
                        i2++;
                    }
                }
                b0(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            b0(arrayList, arrayList2, i2, size);
        }
    }

    public ws1 c0(String str) {
        return this.c.f(str);
    }

    public final void c1() {
        ArrayList arrayList = this.m;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ch5.a(this.m.get(0));
        throw null;
    }

    public final int d0(String str, int i, boolean z) {
        ArrayList arrayList = this.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i < 0) {
            if (z) {
                return 0;
            }
            return this.d.size() - 1;
        }
        int size = this.d.size() - 1;
        while (size >= 0) {
            cm cmVar = (cm) this.d.get(size);
            if ((str != null && str.equals(cmVar.A())) || (i >= 0 && i == cmVar.v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z) {
            if (size == this.d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            cm cmVar2 = (cm) this.d.get(size - 1);
            if ((str == null || !str.equals(cmVar2.A())) && (i < 0 || i != cmVar2.v)) {
                break;
            }
            size--;
        }
        return size;
    }

    public void d1(Parcelable parcelable) {
        yt1 yt1Var;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.v.k().getClassLoader());
                this.k.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.v.k().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.c.x(map);
        st1 st1Var = (st1) bundle3.getParcelable("state");
        if (st1Var == null) {
            return;
        }
        this.c.v();
        ArrayList arrayList = st1Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Bundle bundleB = this.c.B((String) obj, null);
            if (bundleB != null) {
                ws1 ws1VarE = this.P.e(((wt1) bundleB.getParcelable("state")).b);
                if (ws1VarE != null) {
                    if (G0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + ws1VarE);
                    }
                    yt1Var = new yt1(this.n, this.c, ws1VarE, bundleB);
                } else {
                    yt1Var = new yt1(this.n, this.c, this.v.k().getClassLoader(), r0(), bundleB);
                }
                ws1 ws1VarK = yt1Var.k();
                ws1VarK.b = bundleB;
                ws1VarK.t = this;
                if (G0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + ws1VarK.f + "): " + ws1VarK);
                }
                yt1Var.o(this.v.k().getClassLoader());
                this.c.r(yt1Var);
                yt1Var.t(this.u);
            }
        }
        for (ws1 ws1Var : this.P.h()) {
            if (!this.c.c(ws1Var.f)) {
                if (G0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + ws1Var + " that was not found in the set of active Fragments " + st1Var.a);
                }
                this.P.k(ws1Var);
                ws1Var.t = this;
                yt1 yt1Var2 = new yt1(this.n, this.c, ws1Var);
                yt1Var2.t(1);
                yt1Var2.m();
                ws1Var.m = true;
                yt1Var2.m();
            }
        }
        this.c.w(st1Var.b);
        if (st1Var.c != null) {
            this.d = new ArrayList(st1Var.c.length);
            int i2 = 0;
            while (true) {
                dm[] dmVarArr = st1Var.c;
                if (i2 >= dmVarArr.length) {
                    break;
                }
                cm cmVarB = dmVarArr[i2].b(this);
                if (G0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i2 + " (index " + cmVarB.v + "): " + cmVarB);
                    PrintWriter printWriter = new PrintWriter(new tn2("FragmentManager"));
                    cmVarB.w("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(cmVarB);
                i2++;
            }
        } else {
            this.d = null;
        }
        this.i.set(st1Var.d);
        String str3 = st1Var.e;
        if (str3 != null) {
            ws1 ws1VarC0 = c0(str3);
            this.y = ws1VarC0;
            J(ws1VarC0);
        }
        ArrayList arrayList2 = st1Var.f;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                this.j.put((String) arrayList2.get(i3), (em) st1Var.g.get(i3));
            }
        }
        this.G = new ArrayDeque(st1Var.h);
    }

    public ws1 e0(int i) {
        return this.c.g(i);
    }

    public ws1 f0(String str) {
        return this.c.h(str);
    }

    public Bundle f1() {
        dm[] dmVarArr;
        int size;
        Bundle bundle = new Bundle();
        j0();
        V();
        Y(true);
        this.I = true;
        this.P.l(true);
        ArrayList arrayListY = this.c.y();
        HashMap mapM = this.c.m();
        if (!mapM.isEmpty()) {
            ArrayList arrayListZ = this.c.z();
            ArrayList arrayList = this.d;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                dmVarArr = null;
            } else {
                dmVarArr = new dm[size];
                for (int i = 0; i < size; i++) {
                    dmVarArr[i] = new dm((cm) this.d.get(i));
                    if (G0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i + ": " + this.d.get(i));
                    }
                }
            }
            st1 st1Var = new st1();
            st1Var.a = arrayListY;
            st1Var.b = arrayListZ;
            st1Var.c = dmVarArr;
            st1Var.d = this.i.get();
            ws1 ws1Var = this.y;
            if (ws1Var != null) {
                st1Var.e = ws1Var.f;
            }
            st1Var.f.addAll(this.j.keySet());
            st1Var.g.addAll(this.j.values());
            st1Var.h = new ArrayList(this.G);
            bundle.putParcelable("state", st1Var);
            for (String str : this.k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.k.get(str));
            }
            for (String str2 : mapM.keySet()) {
                bundle.putBundle("fragment_" + str2, (Bundle) mapM.get(str2));
            }
        } else if (G0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public void g(cm cmVar) {
        ArrayList arrayList = this.d;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.d = arrayList;
        }
        arrayList.add(cmVar);
    }

    public ws1 g0(String str) {
        return this.c.i(str);
    }

    public ws1$n g1(ws1 ws1Var) {
        yt1 yt1VarN = this.c.n(ws1Var.f);
        if (yt1VarN == null || !yt1VarN.k().equals(ws1Var)) {
            o1(new IllegalStateException("Fragment " + ws1Var + " is not currently in the FragmentManager"));
        }
        return yt1VarN.q();
    }

    public yt1 h(ws1 ws1Var) {
        String str = ws1Var.R;
        if (str != null) {
            bu1.e(ws1Var, str);
        }
        if (G0(2)) {
            Log.v("FragmentManager", "add: " + ws1Var);
        }
        yt1 yt1VarT = t(ws1Var);
        ws1Var.t = this;
        this.c.r(yt1VarT);
        if (!ws1Var.B) {
            this.c.a(ws1Var);
            ws1Var.m = false;
            if (ws1Var.I == null) {
                ws1Var.O = false;
            }
            if (H0(ws1Var)) {
                this.H = true;
            }
        }
        return yt1VarT;
    }

    public void h1() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.v.l().removeCallbacks(this.R);
                    this.v.l().post(this.R);
                    q1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(ut1 ut1Var) {
        this.o.add(ut1Var);
    }

    public void i1(ws1 ws1Var, boolean z) {
        ViewGroup viewGroupQ0 = q0(ws1Var);
        if (viewGroupQ0 == null || !(viewGroupQ0 instanceof et1)) {
            return;
        }
        ((et1) viewGroupQ0).setDrawDisappearingViewsLast(!z);
    }

    public int j() {
        return this.i.getAndIncrement();
    }

    public final void j0() {
        Iterator it = r().iterator();
        while (it.hasNext()) {
            ((sk4) it.next()).m();
        }
    }

    public void j1(ws1 ws1Var, g$b g_b) {
        if (ws1Var.equals(c0(ws1Var.f)) && (ws1Var.u == null || ws1Var.t == this)) {
            ws1Var.S = g_b;
        } else {
            jm0.a("Fragment ", ws1Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void k(ht1 ht1Var, dt1 dt1Var, ws1 ws1Var) {
        tt1 tt1Var;
        String str;
        if (this.v != null) {
            uk5.a("Already attached");
            return;
        }
        this.v = ht1Var;
        this.w = dt1Var;
        this.x = ws1Var;
        if (ws1Var != null) {
            i(new qt1$g(this, ws1Var));
        } else if (ht1Var instanceof ut1) {
            i((ut1) ht1Var);
        }
        if (this.x != null) {
            q1();
        }
        if (ht1Var instanceof hl3) {
            hl3 hl3Var = (hl3) ht1Var;
            fl3 fl3VarP = hl3Var.p();
            this.g = fl3VarP;
            uk2 uk2Var = hl3Var;
            if (ws1Var != null) {
                uk2Var = ws1Var;
            }
            fl3VarP.h(uk2Var, this.h);
        }
        if (ws1Var != null) {
            tt1Var = ws1Var.t.n0(ws1Var);
            this.P = tt1Var;
        } else if (ht1Var instanceof ob5) {
            tt1Var = tt1.g(((ob5) ht1Var).i());
            this.P = tt1Var;
        } else {
            tt1Var = new tt1(false);
            this.P = tt1Var;
        }
        tt1Var.l(N0());
        this.c.A(this.P);
        Object obj = this.v;
        if ((obj instanceof yb4) && ws1Var == null) {
            tb4 tb4VarJ = ((yb4) obj).j();
            tb4VarJ.c("android:support:fragments", new pt1(this));
            Bundle bundleA = tb4VarJ.a("android:support:fragments");
            if (bundleA != null) {
                d1(bundleA);
            }
        }
        Object obj2 = this.v;
        if (obj2 instanceof g3) {
            f3 f3VarG = ((g3) obj2).g();
            if (ws1Var != null) {
                str = ws1Var.f + ":";
            } else {
                str = "";
            }
            String strConcat = "FragmentManager:".concat(str);
            this.D = f3VarG.l(strConcat.concat("StartActivityForResult"), new c3(), new qt1$h(this));
            this.E = f3VarG.l(strConcat.concat("StartIntentSenderForResult"), new qt1$j(), new qt1$i(this));
            this.F = f3VarG.l(strConcat.concat("RequestPermissions"), new b3(), new qt1$a(this));
        }
        Object obj3 = this.v;
        if (obj3 instanceof sl3) {
            ((sl3) obj3).m(this.p);
        }
        Object obj4 = this.v;
        if (obj4 instanceof nm3) {
            ((nm3) obj4).t(this.q);
        }
        Object obj5 = this.v;
        if (obj5 instanceof am3) {
            ((am3) obj5).s(this.r);
        }
        Object obj6 = this.v;
        if (obj6 instanceof em3) {
            ((em3) obj6).f(this.s);
        }
        Object obj7 = this.v;
        if ((obj7 instanceof uw2) && ws1Var == null) {
            ((uw2) obj7).b(this.t);
        }
    }

    public final Set k0(cm cmVar) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < cmVar.c.size(); i++) {
            ws1 ws1Var = ((du1$a) cmVar.c.get(i)).b;
            if (ws1Var != null && cmVar.i) {
                hashSet.add(ws1Var);
            }
        }
        return hashSet;
    }

    public void k1(ws1 ws1Var) {
        if (ws1Var != null && (!ws1Var.equals(c0(ws1Var.f)) || (ws1Var.u != null && ws1Var.t != this))) {
            jm0.a("Fragment ", ws1Var, " is not an active fragment of FragmentManager ", this);
            return;
        }
        ws1 ws1Var2 = this.y;
        this.y = ws1Var;
        J(ws1Var2);
        J(this.y);
    }

    public void l(ws1 ws1Var) {
        if (G0(2)) {
            Log.v("FragmentManager", "attach: " + ws1Var);
        }
        if (ws1Var.B) {
            ws1Var.B = false;
            if (ws1Var.l) {
                return;
            }
            this.c.a(ws1Var);
            if (G0(2)) {
                Log.v("FragmentManager", "add from attach: " + ws1Var);
            }
            if (H0(ws1Var)) {
                this.H = true;
            }
        }
    }

    public final boolean l0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.a) {
            int i = 0;
            if (this.a.isEmpty()) {
                return false;
            }
            try {
                int size = this.a.size();
                boolean zA = false;
                while (true) {
                    ArrayList arrayList3 = this.a;
                    if (i >= size) {
                        arrayList3.clear();
                        this.v.l().removeCallbacks(this.R);
                        return zA;
                    }
                    zA |= ((qt1$m) arrayList3.get(i)).a(arrayList, arrayList2);
                    i++;
                }
            } catch (Throwable th) {
                this.a.clear();
                this.v.l().removeCallbacks(this.R);
                throw th;
            }
        }
    }

    public final void l1(ws1 ws1Var) {
        ViewGroup viewGroupQ0 = q0(ws1Var);
        if (viewGroupQ0 == null || ws1Var.w() + ws1Var.z() + ws1Var.M() + ws1Var.N() <= 0) {
            return;
        }
        if (viewGroupQ0.getTag(m14.c) == null) {
            viewGroupQ0.setTag(m14.c, ws1Var);
        }
        ((ws1) viewGroupQ0.getTag(m14.c)).H1(ws1Var.L());
    }

    public du1 m() {
        return new cm(this);
    }

    public int m0() {
        ArrayList arrayList = this.d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public void m1(ws1 ws1Var) {
        if (G0(2)) {
            Log.v("FragmentManager", "show: " + ws1Var);
        }
        if (ws1Var.A) {
            ws1Var.A = false;
            ws1Var.O = !ws1Var.O;
        }
    }

    public boolean n() {
        boolean zH0 = false;
        for (ws1 ws1Var : this.c.l()) {
            if (ws1Var != null) {
                zH0 = H0(ws1Var);
            }
            if (zH0) {
                return true;
            }
        }
        return false;
    }

    public final tt1 n0(ws1 ws1Var) {
        return this.P.f(ws1Var);
    }

    public final void n1() {
        Iterator it = this.c.k().iterator();
        while (it.hasNext()) {
            S0((yt1) it.next());
        }
    }

    public final void o() {
        if (N0()) {
            uk5.a("Can not perform this action after onSaveInstanceState");
        }
    }

    public dt1 o0() {
        return this.w;
    }

    public final void o1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new tn2("FragmentManager"));
        ht1 ht1Var = this.v;
        if (ht1Var != null) {
            try {
                ht1Var.o("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw runtimeException;
            }
        }
        try {
            U("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw runtimeException;
        }
    }

    public final void p() {
        this.b = false;
        this.N.clear();
        this.M.clear();
    }

    public ws1 p0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        ws1 ws1VarC0 = c0(string);
        if (ws1VarC0 == null) {
            o1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return ws1VarC0;
    }

    public void p1(qt1$k qt1_k) {
        this.n.p(qt1_k);
    }

    public final void q() {
        boolean zJ;
        ht1 ht1Var = this.v;
        if (ht1Var instanceof ob5) {
            zJ = this.c.p().j();
        } else {
            zJ = ht1Var.k() instanceof Activity ? !((Activity) this.v.k()).isChangingConfigurations() : true;
        }
        if (zJ) {
            Iterator it = this.j.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((em) it.next()).a.iterator();
                while (it2.hasNext()) {
                    this.c.p().c((String) it2.next(), false);
                }
            }
        }
    }

    public final ViewGroup q0(ws1 ws1Var) {
        ViewGroup viewGroup = ws1Var.H;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (ws1Var.y > 0 && this.w.e()) {
            View viewD = this.w.d(ws1Var.y);
            if (viewD instanceof ViewGroup) {
                return (ViewGroup) viewD;
            }
        }
        return null;
    }

    public final void q1() {
        synchronized (this.a) {
            try {
                if (this.a.isEmpty()) {
                    this.h.j(m0() > 0 && L0(this.x));
                } else {
                    this.h.j(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Set r() {
        HashSet hashSet = new HashSet();
        Iterator it = this.c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((yt1) it.next()).k().H;
            if (viewGroup != null) {
                hashSet.add(sk4.q(viewGroup, y0()));
            }
        }
        return hashSet;
    }

    public gt1 r0() {
        gt1 gt1Var = this.z;
        if (gt1Var != null) {
            return gt1Var;
        }
        ws1 ws1Var = this.x;
        return ws1Var != null ? ws1Var.t.r0() : this.A;
    }

    public final Set s(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((cm) arrayList.get(i)).c;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ws1 ws1Var = ((du1$a) obj).b;
                if (ws1Var != null && (viewGroup = ws1Var.H) != null) {
                    hashSet.add(sk4.p(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    public List s0() {
        return this.c.o();
    }

    public yt1 t(ws1 ws1Var) {
        yt1 yt1VarN = this.c.n(ws1Var.f);
        if (yt1VarN != null) {
            return yt1VarN;
        }
        yt1 yt1Var = new yt1(this.n, this.c, ws1Var);
        yt1Var.o(this.v.k().getClassLoader());
        yt1Var.t(this.u);
        return yt1Var;
    }

    public ht1 t0() {
        return this.v;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        ws1 ws1Var = this.x;
        if (ws1Var != null) {
            sb.append(ws1Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.x)));
            sb.append("}");
        } else {
            ht1 ht1Var = this.v;
            if (ht1Var != null) {
                sb.append(ht1Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.v)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public void u(ws1 ws1Var) {
        if (G0(2)) {
            Log.v("FragmentManager", "detach: " + ws1Var);
        }
        if (ws1Var.B) {
            return;
        }
        ws1Var.B = true;
        if (ws1Var.l) {
            if (G0(2)) {
                Log.v("FragmentManager", "remove from detach: " + ws1Var);
            }
            this.c.u(ws1Var);
            if (H0(ws1Var)) {
                this.H = true;
            }
            l1(ws1Var);
        }
    }

    public LayoutInflater$Factory2 u0() {
        return this.f;
    }

    public void v() {
        this.I = false;
        this.J = false;
        this.P.l(false);
        Q(4);
    }

    public jt1 v0() {
        return this.n;
    }

    public void w() {
        this.I = false;
        this.J = false;
        this.P.l(false);
        Q(0);
    }

    public ws1 w0() {
        return this.x;
    }

    public void x(Configuration configuration, boolean z) {
        if (z && (this.v instanceof sl3)) {
            o1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (ws1 ws1Var : this.c.o()) {
            if (ws1Var != null) {
                ws1Var.W0(configuration);
                if (z) {
                    ws1Var.v.x(configuration, true);
                }
            }
        }
    }

    public ws1 x0() {
        return this.y;
    }

    public boolean y(MenuItem menuItem) {
        if (this.u < 1) {
            return false;
        }
        for (ws1 ws1Var : this.c.o()) {
            if (ws1Var != null && ws1Var.X0(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public uk4 y0() {
        uk4 uk4Var = this.B;
        if (uk4Var != null) {
            return uk4Var;
        }
        ws1 ws1Var = this.x;
        return ws1Var != null ? ws1Var.t.y0() : this.C;
    }

    public void z() {
        this.I = false;
        this.J = false;
        this.P.l(false);
        Q(1);
    }

    public bu1$c z0() {
        return this.Q;
    }
}

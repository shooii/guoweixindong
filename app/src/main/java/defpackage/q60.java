package defpackage;

import android.graphics.Matrix;
import android.graphics.Matrix$ScaleToFit;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class q60 implements r20 {
    public final l3 a;
    public final l3 b;
    public final k75 c;
    public final u40 d;
    public final c40 g;
    public vb5 h;
    public final u30 l;
    public c75 p;
    public jn4 q;
    public final uh0 r;
    public final uh0 s;
    public final pn4 u;
    public final List e = new ArrayList();
    public final List f = new ArrayList();
    public List i = Collections.EMPTY_LIST;
    public int j = 0;
    public Range k = nn4.a;
    public final Object m = new Object();
    public boolean n = true;
    public bi0 o = null;
    public final mn4 t = new mn4();

    public q60(b50 b50Var, b50 b50Var2, k3 k3Var, k3 k3Var2, uh0 uh0Var, uh0 uh0Var2, c40 c40Var, pn4 pn4Var, k75 k75Var) {
        this.l = k3Var.a();
        this.a = new l3(b50Var, k3Var);
        if (b50Var2 == null || k3Var2 == null) {
            this.b = null;
        } else {
            this.b = new l3(b50Var2, k3Var2);
        }
        this.r = uh0Var;
        this.s = uh0Var2;
        this.g = c40Var;
        this.c = k75Var;
        this.d = u40.b(k3Var, k3Var2);
        this.u = pn4Var;
    }

    public static Matrix A(Rect rect, Size size) {
        hw3.b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, size.getWidth(), size.getHeight()), rectF, Matrix$ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static void C(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ((c75) it.next()).X(null);
        }
    }

    public static j75 H(k75 k75Var, jn4 jn4Var) {
        j75 j75VarM = new ww3$a().c().m(false, k75Var);
        if (j75VarM == null) {
            return null;
        }
        g33 g33VarI0 = g33.i0(j75VarM);
        g33VarI0.j0(gw4.y);
        return jn4Var.D(g33VarI0).b();
    }

    private int J() {
        synchronized (this.m) {
            try {
                return this.g.e() == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Map K(Collection collection, k75 k75Var, k75 k75Var2, int i, Range range) {
        HashMap map = new HashMap();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            map.put(c75Var, new q60$b(jn4.u0(c75Var) ? H(k75Var, (jn4) c75Var) : c75Var.m(false, k75Var), u(c75Var, c75Var.m(true, k75Var2), i, range)));
        }
        return map;
    }

    public static boolean P(nn4 nn4Var, mf4 mf4Var) {
        bi0 bi0VarD = nn4Var.d();
        bi0 bi0VarG = mf4Var.g();
        Objects.requireNonNull(bi0VarD);
        if (bi0VarD.c().size() != mf4Var.g().c().size()) {
            return true;
        }
        for (bi0$a bi0_a : bi0VarD.c()) {
            if (!bi0VarG.e(bi0_a) || !Objects.equals(bi0VarG.d(bi0_a), bi0VarD.d(bi0_a))) {
                return true;
            }
        }
        return false;
    }

    public static boolean Q(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (Z(((c75) it.next()).l().H())) {
                return true;
            }
        }
        return false;
    }

    public static boolean R(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            if (Y(c75Var)) {
                j75 j75VarL = c75Var.l();
                bi0$a bi0_a = k62.T;
                if (j75VarL.e(bi0_a) && ((Integer) hw3.g((Integer) j75VarL.d(bi0_a))).intValue() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean S(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            if (Y(c75Var)) {
                j75 j75VarL = c75Var.l();
                bi0$a bi0_a = k62.T;
                if (j75VarL.e(bi0_a) && ((Integer) hw3.g((Integer) j75VarL.d(bi0_a))).intValue() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean T(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (d0((c75) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean V(Collection collection) {
        Iterator it = collection.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            if (a0(c75Var) || jn4.u0(c75Var)) {
                z = true;
            } else if (Y(c75Var)) {
                z2 = true;
            }
        }
        return z && !z2;
    }

    public static boolean W(Collection collection) {
        Iterator it = collection.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            if (a0(c75Var) || jn4.u0(c75Var)) {
                z2 = true;
            } else if (Y(c75Var)) {
                z = true;
            }
        }
        return z && !z2;
    }

    public static boolean X(List... listArr) {
        boolean z = false;
        for (List list : listArr) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((c75) it.next()).o() != null) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return z;
            }
        }
        return z;
    }

    public static boolean Y(c75 c75Var) {
        return c75Var instanceof i62;
    }

    public static boolean Z(l51 l51Var) {
        return (l51Var.a() == 10) || (l51Var.b() != 1 && l51Var.b() != 0);
    }

    public static boolean a0(c75 c75Var) {
        return c75Var instanceof ww3;
    }

    public static boolean c0(Collection collection) {
        int[] iArr = {1, 2, 4};
        HashSet hashSet = new HashSet();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            for (int i = 0; i < 3; i++) {
                int i2 = iArr[i];
                if (c75Var.F(i2)) {
                    if (hashSet.contains(Integer.valueOf(i2))) {
                        return false;
                    }
                    hashSet.add(Integer.valueOf(i2));
                }
            }
        }
        return true;
    }

    public static boolean d0(c75 c75Var) {
        if (c75Var != null) {
            if (c75Var.l().e(j75.J)) {
                return c75Var.l().S() == k75$b.VIDEO_CAPTURE;
            }
            Log.e("CameraUseCaseAdapter", c75Var + " UseCase does not have capture type.");
        }
        return false;
    }

    public static /* synthetic */ void e(wt4 wt4Var) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(wt4Var.p().getWidth(), wt4Var.p().getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        wt4Var.t(surface, b70.a(), new p60(surface, surfaceTexture));
    }

    public static /* synthetic */ void f(Surface surface, SurfaceTexture surfaceTexture, wt4$g wt4_g) {
        surface.release();
        surfaceTexture.release();
    }

    public static void f0(Map map) {
        for (Map$Entry map$Entry : map.entrySet()) {
            ((c75) map$Entry.getKey()).X((Set) map$Entry.getValue());
        }
    }

    public static List i0(List list, Collection collection) {
        ArrayList arrayList = new ArrayList(list);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ((c75) it.next()).W(null);
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                ch5.a(it2.next());
                throw null;
            }
        }
        return arrayList;
    }

    public static void o0(List list, Collection collection, Collection collection2) {
        List listI0 = i0(list, collection);
        ArrayList arrayList = new ArrayList(collection2);
        arrayList.removeAll(collection);
        List listI1 = i0(listI0, arrayList);
        if (listI1.isEmpty()) {
            return;
        }
        wn2.l("CameraUseCaseAdapter", "Unused effects: " + listI1);
    }

    public static Map t(Collection collection, t64 t64Var) {
        HashMap map = new HashMap();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            map.put(c75Var, c75Var.o());
            c75Var.X(t64Var != null ? t64Var.a() : null);
        }
        return map;
    }

    public static j75 u(c75 c75Var, j75 j75Var, int i, Range range) {
        g33 g33VarI0 = j75Var != null ? g33.i0(j75Var) : g33.h0();
        g33VarI0.I(j75.E, Integer.valueOf(i));
        if (!nn4.a.equals(range)) {
            g33VarI0.W(j75.F, bi0$c.HIGH_PRIORITY_REQUIRED, range);
            g33VarI0.I(j75.G, Boolean.TRUE);
        }
        return c75Var.D(g33VarI0).b();
    }

    public static Collection y(Collection collection, c75 c75Var, jn4 jn4Var) {
        ArrayList arrayList = new ArrayList(collection);
        if (c75Var != null) {
            arrayList.add(c75Var);
        }
        if (jn4Var != null) {
            arrayList.add(jn4Var);
            arrayList.removeAll(jn4Var.o0());
        }
        return arrayList;
    }

    public final void B(Collection collection) {
        if (O()) {
            if (Q(collection)) {
                xm5.a("Extensions are only supported for use with standard dynamic range.");
                return;
            } else if (R(collection)) {
                xm5.a("Extensions are not supported for use with Raw image capture.");
                return;
            }
        }
        synchronized (this.m) {
            try {
                if (!this.i.isEmpty() && (S(collection) || R(collection))) {
                    throw new IllegalArgumentException("Ultra HDR image and Raw capture does not support for use with CameraEffect.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final i62 D() {
        return new i62$b().o("ImageCapture-Extra").c();
    }

    public final ww3 E() {
        ww3 ww3VarC = new ww3$a().m("Preview-Extra").c();
        ww3VarC.m0(new o60());
        return ww3VarC;
    }

    public final jn4 F(Collection collection, boolean z) {
        synchronized (this.m) {
            try {
                Set setM = M(collection, z);
                if (setM.size() >= 2 || (O() && T(setM))) {
                    jn4 jn4Var = this.q;
                    if (jn4Var == null || !jn4Var.o0().equals(setM)) {
                        if (!c0(setM)) {
                            return null;
                        }
                        return new jn4(this.a, this.b, this.r, this.s, setM, this.c);
                    }
                    this.q.x0(setM);
                    jn4 jn4Var2 = this.q;
                    Objects.requireNonNull(jn4Var2);
                    return jn4Var2;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void G() {
        synchronized (this.m) {
            try {
                if (this.n) {
                    this.a.k(new ArrayList(this.f));
                    l3 l3Var = this.b;
                    if (l3Var != null) {
                        l3Var.k(new ArrayList(this.f));
                    }
                    w();
                    this.n = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public u40 I() {
        return this.d;
    }

    public final int L(boolean z) {
        int i;
        synchronized (this.m) {
            try {
                Iterator it = this.i.iterator();
                if (it.hasNext()) {
                    ch5.a(it.next());
                    throw null;
                }
                i = z ? 3 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final Set M(Collection collection, boolean z) {
        HashSet hashSet = new HashSet();
        int iL = L(z);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            hw3.b(!jn4.u0(c75Var), "Only support one level of sharing for now.");
            if (c75Var.F(iL)) {
                hashSet.add(c75Var);
            }
        }
        return hashSet;
    }

    public List N() {
        ArrayList arrayList;
        synchronized (this.m) {
            arrayList = new ArrayList(this.e);
        }
        return arrayList;
    }

    public final boolean O() {
        synchronized (this.m) {
            this.l.d0(null);
        }
        return false;
    }

    public final boolean U() {
        boolean z;
        synchronized (this.m) {
            z = true;
            if (this.l.s() != 1) {
                z = false;
            }
        }
        return z;
    }

    public z30 a() {
        return this.a.a();
    }

    public v40 b() {
        return this.a.b();
    }

    public final boolean b0() {
        return (O() || this.g.e() == 2 || this.j == 1) ? false : true;
    }

    public void e0(Collection collection) {
        synchronized (this.m) {
            C(collection);
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.e);
            linkedHashSet.removeAll(collection);
            r(x(linkedHashSet, this.b != null, false));
        }
    }

    public final void g0() {
        synchronized (this.m) {
            try {
                if (this.o != null) {
                    this.a.g().d(this.o);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h0(List list) {
        synchronized (this.m) {
            this.i = list;
        }
    }

    public void i(boolean z) {
        this.a.i(z);
    }

    public void j0(Range range) {
        synchronized (this.m) {
            this.k = range;
        }
    }

    public void k0(int i) {
        synchronized (this.m) {
            this.j = i;
        }
    }

    public void l0(vb5 vb5Var) {
        synchronized (this.m) {
            this.h = vb5Var;
        }
    }

    public final boolean m0(Collection collection) {
        if (O() && T(collection)) {
            return true;
        }
        return this.t.a(this.a.l().g(), collection);
    }

    public void n(Collection collection, t64 t64Var) {
        wn2.a("CameraUseCaseAdapter", "addUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + t64Var);
        synchronized (this.m) {
            try {
                s();
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.e);
                linkedHashSet.addAll(collection);
                Map mapT = t(linkedHashSet, t64Var);
                try {
                    r(x(linkedHashSet, this.b != null, false));
                } catch (IllegalArgumentException e) {
                    f0(mapT);
                    throw new q60$a(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public wv n0(Collection collection, t64 t64Var, boolean z) {
        wv wvVarX;
        wn2.a("CameraUseCaseAdapter", "simulateAddUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + t64Var);
        synchronized (this.m) {
            s();
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.e);
            linkedHashSet.addAll(collection);
            Map mapT = t(linkedHashSet, t64Var);
            try {
                try {
                    wvVarX = x(linkedHashSet, this.b != null, z);
                    f0(mapT);
                } catch (IllegalArgumentException e) {
                    throw new q60$a(e);
                }
            } catch (Throwable th) {
                f0(mapT);
                throw th;
            }
        }
        return wvVarX;
    }

    public final void p0(Map map, Collection collection) {
        Map map2;
        synchronized (this.m) {
            try {
                if (this.h == null || collection.isEmpty()) {
                    map2 = map;
                } else {
                    map2 = map;
                    Map mapA = wb5.a(this.a.l().h(), this.a.l().i() == 0, this.h.a(), this.a.l().u(this.h.c()), this.h.d(), this.h.b(), map2);
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        c75 c75Var = (c75) it.next();
                        c75Var.Z((Rect) hw3.g((Rect) mapA.get(c75Var)));
                    }
                }
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    c75 c75Var2 = (c75) it2.next();
                    c75Var2.Y(A(this.a.l().h(), ((nn4) hw3.g((nn4) map2.get(c75Var2))).f()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(wv wvVar) {
        p0(wvVar.g().b(), wvVar.b());
        o0(this.i, wvVar.b(), wvVar.a());
        Iterator it = wvVar.d().iterator();
        while (it.hasNext()) {
            ((c75) it.next()).a0(this.a);
        }
        this.a.k(wvVar.d());
        if (this.b != null) {
            for (c75 c75Var : wvVar.d()) {
                l3 l3Var = this.b;
                Objects.requireNonNull(l3Var);
                c75Var.a0(l3Var);
            }
            l3 l3Var2 = this.b;
            Objects.requireNonNull(l3Var2);
            l3Var2.k(wvVar.d());
        }
        if (wvVar.d().isEmpty()) {
            for (c75 c75Var2 : wvVar.e()) {
                Map mapB = wvVar.g().b();
                if (mapB.containsKey(c75Var2)) {
                    nn4 nn4Var = (nn4) mapB.get(c75Var2);
                    Objects.requireNonNull(nn4Var);
                    bi0 bi0VarD = nn4Var.d();
                    if (bi0VarD != null && P(nn4Var, c75Var2.z())) {
                        c75Var2.d0(bi0VarD);
                        if (this.n) {
                            this.a.n(c75Var2);
                            l3 l3Var3 = this.b;
                            if (l3Var3 != null) {
                                Objects.requireNonNull(l3Var3);
                                l3Var3.n(c75Var2);
                            }
                        }
                    }
                }
            }
        }
        for (c75 c75Var3 : wvVar.c()) {
            q60$b q60_b = (q60$b) wvVar.j().get(c75Var3);
            Objects.requireNonNull(q60_b);
            l3 l3Var4 = this.b;
            l3 l3Var5 = this.a;
            if (l3Var4 != null) {
                Objects.requireNonNull(l3Var4);
                c75Var3.d(l3Var5, l3Var4, q60_b.a, q60_b.b);
                c75Var3.c0((nn4) hw3.g((nn4) wvVar.g().b().get(c75Var3)), (nn4) ((on4) hw3.g(wvVar.h())).b().get(c75Var3));
            } else {
                c75Var3.d(l3Var5, null, q60_b.a, q60_b.b);
                c75Var3.c0((nn4) hw3.g((nn4) wvVar.g().b().get(c75Var3)), null);
            }
        }
        if (this.n) {
            this.a.j(wvVar.c());
            l3 l3Var6 = this.b;
            if (l3Var6 != null) {
                Objects.requireNonNull(l3Var6);
                l3Var6.j(wvVar.c());
            }
        }
        Iterator it2 = wvVar.c().iterator();
        while (it2.hasNext()) {
            ((c75) it2.next()).M();
        }
        this.e.clear();
        this.e.addAll(wvVar.a());
        this.f.clear();
        this.f.addAll(wvVar.b());
        this.p = wvVar.f();
        this.q = wvVar.i();
    }

    public final void s() {
        this.a.d(this.l);
        l3 l3Var = this.b;
        if (l3Var != null) {
            l3Var.d(this.l);
        }
    }

    public void v() {
        synchronized (this.m) {
            try {
                if (!this.n) {
                    if (!this.f.isEmpty()) {
                        this.a.d(this.l);
                        l3 l3Var = this.b;
                        if (l3Var != null) {
                            l3Var.d(this.l);
                        }
                    }
                    this.a.j(this.f);
                    l3 l3Var2 = this.b;
                    if (l3Var2 != null) {
                        l3Var2.j(this.f);
                    }
                    g0();
                    Iterator it = this.f.iterator();
                    while (it.hasNext()) {
                        ((c75) it.next()).M();
                    }
                    this.n = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w() {
        synchronized (this.m) {
            a40 a40VarG = this.a.g();
            this.o = a40VarG.k();
            a40VarG.o();
        }
    }

    public final wv x(Collection collection, boolean z, boolean z2) {
        on4 on4VarB;
        boolean z3 = z2;
        B(collection);
        if (!z && m0(collection)) {
            return x(collection, true, z3);
        }
        jn4 jn4VarF = F(collection, z);
        c75 c75VarZ = z(collection, jn4VarF);
        Collection<?> collectionY = y(collection, c75VarZ, jn4VarF);
        ArrayList arrayList = new ArrayList(collectionY);
        arrayList.removeAll(this.f);
        ArrayList arrayList2 = new ArrayList(collectionY);
        arrayList2.retainAll(this.f);
        ArrayList arrayList3 = new ArrayList(this.f);
        arrayList3.removeAll(collectionY);
        Map mapK = K(arrayList, this.l.j(), this.c, this.j, this.k);
        boolean zX = X(arrayList, arrayList2);
        try {
            on4 on4VarB2 = this.u.b(J(), this.a.l(), arrayList, arrayList2, this.l, this.j, this.k, zX, z3);
            try {
                if (this.b != null) {
                    pn4 pn4Var = this.u;
                    int iJ = J();
                    l3 l3Var = this.b;
                    Objects.requireNonNull(l3Var);
                    z3 = z2;
                    on4VarB = pn4Var.b(iJ, l3Var.l(), arrayList, arrayList2, this.l, this.j, this.k, zX, z3);
                } else {
                    on4VarB = null;
                }
                return new wv(collection, collectionY, arrayList, arrayList2, arrayList3, jn4VarF, c75VarZ, mapK, on4VarB2, on4VarB);
            } catch (IllegalArgumentException e) {
                e = e;
                z3 = z2;
                if (z || !b0()) {
                    throw e;
                }
                return x(collection, true, z3);
            }
        } catch (IllegalArgumentException e2) {
            e = e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    public final c75 z(Collection collection, jn4 jn4Var) {
        c75 c75VarD;
        synchronized (this.m) {
            try {
                ArrayList arrayList = new ArrayList(collection);
                if (jn4Var != null) {
                    arrayList.add(jn4Var);
                    arrayList.removeAll(jn4Var.o0());
                }
                if (!U()) {
                    c75VarD = null;
                } else if (W(arrayList)) {
                    c75VarD = a0(this.p) ? this.p : E();
                } else if (V(arrayList)) {
                    c75VarD = Y(this.p) ? this.p : D();
                } else {
                    c75VarD = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c75VarD;
    }
}

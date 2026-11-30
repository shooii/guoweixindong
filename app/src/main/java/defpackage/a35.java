package defpackage;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a35 implements Cloneable {
    public static final int[] F = {2, 1, 3, 4};
    public static final zp3 G = new a35$a();
    public static ThreadLocal H = new ThreadLocal();
    public a35$e C;
    public nd D;
    public ArrayList t;
    public ArrayList u;
    public String a = getClass().getName();
    public long b = -1;
    public long c = -1;
    public TimeInterpolator d = null;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public ArrayList g = null;
    public ArrayList h = null;
    public ArrayList i = null;
    public ArrayList j = null;
    public ArrayList k = null;
    public ArrayList l = null;
    public ArrayList m = null;
    public ArrayList n = null;
    public ArrayList o = null;
    public k35 p = new k35();
    public k35 q = new k35();
    public h35 r = null;
    public int[] s = F;
    public boolean v = false;
    public ArrayList w = new ArrayList();
    public int x = 0;
    public boolean y = false;
    public boolean z = false;
    public ArrayList A = null;
    public ArrayList B = new ArrayList();
    public zp3 E = G;

    public static boolean G(j35 j35Var, j35 j35Var2, String str) {
        Object obj = j35Var.a.get(str);
        Object obj2 = j35Var2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public static void d(k35 k35Var, View view, j35 j35Var) {
        k35Var.a.put(view, j35Var);
        int id = view.getId();
        if (id >= 0) {
            int iIndexOfKey = k35Var.b.indexOfKey(id);
            SparseArray sparseArray = k35Var.b;
            if (iIndexOfKey >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        String strF = va5.F(view);
        if (strF != null) {
            boolean zContainsKey = k35Var.d.containsKey(strF);
            nd ndVar = k35Var.d;
            if (zContainsKey) {
                ndVar.put(strF, null);
            } else {
                ndVar.put(strF, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (k35Var.c.e(itemIdAtPosition) < 0) {
                    va5.k0(view, true);
                    k35Var.c.h(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) k35Var.c.d(itemIdAtPosition);
                if (view2 != null) {
                    va5.k0(view2, false);
                    k35Var.c.h(itemIdAtPosition, null);
                }
            }
        }
    }

    public static nd w() {
        nd ndVar = (nd) H.get();
        if (ndVar != null) {
            return ndVar;
        }
        nd ndVar2 = new nd();
        H.set(ndVar2);
        return ndVar2;
    }

    public List A() {
        return this.h;
    }

    public List B() {
        return this.f;
    }

    public String[] C() {
        return null;
    }

    public j35 D(View view, boolean z) {
        h35 h35Var = this.r;
        if (h35Var != null) {
            return h35Var.D(view, z);
        }
        return (j35) (z ? this.p : this.q).a.get(view);
    }

    public boolean E(j35 j35Var, j35 j35Var2) {
        if (j35Var != null && j35Var2 != null) {
            String[] strArrC = C();
            if (strArrC != null) {
                for (String str : strArrC) {
                    if (G(j35Var, j35Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = j35Var.a.keySet().iterator();
                while (it.hasNext()) {
                    if (G(j35Var, j35Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean F(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id = view.getId();
        ArrayList arrayList3 = this.i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList4 = this.j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.k.get(i)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.l != null && va5.F(view) != null && this.l.contains(va5.F(view))) {
            return false;
        }
        if ((this.e.size() == 0 && this.f.size() == 0 && (((arrayList = this.h) == null || arrayList.isEmpty()) && ((arrayList2 = this.g) == null || arrayList2.isEmpty()))) || this.e.contains(Integer.valueOf(id)) || this.f.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.g;
        if (arrayList6 != null && arrayList6.contains(va5.F(view))) {
            return true;
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.size(); i2++) {
                if (((Class) this.h.get(i2)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void H(nd ndVar, nd ndVar2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) sparseArray.valueAt(i);
            if (view2 != null && F(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i))) != null && F(view)) {
                j35 j35Var = (j35) ndVar.get(view2);
                j35 j35Var2 = (j35) ndVar2.get(view);
                if (j35Var != null && j35Var2 != null) {
                    this.t.add(j35Var);
                    this.u.add(j35Var2);
                    ndVar.remove(view2);
                    ndVar2.remove(view);
                }
            }
        }
    }

    public final void I(nd ndVar, nd ndVar2) {
        j35 j35Var;
        for (int size = ndVar.size() - 1; size >= 0; size--) {
            View view = (View) ndVar.f(size);
            if (view != null && F(view) && (j35Var = (j35) ndVar2.remove(view)) != null && F(j35Var.b)) {
                this.t.add((j35) ndVar.h(size));
                this.u.add(j35Var);
            }
        }
    }

    public final void J(nd ndVar, nd ndVar2, hp2 hp2Var, hp2 hp2Var2) {
        View view;
        int iK = hp2Var.k();
        for (int i = 0; i < iK; i++) {
            View view2 = (View) hp2Var.l(i);
            if (view2 != null && F(view2) && (view = (View) hp2Var2.d(hp2Var.g(i))) != null && F(view)) {
                j35 j35Var = (j35) ndVar.get(view2);
                j35 j35Var2 = (j35) ndVar2.get(view);
                if (j35Var != null && j35Var2 != null) {
                    this.t.add(j35Var);
                    this.u.add(j35Var2);
                    ndVar.remove(view2);
                    ndVar2.remove(view);
                }
            }
        }
    }

    public final void K(nd ndVar, nd ndVar2, nd ndVar3, nd ndVar4) {
        View view;
        int size = ndVar3.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) ndVar3.j(i);
            if (view2 != null && F(view2) && (view = (View) ndVar4.get(ndVar3.f(i))) != null && F(view)) {
                j35 j35Var = (j35) ndVar.get(view2);
                j35 j35Var2 = (j35) ndVar2.get(view);
                if (j35Var != null && j35Var2 != null) {
                    this.t.add(j35Var);
                    this.u.add(j35Var2);
                    ndVar.remove(view2);
                    ndVar2.remove(view);
                }
            }
        }
    }

    public final void L(k35 k35Var, k35 k35Var2) {
        nd ndVar = new nd(k35Var.a);
        nd ndVar2 = new nd(k35Var2.a);
        int i = 0;
        while (true) {
            int[] iArr = this.s;
            if (i >= iArr.length) {
                c(ndVar, ndVar2);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                I(ndVar, ndVar2);
            } else if (i2 == 2) {
                K(ndVar, ndVar2, k35Var.d, k35Var2.d);
            } else if (i2 == 3) {
                H(ndVar, ndVar2, k35Var.b, k35Var2.b);
            } else if (i2 == 4) {
                J(ndVar, ndVar2, k35Var.c, k35Var2.c);
            }
            i++;
        }
    }

    public void M(View view) {
        if (this.z) {
            return;
        }
        for (int size = this.w.size() - 1; size >= 0; size--) {
            ia.b((Animator) this.w.get(size));
        }
        ArrayList arrayList = this.A;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.A.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((a35$f) arrayList2.get(i)).e(this);
            }
        }
        this.y = true;
    }

    public void N(ViewGroup viewGroup) {
        a35$d a35_d;
        this.t = new ArrayList();
        this.u = new ArrayList();
        L(this.p, this.q);
        nd ndVarW = w();
        int size = ndVarW.size();
        fh5 fh5VarD = kc5.d(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = (Animator) ndVarW.f(i);
            if (animator != null && (a35_d = (a35$d) ndVarW.get(animator)) != null && a35_d.a != null && fh5VarD.equals(a35_d.d)) {
                j35 j35Var = a35_d.c;
                View view = a35_d.a;
                j35 j35VarD = D(view, true);
                j35 j35VarS = s(view, true);
                if (j35VarD == null && j35VarS == null) {
                    j35VarS = (j35) this.q.a.get(view);
                }
                if ((j35VarD != null || j35VarS != null) && a35_d.e.E(j35Var, j35VarS)) {
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        ndVarW.remove(animator);
                    }
                }
            }
        }
        n(viewGroup, this.p, this.q, this.t, this.u);
        U();
    }

    public a35 O(a35$f a35_f) {
        ArrayList arrayList = this.A;
        if (arrayList != null) {
            arrayList.remove(a35_f);
            if (this.A.size() == 0) {
                this.A = null;
            }
        }
        return this;
    }

    public a35 P(View view) {
        this.f.remove(view);
        return this;
    }

    public void Q(View view) {
        if (this.y) {
            if (!this.z) {
                for (int size = this.w.size() - 1; size >= 0; size--) {
                    ia.c((Animator) this.w.get(size));
                }
                ArrayList arrayList = this.A;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.A.clone();
                    int size2 = arrayList2.size();
                    for (int i = 0; i < size2; i++) {
                        ((a35$f) arrayList2.get(i)).d(this);
                    }
                }
            }
            this.y = false;
        }
    }

    public final void R(Animator animator, nd ndVar) {
        if (animator != null) {
            animator.addListener(new a35$b(this, ndVar));
            e(animator);
        }
    }

    public void U() {
        b0();
        nd ndVarW = w();
        ArrayList arrayList = this.B;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Animator animator = (Animator) obj;
            if (ndVarW.containsKey(animator)) {
                b0();
                R(animator, ndVarW);
            }
        }
        this.B.clear();
        o();
    }

    public a35 V(long j) {
        this.c = j;
        return this;
    }

    public void W(a35$e a35_e) {
        this.C = a35_e;
    }

    public a35 X(TimeInterpolator timeInterpolator) {
        this.d = timeInterpolator;
        return this;
    }

    public void Y(zp3 zp3Var) {
        if (zp3Var == null) {
            this.E = G;
        } else {
            this.E = zp3Var;
        }
    }

    public a35 a(a35$f a35_f) {
        ArrayList arrayList = this.A;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A = arrayList;
        }
        arrayList.add(a35_f);
        return this;
    }

    public a35 a0(long j) {
        this.b = j;
        return this;
    }

    public a35 b(View view) {
        this.f.add(view);
        return this;
    }

    public void b0() {
        if (this.x == 0) {
            ArrayList arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((a35$f) arrayList2.get(i)).a(this);
                }
            }
            this.z = false;
        }
        this.x++;
    }

    public final void c(nd ndVar, nd ndVar2) {
        for (int i = 0; i < ndVar.size(); i++) {
            j35 j35Var = (j35) ndVar.j(i);
            if (F(j35Var.b)) {
                this.t.add(j35Var);
                this.u.add(null);
            }
        }
        for (int i2 = 0; i2 < ndVar2.size(); i2++) {
            j35 j35Var2 = (j35) ndVar2.j(i2);
            if (F(j35Var2.b)) {
                this.u.add(j35Var2);
                this.t.add(null);
            }
        }
    }

    public String c0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.c != -1) {
            str2 = str2 + "dur(" + this.c + ") ";
        }
        if (this.b != -1) {
            str2 = str2 + "dly(" + this.b + ") ";
        }
        if (this.d != null) {
            str2 = str2 + "interp(" + this.d + ") ";
        }
        if (this.e.size() <= 0 && this.f.size() <= 0) {
            return str2;
        }
        String strConcat = str2.concat("tgts(");
        if (this.e.size() > 0) {
            for (int i = 0; i < this.e.size(); i++) {
                if (i > 0) {
                    strConcat = strConcat.concat(", ");
                }
                strConcat = strConcat + this.e.get(i);
            }
        }
        if (this.f.size() > 0) {
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                if (i2 > 0) {
                    strConcat = strConcat.concat(", ");
                }
                strConcat = strConcat + this.f.get(i2);
            }
        }
        return strConcat.concat(")");
    }

    public void cancel() {
        for (int size = this.w.size() - 1; size >= 0; size--) {
            ((Animator) this.w.get(size)).cancel();
        }
        ArrayList arrayList = this.A;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.A.clone();
        int size2 = arrayList2.size();
        for (int i = 0; i < size2; i++) {
            ((a35$f) arrayList2.get(i)).c(this);
        }
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return l();
    }

    public void e(Animator animator) {
        if (animator == null) {
            o();
            return;
        }
        if (p() >= 0) {
            animator.setDuration(p());
        }
        if (x() >= 0) {
            animator.setStartDelay(x() + animator.getStartDelay());
        }
        if (r() != null) {
            animator.setInterpolator(r());
        }
        animator.addListener(new a35$c(this));
        animator.start();
    }

    public abstract void f(j35 j35Var);

    public final void g(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList arrayList = this.i;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList arrayList2 = this.j;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.k;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i = 0; i < size; i++) {
                        if (((Class) this.k.get(i)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    j35 j35Var = new j35(view);
                    if (z) {
                        i(j35Var);
                    } else {
                        f(j35Var);
                    }
                    j35Var.c.add(this);
                    h(j35Var);
                    if (z) {
                        d(this.p, view, j35Var);
                    } else {
                        d(this.q, view, j35Var);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.m;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList arrayList5 = this.n;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.o;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (((Class) this.o.get(i2)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                g(viewGroup.getChildAt(i3), z);
                            }
                        }
                    }
                }
            }
        }
    }

    public abstract void i(j35 j35Var);

    public void j(ViewGroup viewGroup, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        nd ndVar;
        k(z);
        if ((this.e.size() > 0 || this.f.size() > 0) && (((arrayList = this.g) == null || arrayList.isEmpty()) && ((arrayList2 = this.h) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.e.size(); i++) {
                View viewFindViewById = viewGroup.findViewById(((Integer) this.e.get(i)).intValue());
                if (viewFindViewById != null) {
                    j35 j35Var = new j35(viewFindViewById);
                    if (z) {
                        i(j35Var);
                    } else {
                        f(j35Var);
                    }
                    j35Var.c.add(this);
                    h(j35Var);
                    if (z) {
                        d(this.p, viewFindViewById, j35Var);
                    } else {
                        d(this.q, viewFindViewById, j35Var);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                View view = (View) this.f.get(i2);
                j35 j35Var2 = new j35(view);
                if (z) {
                    i(j35Var2);
                } else {
                    f(j35Var2);
                }
                j35Var2.c.add(this);
                h(j35Var2);
                if (z) {
                    d(this.p, view, j35Var2);
                } else {
                    d(this.q, view, j35Var2);
                }
            }
        } else {
            g(viewGroup, z);
        }
        if (z || (ndVar = this.D) == null) {
            return;
        }
        int size = ndVar.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add(this.p.d.remove((String) this.D.f(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.p.d.put((String) this.D.j(i4), view2);
            }
        }
    }

    public void k(boolean z) {
        if (z) {
            this.p.a.clear();
            this.p.b.clear();
            this.p.c.a();
        } else {
            this.q.a.clear();
            this.q.b.clear();
            this.q.c.a();
        }
    }

    public a35 l() {
        try {
            a35 a35Var = (a35) super.clone();
            a35Var.B = new ArrayList();
            a35Var.p = new k35();
            a35Var.q = new k35();
            a35Var.t = null;
            a35Var.u = null;
            return a35Var;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator m(ViewGroup viewGroup, j35 j35Var, j35 j35Var2) {
        return null;
    }

    public void n(ViewGroup viewGroup, k35 k35Var, k35 k35Var2, ArrayList arrayList, ArrayList arrayList2) {
        View view;
        Animator animator;
        j35 j35Var;
        View view2;
        Animator animator2;
        nd ndVarW = w();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            j35 j35Var2 = (j35) arrayList.get(i);
            j35 j35Var3 = (j35) arrayList2.get(i);
            if (j35Var2 != null && !j35Var2.c.contains(this)) {
                j35Var2 = null;
            }
            if (j35Var3 != null && !j35Var3.c.contains(this)) {
                j35Var3 = null;
            }
            if ((j35Var2 != null || j35Var3 != null) && (j35Var2 == null || j35Var3 == null || E(j35Var2, j35Var3))) {
                Animator animatorM = m(viewGroup, j35Var2, j35Var3);
                if (animatorM != null) {
                    if (j35Var3 != null) {
                        View view3 = j35Var3.b;
                        String[] strArrC = C();
                        if (strArrC != null && strArrC.length > 0) {
                            j35Var = new j35(view3);
                            j35 j35Var4 = (j35) k35Var2.a.get(view3);
                            if (j35Var4 != null) {
                                int i2 = 0;
                                while (i2 < strArrC.length) {
                                    Map map = j35Var.a;
                                    String[] strArr = strArrC;
                                    String str = strArr[i2];
                                    map.put(str, j35Var4.a.get(str));
                                    i2++;
                                    strArrC = strArr;
                                }
                            }
                            int size2 = ndVarW.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    view2 = view3;
                                    animator2 = animatorM;
                                    break;
                                }
                                a35$d a35_d = (a35$d) ndVarW.get((Animator) ndVarW.f(i3));
                                if (a35_d.c != null && a35_d.a == view3) {
                                    view2 = view3;
                                    if (a35_d.b.equals(t()) && a35_d.c.equals(j35Var)) {
                                        animator2 = null;
                                        break;
                                    }
                                } else {
                                    view2 = view3;
                                }
                                i3++;
                                view3 = view2;
                            }
                        } else {
                            view2 = view3;
                            animator2 = animatorM;
                            j35Var = null;
                        }
                        animator = animator2;
                        view = view2;
                    } else {
                        view = j35Var2.b;
                        animator = animatorM;
                        j35Var = null;
                    }
                    if (animator != null) {
                        ndVarW.put(animator, new a35$d(view, t(), this, kc5.d(viewGroup), j35Var));
                        this.B.add(animator);
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                Animator animator3 = (Animator) this.B.get(sparseIntArray.keyAt(i4));
                animator3.setStartDelay((((long) sparseIntArray.valueAt(i4)) - Long.MAX_VALUE) + animator3.getStartDelay());
            }
        }
    }

    public void o() {
        int i = this.x - 1;
        this.x = i;
        if (i == 0) {
            ArrayList arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((a35$f) arrayList2.get(i2)).b(this);
                }
            }
            for (int i3 = 0; i3 < this.p.c.k(); i3++) {
                View view = (View) this.p.c.l(i3);
                if (view != null) {
                    va5.k0(view, false);
                }
            }
            for (int i4 = 0; i4 < this.q.c.k(); i4++) {
                View view2 = (View) this.q.c.l(i4);
                if (view2 != null) {
                    va5.k0(view2, false);
                }
            }
            this.z = true;
        }
    }

    public long p() {
        return this.c;
    }

    public a35$e q() {
        return this.C;
    }

    public TimeInterpolator r() {
        return this.d;
    }

    public j35 s(View view, boolean z) {
        h35 h35Var = this.r;
        if (h35Var != null) {
            return h35Var.s(view, z);
        }
        ArrayList arrayList = z ? this.t : this.u;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            j35 j35Var = (j35) arrayList.get(i);
            if (j35Var == null) {
                return null;
            }
            if (j35Var.b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (j35) (z ? this.u : this.t).get(i);
        }
        return null;
    }

    public String t() {
        return this.a;
    }

    public String toString() {
        return c0("");
    }

    public zp3 u() {
        return this.E;
    }

    public g35 v() {
        return null;
    }

    public long x() {
        return this.b;
    }

    public List y() {
        return this.e;
    }

    public List z() {
        return this.g;
    }

    public void Z(g35 g35Var) {
    }

    public void h(j35 j35Var) {
    }
}

package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ud implements Collection, Set, yh2 {
    public int[] a;
    public Object[] b;
    public int c;

    public ud(int i) {
        this.a = bk0.a;
        this.b = bk0.c;
        if (i > 0) {
            wd.a(this, i);
        }
    }

    public final void a(int i) {
        int iG = g();
        if (d().length < i) {
            int[] iArrD = d();
            Object[] objArrC = c();
            wd.a(this, i);
            if (g() > 0) {
                ae.i(iArrD, d(), 0, 0, g(), 6, (Object) null);
                ae.j(objArrC, c(), 0, 0, g(), 6, (Object) null);
            }
        }
        if (g() == iG) {
            return;
        }
        td.a();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i;
        int iC;
        int iG = g();
        if (obj == null) {
            iC = wd.d(this);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iC = wd.c(this, obj, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i2 = ~iC;
        if (iG >= d().length) {
            int i3 = 8;
            if (iG >= 8) {
                i3 = (iG >> 1) + iG;
            } else if (iG < 4) {
                i3 = 4;
            }
            int[] iArrD = d();
            Object[] objArrC = c();
            wd.a(this, i3);
            if (iG != g()) {
                td.a();
                return false;
            }
            if (!(d().length == 0)) {
                ae.i(iArrD, d(), 0, 0, iArrD.length, 6, (Object) null);
                ae.j(objArrC, c(), 0, 0, objArrC.length, 6, (Object) null);
            }
        }
        if (i2 < iG) {
            int i4 = i2 + 1;
            ae.e(d(), d(), i4, i2, iG);
            ae.g(c(), c(), i4, i2, iG);
        }
        if (iG != g() || i2 >= d().length) {
            td.a();
            return false;
        }
        d()[i2] = i;
        c()[i2] = obj;
        m(g() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        collection.getClass();
        a(g() + collection.size());
        Iterator it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final Object[] c() {
        return this.b;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (g() != 0) {
            j(bk0.a);
            i(bk0.c);
            m(0);
        }
        if (g() == 0) {
            return;
        }
        td.a();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int[] d() {
        return this.a;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int iG = g();
            for (int i = 0; i < iG; i++) {
                if (!((Set) obj).contains(n(i))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public int f() {
        return this.c;
    }

    public final int g() {
        return this.c;
    }

    public final Object h(int i) {
        int i2;
        Object[] objArr;
        int iG = g();
        Object obj = c()[i];
        if (iG <= 1) {
            clear();
            return obj;
        }
        int i3 = iG - 1;
        if (d().length <= 8 || g() >= d().length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                ae.e(d(), d(), i, i4, iG);
                ae.g(c(), c(), i, i4, iG);
            }
            c()[i3] = null;
        } else {
            int iG2 = g() > 8 ? g() + (g() >> 1) : 8;
            int[] iArrD = d();
            Object[] objArrC = c();
            wd.a(this, iG2);
            if (i > 0) {
                ae.i(iArrD, d(), 0, 0, i, 6, (Object) null);
                objArr = objArrC;
                ae.j(objArr, c(), 0, 0, i, 6, (Object) null);
                i2 = i;
            } else {
                i2 = i;
                objArr = objArrC;
            }
            if (i2 < i3) {
                int i5 = i2 + 1;
                ae.e(iArrD, d(), i2, i5, iG);
                ae.g(objArr, c(), i2, i5, iG);
            }
        }
        if (iG == g()) {
            m(i3);
            return obj;
        }
        td.a();
        return null;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrD = d();
        int iG = g();
        int i = 0;
        for (int i2 = 0; i2 < iG; i2++) {
            i += iArrD[i2];
        }
        return i;
    }

    public final void i(Object[] objArr) {
        objArr.getClass();
        this.b = objArr;
    }

    public final int indexOf(Object obj) {
        return obj == null ? wd.d(this) : wd.c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return g() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new ud$a(this);
    }

    public final void j(int[] iArr) {
        iArr.getClass();
        this.a = iArr;
    }

    public final void m(int i) {
        this.c = i;
    }

    public final Object n(int i) {
        return c()[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        h(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int iG = g() - 1; -1 < iG; iG--) {
            if (!pf0.O(collection, c()[iG])) {
                h(iG);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return f();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        Object[] objArrA = vd.a(objArr, this.c);
        ae.g(this.b, objArrA, 0, 0, this.c);
        objArrA.getClass();
        return objArrA;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(g() * 14);
        sb.append('{');
        int iG = g();
        for (int i = 0; i < iG; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object objN = n(i);
            if (objN != this) {
                sb.append(objN);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public ud() {
        this(0, 1, null);
    }

    public /* synthetic */ ud(int i, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return ae.l(this.b, 0, this.c);
    }
}

package defpackage;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class mi6 extends AbstractMap {
    public Object[] a;
    public int b;
    public Map c;
    public boolean d;
    public volatile gi6 e;
    public Map f;

    public /* synthetic */ mi6(ji6 ji6Var) {
        Map map = Collections.EMPTY_MAP;
        this.c = map;
        this.f = map;
    }

    public static /* bridge */ /* synthetic */ int b(mi6 mi6Var) {
        return mi6Var.b;
    }

    public static /* bridge */ /* synthetic */ Object e(mi6 mi6Var, int i) {
        return mi6Var.m(i);
    }

    public static /* bridge */ /* synthetic */ Map h(mi6 mi6Var) {
        return mi6Var.c;
    }

    public static /* bridge */ /* synthetic */ void i(mi6 mi6Var) {
        mi6Var.o();
    }

    public static /* bridge */ /* synthetic */ Object[] k(mi6 mi6Var) {
        return mi6Var.a;
    }

    public void a() {
        if (this.d) {
            return;
        }
        this.c = this.c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.c);
        this.f = this.f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f);
        this.d = true;
    }

    public final int c() {
        return this.b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        o();
        if (this.b != 0) {
            this.a = null;
            this.b = 0;
        }
        if (this.c.isEmpty()) {
            return;
        }
        this.c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return l(comparable) >= 0 || this.c.containsKey(comparable);
    }

    public final Iterable d() {
        return this.c.isEmpty() ? Collections.EMPTY_SET : this.c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.e == null) {
            this.e = new gi6(this, null);
        }
        return this.e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mi6)) {
            return super.equals(obj);
        }
        mi6 mi6Var = (mi6) obj;
        int size = size();
        if (size != mi6Var.size()) {
            return false;
        }
        int i = this.b;
        if (i != mi6Var.b) {
            return entrySet().equals(mi6Var.entrySet());
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!g(i2).equals(mi6Var.g(i2))) {
                return false;
            }
        }
        if (i != size) {
            return this.c.equals(mi6Var.c);
        }
        return true;
    }

    public final Object f(Comparable comparable, Object obj) {
        o();
        int iL = l(comparable);
        if (iL >= 0) {
            return ((uh6) this.a[iL]).setValue(obj);
        }
        o();
        Object[] objArr = this.a;
        if (objArr == null) {
            objArr = new Object[16];
            this.a = objArr;
        }
        int i = -(iL + 1);
        if (i >= 16) {
            return n().put(comparable, obj);
        }
        if (this.b == 16) {
            uh6 uh6Var = (uh6) objArr[15];
            this.b = 15;
            n().put(uh6Var.a(), uh6Var.getValue());
        }
        Object[] objArr2 = this.a;
        int length = objArr2.length;
        System.arraycopy(objArr2, i, objArr2, i + 1, 15 - i);
        this.a[i] = new uh6(this, comparable, obj);
        this.b++;
        return null;
    }

    public final Map$Entry g(int i) {
        if (i < this.b) {
            return (uh6) this.a[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iL = l(comparable);
        return iL >= 0 ? ((uh6) this.a[iL]).getValue() : this.c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.a[i2].hashCode();
        }
        return this.c.size() > 0 ? iHashCode + this.c.hashCode() : iHashCode;
    }

    public final boolean j() {
        return this.d;
    }

    public final int l(Comparable comparable) {
        int i = this.b;
        int i2 = i - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int iCompareTo = comparable.compareTo(((uh6) this.a[i2]).a());
            if (iCompareTo > 0) {
                return -(i + 1);
            }
            if (iCompareTo == 0) {
                return i2;
            }
        }
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int iCompareTo2 = comparable.compareTo(((uh6) this.a[i4]).a());
            if (iCompareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        return -(i3 + 1);
    }

    public final Object m(int i) {
        o();
        Object value = ((uh6) this.a[i]).getValue();
        Object[] objArr = this.a;
        System.arraycopy(objArr, i + 1, objArr, i, (this.b - i) - 1);
        this.b--;
        if (!this.c.isEmpty()) {
            Iterator it = n().entrySet().iterator();
            Object[] objArr2 = this.a;
            int i2 = this.b;
            Map$Entry map$Entry = (Map$Entry) it.next();
            objArr2[i2] = new uh6(this, (Comparable) map$Entry.getKey(), map$Entry.getValue());
            this.b++;
            it.remove();
        }
        return value;
    }

    public final SortedMap n() {
        o();
        if (this.c.isEmpty() && !(this.c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.c = treeMap;
            this.f = treeMap.descendingMap();
        }
        return (SortedMap) this.c;
    }

    public final void o() {
        if (this.d) {
            p71.a();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return f((Comparable) obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        o();
        Comparable comparable = (Comparable) obj;
        int iL = l(comparable);
        if (iL >= 0) {
            return m(iL);
        }
        if (this.c.isEmpty()) {
            return null;
        }
        return this.c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.b + this.c.size();
    }
}

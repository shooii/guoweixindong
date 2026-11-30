package com.google.common.collect;

import defpackage.co3;
import defpackage.df0;
import defpackage.fw3;
import java.util.AbstractMap$SimpleImmutableEntry;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r$b {
    public Comparator a;
    public Object[] b;
    public int c;
    public boolean d;
    public r$b$a e;

    public r$b(int i) {
        this.b = new Object[i * 2];
        this.c = 0;
        this.d = false;
    }

    private void f(int i) {
        int i2 = i * 2;
        Object[] objArr = this.b;
        if (i2 > objArr.length) {
            this.b = Arrays.copyOf(objArr, o$b.f(objArr.length, i2));
            this.d = false;
        }
    }

    public static void l(Object[] objArr, int i, Comparator comparator) {
        Map$Entry[] map$EntryArr = new Map$Entry[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 2;
            Object obj = objArr[i3];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i3 + 1];
            Objects.requireNonNull(obj2);
            map$EntryArr[i2] = new AbstractMap$SimpleImmutableEntry(obj, obj2);
        }
        Arrays.sort(map$EntryArr, 0, i, co3.from(comparator).onResultOf(z.y()));
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = i4 * 2;
            objArr[i5] = map$EntryArr[i4].getKey();
            objArr[i5 + 1] = map$EntryArr[i4].getValue();
        }
    }

    public r a() {
        return d();
    }

    public final r b(boolean z) {
        Object[] objArrG;
        r$b$a r_b_a;
        r$b$a r_b_a2;
        if (z && (r_b_a2 = this.e) != null) {
            throw r_b_a2.a();
        }
        int length = this.c;
        if (this.a == null) {
            objArrG = this.b;
        } else {
            if (this.d) {
                this.b = Arrays.copyOf(this.b, length * 2);
            }
            objArrG = this.b;
            if (!z) {
                objArrG = g(objArrG, this.c);
                if (objArrG.length < this.b.length) {
                    length = objArrG.length >>> 1;
                }
            }
            l(objArrG, length, this.a);
        }
        this.d = true;
        j0 j0VarCreate = j0.create(length, objArrG, this);
        if (!z || (r_b_a = this.e) == null) {
            return j0VarCreate;
        }
        throw r_b_a.a();
    }

    public r c() {
        return b(false);
    }

    public r d() {
        return b(true);
    }

    public r$b e(r$b r_b) {
        fw3.n(r_b);
        f(this.c + r_b.c);
        System.arraycopy(r_b.b, 0, this.b, this.c * 2, r_b.c * 2);
        this.c += r_b.c;
        return this;
    }

    public final Object[] g(Object[] objArr, int i) {
        HashSet hashSet = new HashSet();
        BitSet bitSet = new BitSet();
        for (int i2 = i - 1; i2 >= 0; i2--) {
            Object obj = objArr[i2 * 2];
            Objects.requireNonNull(obj);
            if (!hashSet.add(obj)) {
                bitSet.set(i2);
            }
        }
        if (bitSet.isEmpty()) {
            return objArr;
        }
        Object[] objArr2 = new Object[(i - bitSet.cardinality()) * 2];
        int i3 = 0;
        int i4 = 0;
        while (i3 < i * 2) {
            if (bitSet.get(i3 >>> 1)) {
                i3 += 2;
            } else {
                int i5 = i4 + 1;
                int i6 = i3 + 1;
                Object obj2 = objArr[i3];
                Objects.requireNonNull(obj2);
                objArr2[i4] = obj2;
                i4 += 2;
                i3 += 2;
                Object obj3 = objArr[i6];
                Objects.requireNonNull(obj3);
                objArr2[i5] = obj3;
            }
        }
        return objArr2;
    }

    public r$b h(Object obj, Object obj2) {
        f(this.c + 1);
        df0.a(obj, obj2);
        Object[] objArr = this.b;
        int i = this.c;
        objArr[i * 2] = obj;
        objArr[(i * 2) + 1] = obj2;
        this.c = i + 1;
        return this;
    }

    public r$b i(Map$Entry map$Entry) {
        return h(map$Entry.getKey(), map$Entry.getValue());
    }

    public r$b j(Iterable iterable) {
        if (iterable instanceof Collection) {
            f(this.c + ((Collection) iterable).size());
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            i((Map$Entry) it.next());
        }
        return this;
    }

    public r$b k(Map map) {
        return j(map.entrySet());
    }

    public r$b() {
        this(4);
    }
}

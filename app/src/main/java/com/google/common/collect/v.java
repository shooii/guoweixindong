package com.google.common.collect;

import defpackage.d63;
import defpackage.df0;
import defpackage.e65;
import defpackage.fw3;
import defpackage.qz1;
import defpackage.wi4;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.stream.Collector;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class v extends o implements Set {
    private static final int CUTOFF = 751619276;
    private static final double DESIRED_LOAD_FACTOR = 0.7d;
    static final int MAX_TABLE_SIZE = 1073741824;
    private static final long serialVersionUID = 912559;

    @CheckForNull
    private transient p asList;

    public static /* synthetic */ boolean access$000(int i, int i2) {
        return shouldTrim(i, i2);
    }

    public static /* synthetic */ v access$100(int i, Object[] objArr) {
        return construct(i, objArr);
    }

    public static <E> v$a builder() {
        return new v$a();
    }

    public static <E> v$a builderWithExpectedSize(int i) {
        df0.b(i, "expectedSize");
        return new v$a(i, true);
    }

    public static int chooseTableSize(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= CUTOFF) {
            fw3.e(iMax < MAX_TABLE_SIZE, "collection too large");
            return MAX_TABLE_SIZE;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * DESIRED_LOAD_FACTOR < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    private static <E> v construct(int i, Object... objArr) {
        if (i == 0) {
            return of();
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return of(obj);
        }
        int iChooseTableSize = chooseTableSize(i);
        Object[] objArr2 = new Object[iChooseTableSize];
        int i2 = iChooseTableSize - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object objA = d63.a(objArr[i5], i5);
            int iHashCode = objA.hashCode();
            int iB = qz1.b(iHashCode);
            while (true) {
                int i6 = iB & i2;
                Object obj2 = objArr2[i6];
                if (obj2 == null) {
                    objArr[i4] = objA;
                    objArr2[i6] = objA;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iB++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new wi4(obj3);
        }
        if (chooseTableSize(i4) < iChooseTableSize / 2) {
            return construct(i4, objArr);
        }
        if (shouldTrim(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new l0(objArr, i3, objArr2, i2, i4);
    }

    public static <E> v copyOf(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return of();
        }
        E next = it.next();
        return !it.hasNext() ? of((Object) next) : new v$a().j(next).m(it).o();
    }

    @SafeVarargs
    public static <E> v of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        fw3.e(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return construct(length, objArr);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private static boolean shouldTrim(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    public static <E> Collector<E, ?, v> toImmutableSet() {
        return h.z();
    }

    @Override // com.google.common.collect.o
    public p asList() {
        p pVar = this.asList;
        if (pVar != null) {
            return pVar;
        }
        p pVarCreateAsList = createAsList();
        this.asList = pVarCreateAsList;
        return pVarCreateAsList;
    }

    public p createAsList() {
        return p.asImmutableList(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof v) && isHashCodeFast() && ((v) obj).isHashCodeFast() && hashCode() != obj.hashCode()) {
            return false;
        }
        return p0.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return p0.d(this);
    }

    public boolean isHashCodeFast() {
        return false;
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public abstract e65 iterator();

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // com.google.common.collect.o
    public Object writeReplace() {
        return new v$b(toArray());
    }

    public static <E> v copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return copyOf((Collection) iterable);
        }
        return copyOf(iterable.iterator());
    }

    public static <E> v of(E e) {
        return new wi4(e);
    }

    public static <E> v copyOf(Collection<? extends E> collection) {
        if ((collection instanceof v) && !(collection instanceof SortedSet)) {
            v vVar = (v) collection;
            if (!vVar.isPartialView()) {
                return vVar;
            }
        }
        Object[] array = collection.toArray();
        return construct(array.length, array);
    }

    public static <E> v of(E e, E e2) {
        return construct(2, e, e2);
    }

    public static <E> v of(E e, E e2, E e3) {
        return construct(3, e, e2, e3);
    }

    public static <E> v of(E e, E e2, E e3, E e4) {
        return construct(4, e, e2, e3, e4);
    }

    public static <E> v of(E e, E e2, E e3, E e4, E e5) {
        return construct(5, e, e2, e3, e4, e5);
    }

    public static <E> v of() {
        return l0.EMPTY;
    }

    public static <E> v copyOf(E[] eArr) {
        int length = eArr.length;
        if (length == 0) {
            return of();
        }
        if (length != 1) {
            return construct(eArr.length, (Object[]) eArr.clone());
        }
        return of((Object) eArr[0]);
    }
}

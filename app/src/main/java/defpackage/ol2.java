package defpackage;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ol2 extends c1 implements List, RandomAccess, Serializable, zh2 {
    private static final ol2$b Companion = new ol2$b(null);
    private static final ol2 Empty;
    private Object[] backing;
    private boolean isReadOnly;
    private int length;

    static {
        ol2 ol2Var = new ol2(0);
        ol2Var.isReadOnly = true;
        Empty = ol2Var;
    }

    public ol2(int i) {
        this.backing = pl2.d(i);
    }

    public static final /* synthetic */ void access$addAllInternal(ol2 ol2Var, int i, Collection collection, int i2) {
        ol2Var.addAllInternal(i, collection, i2);
    }

    public static final /* synthetic */ void access$addAtInternal(ol2 ol2Var, int i, Object obj) {
        ol2Var.addAtInternal(i, obj);
    }

    public static final /* synthetic */ Object[] access$getBacking$p(ol2 ol2Var) {
        return ol2Var.backing;
    }

    public static final /* synthetic */ int access$getLength$p(ol2 ol2Var) {
        return ol2Var.length;
    }

    /* JADX INFO: renamed from: access$getModCount$p$s-2084097795, reason: not valid java name */
    public static final /* synthetic */ int m273access$getModCount$p$s2084097795(ol2 ol2Var) {
        return ((AbstractList) ol2Var).modCount;
    }

    public static final /* synthetic */ boolean access$isReadOnly$p(ol2 ol2Var) {
        return ol2Var.isReadOnly;
    }

    public static final /* synthetic */ Object access$removeAtInternal(ol2 ol2Var, int i) {
        return ol2Var.removeAtInternal(i);
    }

    public static final /* synthetic */ void access$removeRangeInternal(ol2 ol2Var, int i, int i2) {
        ol2Var.removeRangeInternal(i, i2);
    }

    public static final /* synthetic */ int access$retainOrRemoveAllInternal(ol2 ol2Var, int i, int i2, Collection collection, boolean z) {
        return ol2Var.retainOrRemoveAllInternal(i, i2, collection, z);
    }

    private final void addAllInternal(int i, Collection<Object> collection, int i2) {
        registerModification();
        insertAtInternal(i, i2);
        Iterator<Object> it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.backing[i + i3] = it.next();
        }
    }

    private final void addAtInternal(int i, Object obj) {
        registerModification();
        insertAtInternal(i, 1);
        this.backing[i] = obj;
    }

    private final void checkIsMutable() {
        if (this.isReadOnly) {
            p71.a();
        }
    }

    private final boolean contentEquals(List<?> list) {
        return pl2.a(this.backing, 0, this.length, list);
    }

    private final void ensureCapacityInternal(int i) {
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.backing;
        if (i > objArr.length) {
            this.backing = pl2.e(this.backing, x0.Companion.e(objArr.length, i));
        }
    }

    private final void ensureExtraCapacity(int i) {
        ensureCapacityInternal(this.length + i);
    }

    private final void insertAtInternal(int i, int i2) {
        ensureExtraCapacity(i2);
        Object[] objArr = this.backing;
        ae.g(objArr, objArr, i + i2, i, this.length);
        this.length += i2;
    }

    private final void registerModification() {
        ((AbstractList) this).modCount++;
    }

    private final Object removeAtInternal(int i) {
        registerModification();
        Object[] objArr = this.backing;
        Object obj = objArr[i];
        ae.g(objArr, objArr, i, i + 1, this.length);
        pl2.f(this.backing, this.length - 1);
        this.length--;
        return obj;
    }

    private final void removeRangeInternal(int i, int i2) {
        if (i2 > 0) {
            registerModification();
        }
        Object[] objArr = this.backing;
        ae.g(objArr, objArr, i, i + i2, this.length);
        Object[] objArr2 = this.backing;
        int i3 = this.length;
        pl2.g(objArr2, i3 - i2, i3);
        this.length -= i2;
    }

    private final int retainOrRemoveAllInternal(int i, int i2, Collection<Object> collection, boolean z) {
        Object[] objArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr = this.backing;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(objArr[i5]) == z) {
                Object[] objArr2 = this.backing;
                i3++;
                objArr2[i4 + i] = objArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        ae.g(objArr, objArr, i + i4, i2 + i, this.length);
        Object[] objArr3 = this.backing;
        int i7 = this.length;
        pl2.g(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            registerModification();
        }
        this.length -= i6;
        return i6;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new se4(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        checkIsMutable();
        x0.Companion.c(i, this.length);
        addAtInternal(i, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<Object> collection) {
        collection.getClass();
        checkIsMutable();
        x0.Companion.c(i, this.length);
        int size = collection.size();
        addAllInternal(i, collection, size);
        return size > 0;
    }

    public final List<Object> build() {
        checkIsMutable();
        this.isReadOnly = true;
        return this.length > 0 ? this : Empty;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        checkIsMutable();
        removeRangeInternal(0, this.length);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && contentEquals((List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        x0.Companion.b(i, this.length);
        return this.backing[i];
    }

    @Override // defpackage.c1
    public int getSize() {
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return pl2.b(this.backing, 0, this.length);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i = 0; i < this.length; i++) {
            if (nc2.a(this.backing[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<Object> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i = this.length - 1; i >= 0; i--) {
            if (nc2.a(this.backing[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<Object> listIterator(int i) {
        x0.Companion.c(i, this.length);
        return new ol2$c(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        checkIsMutable();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        collection.getClass();
        checkIsMutable();
        return retainOrRemoveAllInternal(0, this.length, collection, false) > 0;
    }

    @Override // defpackage.c1
    public Object removeAt(int i) {
        checkIsMutable();
        x0.Companion.b(i, this.length);
        return removeAtInternal(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        collection.getClass();
        checkIsMutable();
        return retainOrRemoveAllInternal(0, this.length, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        checkIsMutable();
        x0.Companion.b(i, this.length);
        Object[] objArr = this.backing;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<Object> subList(int i, int i2) {
        x0.Companion.d(i, i2, this.length);
        return new ol2$a(this.backing, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        int length = tArr.length;
        int i = this.length;
        Object[] objArr = this.backing;
        if (length >= i) {
            ae.g(objArr, tArr, 0, 0, i);
            return (T[]) gf0.f(this.length, tArr);
        }
        T[] tArr2 = (T[]) Arrays.copyOfRange(objArr, 0, i, tArr.getClass());
        tArr2.getClass();
        return tArr2;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return pl2.c(this.backing, 0, this.length, this);
    }

    public ol2() {
        this(0, 1, null);
    }

    public /* synthetic */ ol2(int i, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<Object> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        checkIsMutable();
        addAtInternal(this.length, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<Object> collection) {
        collection.getClass();
        checkIsMutable();
        int size = collection.size();
        addAllInternal(this.length, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return ae.l(this.backing, 0, this.length);
    }
}

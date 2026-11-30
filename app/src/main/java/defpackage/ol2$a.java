package defpackage;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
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
public final class ol2$a extends c1 implements List, RandomAccess, Serializable, zh2 {
    private Object[] backing;
    private int length;
    private final int offset;
    private final ol2$a parent;
    private final ol2 root;

    public ol2$a(Object[] objArr, int i, int i2, ol2$a ol2_a, ol2 ol2Var) {
        objArr.getClass();
        ol2Var.getClass();
        this.backing = objArr;
        this.offset = i;
        this.length = i2;
        this.parent = ol2_a;
        this.root = ol2Var;
        ((AbstractList) this).modCount = ol2.m273access$getModCount$p$s2084097795(ol2Var);
    }

    public static final /* synthetic */ Object[] access$getBacking$p(ol2$a ol2_a) {
        return ol2_a.backing;
    }

    public static final /* synthetic */ int access$getLength$p(ol2$a ol2_a) {
        return ol2_a.length;
    }

    public static final /* synthetic */ int access$getModCount$p$s1462993667(ol2$a ol2_a) {
        return ((AbstractList) ol2_a).modCount;
    }

    public static final /* synthetic */ int access$getOffset$p(ol2$a ol2_a) {
        return ol2_a.offset;
    }

    public static final /* synthetic */ ol2 access$getRoot$p(ol2$a ol2_a) {
        return ol2_a.root;
    }

    private final void addAllInternal(int i, Collection<Object> collection, int i2) {
        registerModification();
        ol2$a ol2_a = this.parent;
        if (ol2_a != null) {
            ol2_a.addAllInternal(i, collection, i2);
        } else {
            ol2.access$addAllInternal(this.root, i, collection, i2);
        }
        this.backing = ol2.access$getBacking$p(this.root);
        this.length += i2;
    }

    private final void addAtInternal(int i, Object obj) {
        registerModification();
        ol2$a ol2_a = this.parent;
        if (ol2_a != null) {
            ol2_a.addAtInternal(i, obj);
        } else {
            ol2.access$addAtInternal(this.root, i, obj);
        }
        this.backing = ol2.access$getBacking$p(this.root);
        this.length++;
    }

    private final void checkForComodification() {
        if (ol2.m273access$getModCount$p$s2084097795(this.root) == ((AbstractList) this).modCount) {
            return;
        }
        td.a();
    }

    private final void checkIsMutable() {
        if (isReadOnly()) {
            p71.a();
        }
    }

    private final boolean contentEquals(List<?> list) {
        return pl2.a(this.backing, this.offset, this.length, list);
    }

    private final boolean isReadOnly() {
        return ol2.access$isReadOnly$p(this.root);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final void registerModification() {
        ((AbstractList) this).modCount++;
    }

    private final Object removeAtInternal(int i) {
        registerModification();
        ol2$a ol2_a = this.parent;
        Object objRemoveAtInternal = ol2_a != null ? ol2_a.removeAtInternal(i) : ol2.access$removeAtInternal(this.root, i);
        this.length--;
        return objRemoveAtInternal;
    }

    private final void removeRangeInternal(int i, int i2) {
        if (i2 > 0) {
            registerModification();
        }
        ol2$a ol2_a = this.parent;
        if (ol2_a != null) {
            ol2_a.removeRangeInternal(i, i2);
        } else {
            ol2.access$removeRangeInternal(this.root, i, i2);
        }
        this.length -= i2;
    }

    private final int retainOrRemoveAllInternal(int i, int i2, Collection<Object> collection, boolean z) {
        ol2$a ol2_a = this.parent;
        int iRetainOrRemoveAllInternal = ol2_a != null ? ol2_a.retainOrRemoveAllInternal(i, i2, collection, z) : ol2.access$retainOrRemoveAllInternal(this.root, i, i2, collection, z);
        if (iRetainOrRemoveAllInternal > 0) {
            registerModification();
        }
        this.length -= iRetainOrRemoveAllInternal;
        return iRetainOrRemoveAllInternal;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (isReadOnly()) {
            return new se4(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        checkIsMutable();
        checkForComodification();
        x0.Companion.c(i, this.length);
        addAtInternal(this.offset + i, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<Object> collection) {
        collection.getClass();
        checkIsMutable();
        checkForComodification();
        x0.Companion.c(i, this.length);
        int size = collection.size();
        addAllInternal(this.offset + i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        checkIsMutable();
        checkForComodification();
        removeRangeInternal(this.offset, this.length);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        checkForComodification();
        if (obj != this) {
            return (obj instanceof List) && contentEquals((List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        checkForComodification();
        x0.Companion.b(i, this.length);
        return this.backing[this.offset + i];
    }

    @Override // defpackage.c1
    public int getSize() {
        checkForComodification();
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        checkForComodification();
        return pl2.b(this.backing, this.offset, this.length);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        checkForComodification();
        for (int i = 0; i < this.length; i++) {
            if (nc2.a(this.backing[this.offset + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        checkForComodification();
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<Object> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        checkForComodification();
        for (int i = this.length - 1; i >= 0; i--) {
            if (nc2.a(this.backing[this.offset + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<Object> listIterator(int i) {
        checkForComodification();
        x0.Companion.c(i, this.length);
        return new ol2$a$a(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        checkIsMutable();
        checkForComodification();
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
        checkForComodification();
        return retainOrRemoveAllInternal(this.offset, this.length, collection, false) > 0;
    }

    @Override // defpackage.c1
    public Object removeAt(int i) {
        checkIsMutable();
        checkForComodification();
        x0.Companion.b(i, this.length);
        return removeAtInternal(this.offset + i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        collection.getClass();
        checkIsMutable();
        checkForComodification();
        return retainOrRemoveAllInternal(this.offset, this.length, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        checkIsMutable();
        checkForComodification();
        x0.Companion.b(i, this.length);
        Object[] objArr = this.backing;
        int i2 = this.offset;
        Object obj2 = objArr[i2 + i];
        objArr[i2 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<Object> subList(int i, int i2) {
        x0.Companion.d(i, i2, this.length);
        return new ol2$a(this.backing, this.offset + i, i2 - i, this, this.root);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        checkForComodification();
        int length = tArr.length;
        int i = this.length;
        Object[] objArr = this.backing;
        if (length >= i) {
            int i2 = this.offset;
            ae.g(objArr, tArr, 0, i2, i + i2);
            return (T[]) gf0.f(this.length, tArr);
        }
        int i3 = this.offset;
        T[] tArr2 = (T[]) Arrays.copyOfRange(objArr, i3, i + i3, tArr.getClass());
        tArr2.getClass();
        return tArr2;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        checkForComodification();
        return pl2.c(this.backing, this.offset, this.length, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<Object> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        checkIsMutable();
        checkForComodification();
        addAtInternal(this.offset + this.length, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<Object> collection) {
        collection.getClass();
        checkIsMutable();
        checkForComodification();
        int size = collection.size();
        addAllInternal(this.offset + this.length, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        checkForComodification();
        Object[] objArr = this.backing;
        int i = this.offset;
        return ae.l(objArr, i, this.length + i);
    }
}

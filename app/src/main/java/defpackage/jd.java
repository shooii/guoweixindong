package defpackage;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class jd extends c1 {
    public static final jd$a d = new jd$a(null);
    public static final Object[] e = new Object[0];
    public int a;
    public Object[] b = e;
    public int c;

    private final void f(int i) {
        if (i < 0) {
            uk5.a("Deque is too big.");
            return;
        }
        Object[] objArr = this.b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == e) {
            this.b = new Object[l34.b(i, 10)];
        } else {
            c(x0.Companion.e(objArr.length, i));
        }
    }

    public final void a(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.b.length;
        while (i < length && it.hasNext()) {
            this.b[i] = it.next();
            i++;
        }
        int i2 = this.a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.b[i3] = it.next();
        }
        this.c = size() + collection.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        x0.Companion.c(i, size());
        if (i == size()) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        registerModification();
        f(size() + 1);
        int iJ = j(this.a + i);
        if (i < ((size() + 1) >> 1)) {
            int iD = d(iJ);
            int iD2 = d(this.a);
            int i2 = this.a;
            Object[] objArr = this.b;
            if (iD >= i2) {
                objArr[iD2] = objArr[i2];
                ae.g(objArr, objArr, i2, i2 + 1, iD + 1);
            } else {
                ae.g(objArr, objArr, i2 - 1, i2, objArr.length);
                Object[] objArr2 = this.b;
                objArr2[objArr2.length - 1] = objArr2[0];
                ae.g(objArr2, objArr2, 0, 1, iD + 1);
            }
            this.b[iD] = obj;
            this.a = iD2;
        } else {
            int iJ2 = j(this.a + size());
            Object[] objArr3 = this.b;
            if (iJ < iJ2) {
                ae.g(objArr3, objArr3, iJ + 1, iJ, iJ2);
            } else {
                ae.g(objArr3, objArr3, 1, 0, iJ2);
                Object[] objArr4 = this.b;
                objArr4[0] = objArr4[objArr4.length - 1];
                ae.g(objArr4, objArr4, iJ + 1, iJ, objArr4.length - 1);
            }
            this.b[iJ] = obj;
        }
        this.c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        collection.getClass();
        x0.Companion.c(i, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        registerModification();
        f(size() + collection.size());
        int iJ = j(this.a + size());
        int iJ2 = j(this.a + i);
        int size = collection.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.a;
            int length = i2 - size;
            if (iJ2 >= i2) {
                Object[] objArr = this.b;
                if (length >= 0) {
                    ae.g(objArr, objArr, length, i2, iJ2);
                } else {
                    length += objArr.length;
                    int i3 = iJ2 - i2;
                    int length2 = objArr.length - length;
                    if (length2 >= i3) {
                        ae.g(objArr, objArr, length, i2, iJ2);
                    } else {
                        ae.g(objArr, objArr, length, i2, i2 + length2);
                        Object[] objArr2 = this.b;
                        ae.g(objArr2, objArr2, 0, this.a + length2, iJ2);
                    }
                }
            } else {
                Object[] objArr3 = this.b;
                ae.g(objArr3, objArr3, length, i2, objArr3.length);
                Object[] objArr4 = this.b;
                if (size >= iJ2) {
                    ae.g(objArr4, objArr4, objArr4.length - size, 0, iJ2);
                } else {
                    ae.g(objArr4, objArr4, objArr4.length - size, 0, size);
                    Object[] objArr5 = this.b;
                    ae.g(objArr5, objArr5, 0, size, iJ2);
                }
            }
            this.a = length;
            a(h(iJ2 - size), collection);
        } else {
            int i4 = iJ2 + size;
            Object[] objArr6 = this.b;
            if (iJ2 < iJ) {
                int i5 = size + iJ;
                if (i5 <= objArr6.length) {
                    ae.g(objArr6, objArr6, i4, iJ2, iJ);
                } else if (i4 >= objArr6.length) {
                    ae.g(objArr6, objArr6, i4 - objArr6.length, iJ2, iJ);
                } else {
                    int length3 = iJ - (i5 - objArr6.length);
                    ae.g(objArr6, objArr6, 0, length3, iJ);
                    Object[] objArr7 = this.b;
                    ae.g(objArr7, objArr7, i4, iJ2, length3);
                }
            } else {
                ae.g(objArr6, objArr6, size, 0, iJ);
                Object[] objArr8 = this.b;
                if (i4 >= objArr8.length) {
                    ae.g(objArr8, objArr8, i4 - objArr8.length, iJ2, objArr8.length);
                } else {
                    ae.g(objArr8, objArr8, 0, objArr8.length - size, objArr8.length);
                    Object[] objArr9 = this.b;
                    ae.g(objArr9, objArr9, i4, iJ2, objArr9.length - size);
                }
            }
            a(iJ2, collection);
        }
        return true;
    }

    public final void addFirst(Object obj) {
        registerModification();
        f(size() + 1);
        int iD = d(this.a);
        this.a = iD;
        this.b[iD] = obj;
        this.c = size() + 1;
    }

    public final void addLast(Object obj) {
        registerModification();
        f(size() + 1);
        this.b[j(this.a + size())] = obj;
        this.c = size() + 1;
    }

    public final void c(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.b;
        ae.g(objArr2, objArr, 0, this.a, objArr2.length);
        Object[] objArr3 = this.b;
        int length = objArr3.length;
        int i2 = this.a;
        ae.g(objArr3, objArr, length - i2, 0, i2);
        this.a = 0;
        this.b = objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            registerModification();
            i(this.a, j(this.a + size()));
        }
        this.a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i) {
        return i == 0 ? be.u(this.b) : i - 1;
    }

    public final int g(int i) {
        if (i == be.u(this.b)) {
            return 0;
        }
        return i + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        x0.Companion.b(i, size());
        return this.b[j(this.a + i)];
    }

    @Override // defpackage.c1
    public int getSize() {
        return this.c;
    }

    public final int h(int i) {
        return i < 0 ? i + this.b.length : i;
    }

    public final void i(int i, int i2) {
        Object[] objArr = this.b;
        if (i < i2) {
            ae.n(objArr, null, i, i2);
        } else {
            ae.n(objArr, null, i, objArr.length);
            ae.n(this.b, null, 0, i2);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i;
        int iJ = j(this.a + size());
        int length = this.a;
        if (length < iJ) {
            while (length < iJ) {
                if (nc2.a(obj, this.b[length])) {
                    i = this.a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iJ) {
            return -1;
        }
        int length2 = this.b.length;
        while (length < length2) {
            if (nc2.a(obj, this.b[length])) {
                i = this.a;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iJ; i2++) {
            if (nc2.a(obj, this.b[i2])) {
                length = i2 + this.b.length;
                i = this.a;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final int j(int i) {
        Object[] objArr = this.b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        Object[] objArr;
        int iU;
        int i;
        int iJ = j(this.a + size());
        int i2 = this.a;
        if (i2 < iJ) {
            iU = iJ - 1;
            if (i2 <= iU) {
                while (!nc2.a(obj, this.b[iU])) {
                    if (iU != i2) {
                        iU--;
                    }
                }
                i = this.a;
                return iU - i;
            }
            return -1;
        }
        if (i2 > iJ) {
            do {
                iJ--;
                objArr = this.b;
                if (-1 >= iJ) {
                    iU = be.u(objArr);
                    int i3 = this.a;
                    if (i3 <= iU) {
                        while (!nc2.a(obj, this.b[iU])) {
                            if (iU != i3) {
                                iU--;
                            }
                        }
                        i = this.a;
                    }
                }
                return iU - i;
            } while (!nc2.a(obj, objArr[iJ]));
            iU = iJ + this.b.length;
            i = this.a;
            return iU - i;
        }
        return -1;
    }

    public final void m(int i, int i2) {
        int iJ = j(this.a + (i - 1));
        int iJ2 = j(this.a + (i2 - 1));
        while (i > 0) {
            int i3 = iJ + 1;
            int iMin = Math.min(i, Math.min(i3, iJ2 + 1));
            Object[] objArr = this.b;
            int i4 = iJ2 - iMin;
            int i5 = iJ - iMin;
            ae.g(objArr, objArr, i4 + 1, i5 + 1, i3);
            iJ = h(i5);
            iJ2 = h(i4);
            i -= iMin;
        }
    }

    public final void n(int i, int i2) {
        int iJ = j(this.a + i2);
        int iJ2 = j(this.a + i);
        int size = size();
        while (true) {
            size -= i2;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.b;
            i2 = Math.min(size, Math.min(objArr.length - iJ, objArr.length - iJ2));
            Object[] objArr2 = this.b;
            int i3 = iJ + i2;
            ae.g(objArr2, objArr2, iJ2, iJ, i3);
            iJ = j(i3);
            iJ2 = j(iJ2 + i2);
        }
    }

    public final void registerModification() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int iJ;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iJ2 = j(this.a + size());
            int i = this.a;
            if (i < iJ2) {
                iJ = i;
                while (true) {
                    objArr = this.b;
                    if (i >= iJ2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.b[iJ] = obj;
                        iJ++;
                    }
                    i++;
                }
                ae.n(objArr, null, iJ, iJ2);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.b[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iJ = j(i2);
                for (int i3 = 0; i3 < iJ2; i3++) {
                    Object[] objArr3 = this.b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.b[iJ] = obj3;
                        iJ = g(iJ);
                    }
                }
                z = z2;
            }
            if (z) {
                registerModification();
                this.c = h(iJ - this.a);
            }
        }
        return z;
    }

    @Override // defpackage.c1
    public Object removeAt(int i) {
        x0.Companion.b(i, size());
        if (i == hf0.m(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        registerModification();
        int iJ = j(this.a + i);
        Object obj = this.b[iJ];
        int size = size() >> 1;
        int i2 = this.a;
        if (i < size) {
            Object[] objArr = this.b;
            if (iJ >= i2) {
                ae.g(objArr, objArr, i2 + 1, i2, iJ);
            } else {
                ae.g(objArr, objArr, 1, 0, iJ);
                Object[] objArr2 = this.b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i3 = this.a;
                ae.g(objArr2, objArr2, i3 + 1, i3, objArr2.length - 1);
            }
            Object[] objArr3 = this.b;
            int i4 = this.a;
            objArr3[i4] = null;
            this.a = g(i4);
        } else {
            int iJ2 = j(i2 + hf0.m(this));
            Object[] objArr4 = this.b;
            if (iJ <= iJ2) {
                ae.g(objArr4, objArr4, iJ, iJ + 1, iJ2 + 1);
            } else {
                ae.g(objArr4, objArr4, iJ, iJ + 1, objArr4.length);
                Object[] objArr5 = this.b;
                objArr5[objArr5.length - 1] = objArr5[0];
                ae.g(objArr5, objArr5, 0, 1, iJ2 + 1);
            }
            this.b[iJ2] = null;
        }
        this.c = size() - 1;
        return obj;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        Object[] objArr = this.b;
        int i = this.a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.a = g(i);
        this.c = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        int iJ = j(this.a + hf0.m(this));
        Object[] objArr = this.b;
        Object obj = objArr[iJ];
        objArr[iJ] = null;
        this.c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        x0.Companion.d(i, i2, size());
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == size()) {
            clear();
            return;
        }
        if (i3 == 1) {
            removeAt(i);
            return;
        }
        registerModification();
        if (i < size() - i2) {
            m(i, i2);
            int iJ = j(this.a + i3);
            i(this.a, iJ);
            this.a = iJ;
        } else {
            n(i, i2);
            int iJ2 = j(this.a + size());
            i(h(iJ2 - i3), iJ2);
        }
        this.c = size() - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int iJ;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iJ2 = j(this.a + size());
            int i = this.a;
            if (i < iJ2) {
                iJ = i;
                while (true) {
                    objArr = this.b;
                    if (i >= iJ2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.b[iJ] = obj;
                        iJ++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                ae.n(objArr, null, iJ, iJ2);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iJ = j(i2);
                for (int i3 = 0; i3 < iJ2; i3++) {
                    Object[] objArr3 = this.b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.b[iJ] = obj3;
                        iJ = g(iJ);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                registerModification();
                this.c = h(iJ - this.a);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        x0.Companion.b(i, size());
        int iJ = j(this.a + i);
        Object[] objArr = this.b;
        Object obj2 = objArr[iJ];
        objArr[iJ] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        objArr.getClass();
        if (objArr.length < size()) {
            objArr = yd.a(objArr, size());
        }
        Object[] objArr2 = objArr;
        int iJ = j(this.a + size());
        int i = this.a;
        if (i < iJ) {
            ae.j(this.b, objArr2, 0, i, iJ, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr3 = this.b;
            ae.g(objArr3, objArr2, 0, this.a, objArr3.length);
            Object[] objArr4 = this.b;
            ae.g(objArr4, objArr2, objArr4.length - this.a, 0, iJ);
        }
        return gf0.f(size(), objArr2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        registerModification();
        f(size() + collection.size());
        a(j(this.a + size()), collection);
        return true;
    }
}

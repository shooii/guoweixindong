package defpackage;

import com.google.common.collect.p;
import com.google.common.collect.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class co3 implements Comparator {
    static final int LEFT_IS_GREATER = 1;
    static final int RIGHT_IS_GREATER = -1;

    public static co3 allEqual() {
        return z8.INSTANCE;
    }

    public static co3 arbitrary() {
        return co3$b.a;
    }

    public static <T> co3 explicit(T t, T... tArr) {
        return explicit(dm2.a(t, tArr));
    }

    public static <T> co3 from(Comparator<T> comparator) {
        return comparator instanceof co3 ? (co3) comparator : new hg0(comparator);
    }

    public static <C extends Comparable> co3 natural() {
        return w33.INSTANCE;
    }

    public static co3 usingToString() {
        return q75.INSTANCE;
    }

    @Deprecated
    public int binarySearch(List<Object> list, Object obj) {
        return Collections.binarySearch(list, obj, this);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    public <U> co3 compound(Comparator<? super U> comparator) {
        return new wh0(this, (Comparator) fw3.n(comparator));
    }

    public <E> List<E> greatestOf(Iterable<E> iterable, int i) {
        return reverse().leastOf(iterable, i);
    }

    public <E> p immutableSortedCopy(Iterable<E> iterable) {
        return p.sortedCopyOf(this, iterable);
    }

    public boolean isOrdered(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public <E> List<E> leastOf(Iterator<E> it, int i) {
        fw3.n(it);
        df0.b(i, "k");
        if (i == 0 || !it.hasNext()) {
            return Collections.EMPTY_LIST;
        }
        if (i < 1073741823) {
            x05 x05VarA = x05.a(i, this);
            x05VarA.c(it);
            return x05VarA.f();
        }
        ArrayList arrayListI = dm2.i(it);
        Collections.sort(arrayListI, this);
        if (arrayListI.size() > i) {
            arrayListI.subList(i, arrayListI.size()).clear();
        }
        arrayListI.trimToSize();
        return Collections.unmodifiableList(arrayListI);
    }

    public <S> co3 lexicographical() {
        return new dk2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E> E max(E e, E e2, E e3, E... eArr) {
        E e4 = (E) max(max(e, e2), e3);
        for (E e5 : eArr) {
            e4 = (E) max(e4, e5);
        }
        return e4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E> E min(E e, E e2, E e3, E... eArr) {
        E e4 = (E) min(min(e, e2), e3);
        for (E e5 : eArr) {
            e4 = (E) min(e4, e5);
        }
        return e4;
    }

    public <S> co3 nullsFirst() {
        return new r53(this);
    }

    public <S> co3 nullsLast() {
        return new s53(this);
    }

    public <T2> co3 onKeys() {
        return onResultOf(z.k());
    }

    public <F> co3 onResultOf(uv1 uv1Var) {
        return new lu(uv1Var, this);
    }

    public <S> co3 reverse() {
        return new j84(this);
    }

    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        Object[] objArrM = hd2.m(iterable);
        Arrays.sort(objArrM, this);
        return dm2.h(Arrays.asList(objArrM));
    }

    public static <T> co3 explicit(List<T> list) {
        return new ad1(list);
    }

    public <E> List<E> greatestOf(Iterator<E> it, int i) {
        return reverse().leastOf(it, i);
    }

    public static <T> co3 compound(Iterable<? extends Comparator<? super T>> iterable) {
        return new wh0(iterable);
    }

    @Deprecated
    public static <T> co3 from(co3 co3Var) {
        return (co3) fw3.n(co3Var);
    }

    public <E> E max(Iterable<E> iterable) {
        return (E) max(iterable.iterator());
    }

    public <E> E min(Iterable<E> iterable) {
        return (E) min(iterable.iterator());
    }

    public <E> E max(E e, E e2) {
        return compare(e, e2) >= 0 ? e : e2;
    }

    public <E> E min(E e, E e2) {
        return compare(e, e2) <= 0 ? e : e2;
    }

    public <E> E max(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) max(next, it.next());
        }
        return next;
    }

    public <E> E min(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) min(next, it.next());
        }
        return next;
    }

    public <E> List<E> leastOf(Iterable<E> iterable, int i) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= ((long) i) * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > i) {
                    array = Arrays.copyOf(array, i);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), i);
    }
}

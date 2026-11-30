package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class h84 extends co3 implements Serializable {
    static final h84 INSTANCE = new h84();
    private static final long serialVersionUID = 0;

    private h84() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        fw3.n(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    @Override // defpackage.co3
    public /* bridge */ /* synthetic */ Object max(Object obj, Object obj2, Object obj3, Object[] objArr) {
        return max((Comparable) obj, (Comparable) obj2, (Comparable) obj3, (Comparable[]) objArr);
    }

    @Override // defpackage.co3
    public /* bridge */ /* synthetic */ Object min(Object obj, Object obj2, Object obj3, Object[] objArr) {
        return min((Comparable) obj, (Comparable) obj2, (Comparable) obj3, (Comparable[]) objArr);
    }

    @Override // defpackage.co3
    public <S extends Comparable<?>> co3 reverse() {
        return co3.natural();
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // defpackage.co3, java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return compare((Comparable<?>) obj, (Comparable<?>) obj2);
    }

    @Override // defpackage.co3
    public /* bridge */ /* synthetic */ Object max(Object obj, Object obj2) {
        return max((Comparable) obj, (Comparable) obj2);
    }

    @Override // defpackage.co3
    public /* bridge */ /* synthetic */ Object min(Object obj, Object obj2) {
        return min((Comparable) obj, (Comparable) obj2);
    }

    @Override // defpackage.co3
    public /* bridge */ /* synthetic */ Object max(Iterable iterable) {
        return max(iterable);
    }

    @Override // defpackage.co3
    public /* bridge */ /* synthetic */ Object min(Iterable iterable) {
        return min(iterable);
    }

    @Override // defpackage.co3
    public /* bridge */ /* synthetic */ Object max(Iterator it) {
        return max(it);
    }

    @Override // defpackage.co3
    public /* bridge */ /* synthetic */ Object min(Iterator it) {
        return min(it);
    }

    public <E extends Comparable<?>> E max(E e, E e2) {
        return (E) w33.INSTANCE.min(e, e2);
    }

    public <E extends Comparable<?>> E min(E e, E e2) {
        return (E) w33.INSTANCE.max(e, e2);
    }

    public <E extends Comparable<?>> E max(E e, E e2, E e3, E... eArr) {
        return (E) w33.INSTANCE.min(e, e2, e3, eArr);
    }

    public <E extends Comparable<?>> E min(E e, E e2, E e3, E... eArr) {
        return (E) w33.INSTANCE.max(e, e2, e3, eArr);
    }

    @Override // defpackage.co3
    public <E extends Comparable<?>> E max(Iterator<E> it) {
        return (E) w33.INSTANCE.min(it);
    }

    @Override // defpackage.co3
    public <E extends Comparable<?>> E min(Iterator<E> it) {
        return (E) w33.INSTANCE.max(it);
    }

    @Override // defpackage.co3
    public <E extends Comparable<?>> E max(Iterable<E> iterable) {
        return (E) w33.INSTANCE.min(iterable);
    }

    @Override // defpackage.co3
    public <E extends Comparable<?>> E min(Iterable<E> iterable) {
        return (E) w33.INSTANCE.max(iterable);
    }
}

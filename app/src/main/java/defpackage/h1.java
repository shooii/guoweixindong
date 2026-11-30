package defpackage;

import com.google.common.collect.g0;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class h1 implements i34 {
    public abstract void add(g0 g0Var);

    public void addAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            add((g0) it.next());
        }
    }

    public void clear() {
        remove(g0.all());
    }

    public boolean contains(Comparable comparable) {
        return rangeContaining(comparable) != null;
    }

    @Override // defpackage.i34
    public abstract boolean encloses(g0 g0Var);

    public boolean enclosesAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!encloses((g0) it.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i34) {
            return asRanges().equals(((i34) obj).asRanges());
        }
        return false;
    }

    public final int hashCode() {
        return asRanges().hashCode();
    }

    @Override // defpackage.i34
    public boolean isEmpty() {
        return asRanges().isEmpty();
    }

    public abstract g0 rangeContaining(Comparable comparable);

    public abstract void remove(g0 g0Var);

    public void removeAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            remove((g0) it.next());
        }
    }

    public final String toString() {
        return asRanges().toString();
    }

    public void addAll(i34 i34Var) {
        addAll(i34Var.asRanges());
    }

    @Override // defpackage.i34
    public void removeAll(i34 i34Var) {
        removeAll(i34Var.asRanges());
    }

    public boolean enclosesAll(i34 i34Var) {
        return enclosesAll(i34Var.asRanges());
    }
}

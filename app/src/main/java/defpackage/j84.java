package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class j84 extends co3 implements Serializable {
    private static final long serialVersionUID = 0;
    final co3 forwardOrder;

    public j84(co3 co3Var) {
        this.forwardOrder = (co3) fw3.n(co3Var);
    }

    @Override // defpackage.co3, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.forwardOrder.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j84) {
            return this.forwardOrder.equals(((j84) obj).forwardOrder);
        }
        return false;
    }

    public int hashCode() {
        return -this.forwardOrder.hashCode();
    }

    @Override // defpackage.co3
    public <E> E max(E e, E e2) {
        return (E) this.forwardOrder.min(e, e2);
    }

    @Override // defpackage.co3
    public <E> E min(E e, E e2) {
        return (E) this.forwardOrder.max(e, e2);
    }

    @Override // defpackage.co3
    public <S> co3 reverse() {
        return this.forwardOrder;
    }

    public String toString() {
        return this.forwardOrder + ".reverse()";
    }

    @Override // defpackage.co3
    public <E> E max(E e, E e2, E e3, E... eArr) {
        return (E) this.forwardOrder.min(e, e2, e3, eArr);
    }

    @Override // defpackage.co3
    public <E> E min(E e, E e2, E e3, E... eArr) {
        return (E) this.forwardOrder.max(e, e2, e3, eArr);
    }

    @Override // defpackage.co3
    public <E> E max(Iterator<E> it) {
        return (E) this.forwardOrder.min(it);
    }

    @Override // defpackage.co3
    public <E> E min(Iterator<E> it) {
        return (E) this.forwardOrder.max(it);
    }

    @Override // defpackage.co3
    public <E> E max(Iterable<E> iterable) {
        return (E) this.forwardOrder.min(iterable);
    }

    @Override // defpackage.co3
    public <E> E min(Iterable<E> iterable) {
        return (E) this.forwardOrder.max(iterable);
    }
}

package defpackage;

import com.google.common.collect.p;
import java.io.Serializable;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class z8 extends co3 implements Serializable {
    static final z8 INSTANCE = new z8();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // defpackage.co3, java.util.Comparator
    public int compare(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return 0;
    }

    @Override // defpackage.co3
    public <E> p immutableSortedCopy(Iterable<E> iterable) {
        return p.copyOf(iterable);
    }

    @Override // defpackage.co3
    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        return dm2.h(iterable);
    }

    public String toString() {
        return "Ordering.allEqual()";
    }

    @Override // defpackage.co3
    public <S> co3 reverse() {
        return this;
    }
}

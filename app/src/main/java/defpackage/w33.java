package defpackage;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class w33 extends co3 implements Serializable {
    static final w33 INSTANCE = new w33();
    private static final long serialVersionUID = 0;

    @CheckForNull
    private transient co3 nullsFirst;

    @CheckForNull
    private transient co3 nullsLast;

    private w33() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        fw3.n(comparable);
        fw3.n(comparable2);
        return comparable.compareTo(comparable2);
    }

    @Override // defpackage.co3
    public <S extends Comparable<?>> co3 nullsFirst() {
        co3 co3Var = this.nullsFirst;
        if (co3Var != null) {
            return co3Var;
        }
        co3 co3VarNullsFirst = super.nullsFirst();
        this.nullsFirst = co3VarNullsFirst;
        return co3VarNullsFirst;
    }

    @Override // defpackage.co3
    public <S extends Comparable<?>> co3 nullsLast() {
        co3 co3Var = this.nullsLast;
        if (co3Var != null) {
            return co3Var;
        }
        co3 co3VarNullsLast = super.nullsLast();
        this.nullsLast = co3VarNullsLast;
        return co3VarNullsLast;
    }

    @Override // defpackage.co3
    public <S extends Comparable<?>> co3 reverse() {
        return h84.INSTANCE;
    }

    public String toString() {
        return "Ordering.natural()";
    }

    @Override // defpackage.co3, java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return compare((Comparable<?>) obj, (Comparable<?>) obj2);
    }
}
